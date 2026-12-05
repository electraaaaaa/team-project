package data_access;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParseException;
import use_case.load_session.LoadSessionDataAccessInterface;
import use_case.save_session.SaveSessionDataAccessInterface;
import use_case.session.SessionSnapshot;
import use_case.session.SessionStorageException;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Optional;

/**
 * Stores the session as a JSON file.
 */
public class JsonSessionDataAccessObject
        implements SaveSessionDataAccessInterface, LoadSessionDataAccessInterface {

    private final Path file;
    private final Gson gson = new GsonBuilder()
            .setPrettyPrinting()
            // an empty simulation can produce NaN statistics, which plain JSON cannot hold
            .serializeSpecialFloatingPointValues()
            .create();

    public JsonSessionDataAccessObject(Path file) {
        this.file = file;
    }

    /**
     * @return the default save location, inside the user's home folder
     */
    public static Path defaultLocation() {
        return Path.of(System.getProperty("user.home"), ".gacha-pull-analysis", "session.json");
    }

    @Override
    public void save(SessionSnapshot snapshot) {
        try {
            Files.createDirectories(file.getParent());
            // Write to a temporary file first so a crash cannot leave a half-written save.
            final Path temporary = file.resolveSibling(file.getFileName() + ".tmp");
            Files.writeString(temporary, gson.toJson(snapshot));
            Files.move(temporary, file, StandardCopyOption.REPLACE_EXISTING);
        }
        catch (IOException | RuntimeException exception) {
            throw new SessionStorageException(exception.getMessage(), exception);
        }
    }

    @Override
    public Optional<SessionSnapshot> load() {
        if (!Files.exists(file)) {
            return Optional.empty();
        }
        try {
            final SessionSnapshot snapshot = gson.fromJson(Files.readString(file), SessionSnapshot.class);
            // fromJson returns null for an empty file
            return Optional.ofNullable(snapshot);
        }
        catch (JsonParseException exception) {
            keepCorruptFile();
            throw new SessionStorageException(exception.getMessage(), exception);
        }
        catch (IOException exception) {
            throw new SessionStorageException(exception.getMessage(), exception);
        }
    }

    // Move an unreadable file aside so the next autosave does not silently overwrite it.
    private void keepCorruptFile() {
        try {
            Files.move(file, file.resolveSibling(file.getFileName() + ".bak"),
                    StandardCopyOption.REPLACE_EXISTING);
        }
        catch (IOException ignored) {
            // nothing more we can do
        }
    }
}
