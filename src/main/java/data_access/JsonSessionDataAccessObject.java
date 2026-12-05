package data_access;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParseException;
import use_case.load_session.LoadSessionDataAccessInterface;
import use_case.save_session.SaveSessionDataAccessInterface;
import use_case.session.SessionSnapshot;
import use_case.session.SessionStorageException;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.Optional;

/**
 * Stores the session as a JSON file.
 */
public class JsonSessionDataAccessObject
        implements SaveSessionDataAccessInterface, LoadSessionDataAccessInterface {

    private final File file;
    private final Gson gson = new GsonBuilder()
            .setPrettyPrinting()
            // an empty simulation can produce NaN statistics, which plain JSON cannot hold
            .serializeSpecialFloatingPointValues()
            .create();

    public JsonSessionDataAccessObject(File file) {
        this.file = file;
    }

    /**
     * @return the default save location, saved_data/session.json
     */
    public static File defaultLocation() {
        return new File("src/main/resources", "session.json");
    }

    @Override
    public void save(SessionSnapshot snapshot) {
        try {
            final File folder = file.getAbsoluteFile().getParentFile();
            if (!folder.exists() && !folder.mkdirs()) {
                throw new IOException("Could not create folder " + folder);
            }
            // Write to a temporary file first so a crash cannot leave a half-written save.
            final File temporary = new File(folder, file.getName() + ".tmp");
            try (Writer writer = new OutputStreamWriter(
                    new FileOutputStream(temporary), StandardCharsets.UTF_8)) {
                gson.toJson(snapshot, writer);
            }
            if (file.exists() && !file.delete()) {
                throw new IOException("Could not replace " + file);
            }
            if (!temporary.renameTo(file)) {
                throw new IOException("Could not write " + file);
            }
        } catch (IOException | RuntimeException exception) {
            throw new SessionStorageException(exception.getMessage(), exception);
        }
    }


    @Override
    public Optional<SessionSnapshot> load() {
        if (!file.exists()) {
            return Optional.empty();
        }
        try (Reader reader = new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8)){
            return Optional.ofNullable(gson.fromJson(reader, SessionSnapshot.class));
        }
        //throws exceptions if json can't be parsed.
        catch (JsonParseException exception) {
            keepCorruptFile();
            throw new SessionStorageException(exception.getMessage(), exception);
        }
        catch (IOException exception) {
            throw new SessionStorageException(exception.getMessage(), exception);
        }
    }

    //backup system if file is corrupted
        // Move an unreadable file aside so the next autosave does not silently overwrite it.
    private void keepCorruptFile() {
        final File backup = new File(file.getAbsoluteFile().getParentFile(), file.getName() + ".bak");
        if (backup.exists()) {
            backup.delete();
        }
        file.renameTo(backup);
    }

}
