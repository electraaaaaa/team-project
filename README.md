# Project Name: 

## Team Information

### Team Members
- Seoyun Ju
- Justin Ng
- Donggyu Oh
- Rebecca Tian 
- Electra Chan

---

## Domain Background 
Gacha games use a randomized reward system, in which players spend in-game currency to obtain characters, weapons, or other items. 

A pull is one attempt to receive a random reward from the available pool of items. Each possible reward has a specific probability of being obtained, and rewards are usually divided into different rarity levels. In many gacha games, pulls are organized into limited-time banners, which are specific reward pools that feature a selected group of characters or items. Each pull requires a payment using in-game currency or real money.

A banner is a temporary pool of rewards you can pull from. For example, a banner might contain several characters, but advertise one featured character with a higher probability of appearing. Different banners can have different characters, probabilities, costs, or availability periods. (delete unnecessary) Some featured rewards may have increased probabilities of being obtained while the banner is active. 

Each gacha game has its own pity system, which prevents players from going too many pulls without receiving a high-rarity reward. For example, it is common in gacha games for a player to receive a 5-star reward guaranteed within 90 pulls, while at least one 4-star reward is guaranteed within every 10 pulls. The number of pulls since the last high-rarity reward is commonly referred to as the player’s pity, and this count may reset once that reward is obtained. Players generally cannot directly purchase a specific 5-star character or item. Instead, they spend in-game currency to pull for a chance to obtain it. This in-game currency, such as Primogems, Stellar Jades, Polychromes, or other game-specific currencies, can often be obtained through gameplay or purchased using real money. As a result, a player may spend real currency, such as CAD, to obtain in-game currency, which is then used to perform pulls.

Loot boxes are a broader form of randomized reward container and may appear as occasional rewards or purchases without being centered on character collection or banner-based progression. Gacha systems and loot boxes are both randomized reward mechanisms in which players receive an item from a predefined pool of possible rewards. The primary distinction lies in how these systems are implemented. Gacha systems typically involve repeated pulls from banners that feature collectible characters, weapons, or other items, often with specified probabilities or increased rates for selected rewards. 


## Program Summary 
Our system is designed to help players analyze and better understand their gacha pull results. Users can manually enter their pull history or import it from a supported pull-history API and the targeted 5-star. The program will calculate statistics such as rarity distribution, observed versus expected pull rates, and the probability of obtaining specific rewards within a given number of pulls. It can also estimate the number of future pulls or costs required to reach certain outcomes, allowing users to compare their results with the game’s advertised probabilities and make more informed decisions.


## Program Description 




---

## User Stories

### User Story 1: Calculate Pull Probability
As a user, I want to enter my current pity and the number of pulls I plan to make, so that I can see my chance of getting a 5-star.

### User Story 2 Pull Simulation
As a user, I want to simulate thousands of pull sessions, so that I can see the distribution of outcomes.

### User Story 3
As a user, I want to see the estimated cost of a given number of pulls in my chosen currency, so that I understand the real spending involved.

### User Story 4 
As a player, I want to compare my probability of obtaining a 5-star item across two HoYoverse games based on their banner types, current pity counts, and number of planned pulls, so that I can determine which offers a better chance of obtaining a 5-star.

### User Story 5
As a user, I want to be able to enter my pull history easily from a link so that I don’t have to type everything in manually, and see what characters I've gotten.

---

## Use Cases

### Use Case 1: Calculate Pull Probability
**Primary actor:** Player

**Preconditions:**
- The pity rules (base rate, soft pity, hard pity) for each supported game and banner type are available to the system.

**Trigger:** The player asks the system to calculate their probability of pulling a 5-star.

**Success outcome:** The player is shown their probability of getting at least one 5-star within the chosen number of pulls.

**Main success scenario:**
1. The player selects a game and a banner type (character, weapon, or standard).
2. The player enters their current pity (the number of pulls since their last 5-star) and the number of pulls they plan to make.
3. The system checks that the input is valid.
4. The system calculates the probability of getting at least one 5-star within that number of pulls, based on the game's pity rules.
5. The system shows the probability as a percentage.

**Extensions:**
- 3a. The input is not valid (e.g., not a number, negative, or the pity is at or above the game's hard pity).
    1. The system explains which value is not valid.
    2. The player corrects the value, and the use case continues at step 3.
- 4a. The planned pulls reach the game's hard pity.
    1. The system shows that a 5-star is guaranteed (100%).
    2. The system shows how many pulls are needed to reach hard pity, and the use case ends.

### Use Case 2: Pull Simulation
**Primary actor:** Player

**Preconditions:**
- Pity rules are valid and available.

**Trigger:** The player chooses to simulate a number of pulls for a selected game or for specific drop percentages and pity

**Main success scenario:**
1. Player specifies either (Game) or (drop percentages and # for pity)
2. Player specifies a starting pity value (current pity#)
3. Player specifies how many pulls to simulate per sample 
4. The system retrieves pity rules for selected game if specified
5. The system Performs many (3000 or more) samplings given a number of pulls.
6. The system calculates the average number of 5 stars received with extra information (special character,standard character) and calculates average pity carryover (number of pulls since the last 5 star) from simulations.
7. The system calculates the standard deviation between samples and the (1st,2nd,3rd) quartiles.
8. The system displays distribution graphs generated by simulation (with the three quartiles).
9. The system displays all statistical information.

**Extensions:**
- 1a. Settings are invalid or repeated
  - Exact settings chosen will produce an error
  - If values given(other than pity#) are negative
**Success outcome:** 
  - Player is able to see the mean and median amount of 5 stars(standard/special) received in a simulation.

### Use Case 3: Calculate Pull Cost in Chosen Currency
**Primary actor:** Player

**Precondition:** System has at least one game with configured in-game currency per pull and real money pricing for in-game currency.

**Trigger:** The player chooses to calculate the cost of pulls.

**Main success scenario:** 
1. Player selects game, enters number of pulls, and selects a currency.
2. System retrieves in-game currency cost per pull.
3. System calculates total in-game currency required.
4. System retrieves pricing information in original currency and calculates real money cost using the best value price.
5. System retrieves exchange rates and converts cost into chosen currency.
6. System displays the estimated cost.

**Extensions:**
 - Invalid input: system explains error, asks for another input
 - Chosen currency is the same as original currency: system skips exchange rate retrieval and conversion
 - Failed exchange rate retrieval: system informs user, system skips conversion, system displays result in original currency
 - User cancels: use case ends

**Success outcome:** Player sees estimated cost of the selected game and number of pulls in the chosen currency.


### Use Case 4 : Compare Across Games 
**Name:** Compare across games 

**Primary actor:** Player

**Precondition:** The application must have access to the pity systems and banner types for both selected games.

**Trigger:** Player selects two different games, their respective banner types, and clicks the "Compare" button.

**Success Outcome:** layer can view the probabilities of obtaining at least one 5-star item in two different games side by side, allowing them to determine which offers a more favourable probability. 

**Main success scenario**
1. Player selects two different HoYoverse games (Genshin Impact and Honkai: Star Rail).
2. Player selects a banner type (Character, Weapon, or Standard) for each game.
3. Player enters the number of planned pulls they want to compare. The same number of pulls is used for both games.
4. Player enters their current pity count (pulls since their last 5-star) for each game, with a default value of 0.
5. Player clicks the "Compare" button.
6. The system validates the inputs and retrieves the corresponding pity rules for each selected game and banner type.
7. The system calculates the probability of obtaining at least one 5-star item within the specified number of pulls for each game.
8. The system displays both probabilities side by side in the same window.
9. The system displays two additional buttons, "Convert Game 1 to Cost" and "Convert Game 2 to Cost", allowing the player to navigate to the Pull Cost calculator with the selected game's information automatically populated.

**Extensions**
1a. Invalid game selection: If the player selects the same game twice, the system displays an error message requesting two different games.
2a. Invalid banner selection: If no valid banner type is selected for either game, the system displays an error message.
3a. Invalid pull count: If the player enters a non-integer or non-positive number of pulls, the system displays an error message.
4a. Invalid pity count: If the player enters a non-integer, negative pity count, or a pity count greater than or equal to the selected banner's hard pity, the system displays an error message.\
9a. Cost conversion: If the player clicks either Convert to Cost button, the system navigates to the existing Pull Cost use case and automatically populates the selected game and number of planned pulls.


### Use Case 5 : Get Pull History and General Game Data
**Primary actor:** Player

**Precondition:** Requires the player to have an authenticated link from one of the games we support.

**Trigger:** The player enters the link in a text box and clicks the import button.

**Main success scenario:**
1. Accept and validate Link.
2. Use the API to get the player’s pull data in JSON format.
3. Use the pull data to generate entries into a JTable of each of the pulls and display them neatly in a Java panel
4. Show some basic statistics (Pull count, currency spent) based on the pull data.
5. Save the data into a file for data persistence. 

**Extensions:**
 - In case of a invalid link, notify the user. 
 - Instruction button to show instructions to the user to help find the authkey link

**Success outcome:** 
User is able to see their current pulls (up to 6 months ago)
---

### Use Case 6 : Automatically Save all changes so the System keeps information past the program closing.
**Primary actor:** Player

**Precondition:** None

**Trigger:** The player does any action which visually changes the field or view.

**Main success scenario:**
1. The user triggers a change in the view through another use case.
2. The system saves change in the view
3. Once the user closes the program, the system saves any changes to the view to a json file
4. once the user reopens the program, all changes saved on the json file are reloaded and shown to the user.

**Extensions:**
- Errors may or may not persist between instances

**Success outcome:**
User is able to see the last info they typed after restarting the program
---

## Minimal Viable Product (MVP)

| Team Member | MVP Use Case |
|-------------|--------------|
| Seoyun | Use Case 1: Calculate Pull Probability |
| Justin | Use Case 2: Pull Simulation |
| Donggyu | Use Case 3: Calculate Pull Cost in Chosen Currency |
| Rebecca | Use Case 4: Compare Across Games |
| Electra | Use Case 5: Getting pull data, probabilities, and information on characters. |
| Justin | Use Case 6: Automatically Saving data to a Json file. |
 

---

## Entities

### Entity 1: PitySystem
Stores the pity rules for one banner: the base 5-star rate, the pull where soft pity starts, how much the rate goes up each pull during soft pity, and the hard pity.
- `getRateAt(pullNumber)`: the 5-star rate for a given pull.
- `probabilityWithin(currentPity, pulls)`: the chance of getting at least one 5-star within the planned pulls.

Used by Use Case 1 (Calculate Pull Probability) and Use Case 4 (Compare Across Games).

### Entity 2

(Add additional entities as needed.)

---

## API Usage

**API Name:** Frankfurter

**Documentation:** https://frankfurter.dev/

**How it is used in the program:** Retrieves supported currencies for the currency dropdown menu and retrieves exchange rates to convert the estimated CAD cost into the player's chosen currency.

**API Name:** Official Hoyoverse API

**Documentation:** https://deepwiki.com/juliuskreutz/stardb-api/5.1-import-system

**How it is used in the program:** Retrieves Pull History Records from Hoyoverse games. 

**API Name:** StarDB

**Documentation:** https://stardb.gg/api/swagger-ui/#/

**How it is used in the program:** Retrieves Honkai: Star rail Game Data, including information on Weapons, Characters, Banners and more. 

**API Name: JFreeChart**

**Documentation:** https://javadoc.io/doc/org.jfree/jfreechart/latest/index.html

**How it is used in the program: Creates and displays a Histogram for Swing using simulated**

**API Name: Gson**

**Documentation:** https://google.github.io/gson/UserGuide.html

**How it is used in the program: converts Json files to Objects and back to Json files. Helps with Data Permenance.**

---

## Design Diagrams

### UML Class Diagram

Pull History DAO UML diagram:
![PullHistoryDAO UML Diagram](src/main/resources/images/pull-history-dao.png)

### Sequence Diagrams

---

## How to Run

1. Run Main.java

---

## Notes

[Any additional project information.]
