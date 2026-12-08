<div align="center">

# Tennis Tournament Manager

### Dynamic Knockout Bracket Management System

**Java · Object-Oriented Programming · Java Swing · Tournament Management**

</div>

---

## 1. Product Introduction

**Tennis Tournament Manager** is a desktop application developed in Java to simplify the organization and management of tennis tournaments based on a single-elimination format.

The application is designed for tennis clubs, school competitions and local tournaments. It helps organizers manage the entire competition lifecycle: registering players, generating match pairings, recording results, tracking winners and automatically updating the tournament bracket.

Instead of maintaining a bracket manually, organizers can use a graphical interface to follow each round and see how the competition progresses until the final winner is determined.

### Main objectives

- Make tournament organization faster and more straightforward.
- Reduce errors associated with manually updating match results and brackets.
- Automatically determine match winners from entered tennis scores.
- Handle special match situations such as **BYE** (automatic advancement) and **RET** (player retirement).
- Preserve tournament data so that competitions can be reopened later.
- Keep track of player achievements across saved tournaments.

### Who is it for?

- **Tournament organizers**, who create tournaments, register participants and enter match results.
- **Tennis clubs and schools**, which need a simple tool to manage local competitions.
- **Players and spectators**, who can consult the bracket, match outcomes and player rankings.

### Technology stack

| Area | Technology |
|---|---|
| Programming language | Java |
| Programming paradigm | Object-Oriented Programming (OOP) |
| Graphical user interface | Java Swing (`javax.swing`, `java.awt`) |
| Data persistence | Java serialization |
| File handling | `java.io` |
| Collections and data management | `java.util` |
| Date validation | `java.time` |
| Development environment | Apache NetBeans |

---

## 2. Installation & Setup

### Requirements

To run the application, you need:

- A Java Development Kit (JDK) compatible with the source code.
- Apache NetBeans or another Java IDE, or a Java compiler and runtime.
- The project source files.

The application uses Java standard-library packages such as Swing, AWT and Java I/O. No external library is listed as a requirement in the project documentation.

### 2.1 Download the project

Clone the repository:

```bash
git clone <repository-url>
```

Alternatively, download the repository as a ZIP file from GitHub and extract it.

### 2.2 Open the project

**Using Apache NetBeans:**

1. Open Apache NetBeans.
2. Select **File → Open Project** if the repository contains a NetBeans project configuration.
3. Otherwise, create or open a Java project and add the downloaded `.java` source files.
4. Make sure all source files are included in the same project and that package declarations are preserved.

### 2.3 Run the application

The application starts from the `main()` method in:

```text
GestioneTorneo.java
```

Run this class from the IDE.

If you are compiling the source files manually, compile the project classes together while preserving their package structure, then launch the class containing the `main()` method.

> **Note:** The repository should contain the Java source files. If you are using a pre-built release instead, follow the instructions provided with that release.

---

## 3. What the Application Does

The application provides a graphical workflow for managing a tennis knockout tournament, from player registration to the final ranking.

### 3.1 Home screen and tournament management

The home screen is the starting point of the application. It provides the main tournament-management actions:

- **New Tournament** — starts the creation of a new competition.
- **Load Tournament** — opens a previously saved tournament.
- **Delete Tournament** — removes a saved tournament after confirmation.
- **Player Ranking** — opens the ranking section.

The Load and Delete actions are enabled when saved tournament files are available.

### 3.2 Player registration

Before starting a tournament, the organizer registers the participants through a dedicated form.

Each player record includes:

| Field | Description |
|---|---|
| First name | Player's first name |
| Last name | Player's surname |
| Date of birth | Date in `DD/MM/YYYY` format |
| FITP membership number | Player's federation membership number |
| Tennis club | Club the player belongs to |

The application validates the information before adding a player. The documented checks include:

- Required fields cannot be left empty.
- The date must use a supported day/month/year format and represent a valid date.
- First name, last name and club accept alphabetic characters, including accented letters.
- The FITP membership number must be numeric.
- Duplicate players are checked using first name and last name.
- Duplicate FITP membership numbers are rejected.

The registered players are displayed in a list before the organizer starts the tournament.

### 3.3 Automatic bracket generation

Once the participants have been registered, the application creates the tournament bracket.

The tournament logic:

1. Randomly shuffles the registered players.
2. Creates the first round and pairs players into matches.
3. Handles missing opponents through **BYE** entries when required by the bracket logic.
4. Creates subsequent rounds using the winners of the previous round.
5. Continues until the final match has been completed.

The bracket is displayed graphically, with each round arranged in a separate column.

### 3.4 Match result entry and score validation

The organizer selects a match in the bracket and enters its score in text form.

Examples:

```text
6-3 7-5
6-0 6-0
6-3 2-1 RET
```

The `ScoreParser` utility validates the score and determines the winner by counting the sets won by each player.

The documented validation supports standard set outcomes such as:

- `6-x`, where the opponent has won no more than four games.
- `7-5`.
- `7-6`.

Invalid or incomplete results are rejected instead of being used to advance the tournament.

After a valid result is entered, the match winner is stored and the bracket is refreshed.

### 3.5 BYE — automatic advancement

A **BYE** occurs when a player has no opponent in a round.

The application represents the missing opponent with a `null` player reference. The `autoWinBye()` logic automatically assigns the win to the available player, allowing them to advance without entering a match result.

### 3.6 RET — player retirement

The application also handles a player retiring during a match.

A result containing `RET` indicates that the match ended because one player retired. The score parser evaluates the sets already played and determines the player who was leading at the time of retirement.

The match is then marked as completed with the resulting winner.

### 3.7 Dynamic bracket and tournament progression

The bracket is updated as results are entered.

- Completed matches display the winner.
- The next round is generated from the winners of the current round.
- The interface displays the rounds side by side.
- The tournament winner is highlighted when the final match is completed.
- The tournament state is saved after updates.

This allows the organizer to follow the competition without manually creating new rounds or copying winners.

### 3.8 Player ranking

The ranking section collects player results from saved tournaments.

It provides:

- Ranking based on the number of tournament victories.
- Alphabetical sorting.
- Search and filtering by player name.
- A list of tournaments won by each player.
- Special visual markers for the top three positions.

The ranking is calculated from the saved tournament files, so it can include results from multiple competitions.

### 3.9 Tournament persistence

Tournament data is saved locally through Java serialization.

The application can:

- Save a tournament to a `.dat` file.
- Load a previously saved tournament.
- Delete a saved tournament.
- Restore the tournament state, including its players, rounds and match results.

The application also maintains a separate `albo.dat` file for the tournament winners' hall of fame.

The documented persistence mechanism uses `ObjectOutputStream` and `ObjectInputStream`. Tournament data is written through a temporary file before replacing the saved file, helping reduce the risk of incomplete saves.

---

## 4. User Interface

The interface is developed with **Java Swing** and uses a dark green visual theme inspired by tennis courts. It is designed primarily for full-screen desktop use.

### Main screens

| Screen | Purpose |
|---|---|
| Home | Create, load or delete tournaments; open player rankings |
| Player Registration | Enter and validate participant information |
| Tournament Bracket | View rounds, matches and winners |
| Match Result | Enter and validate a match score |
| Player Ranking | Search and sort players by tournament victories |

The screenshots below illustrate the interface documented during the project design.

### Interface overview

The project documentation includes screenshots of the Home, Player Registration, Tournament Bracket and Player Ranking screens. The interface uses a dark green background, contrasting action buttons and a layout designed primarily for full-screen desktop use.

| Screen | Main elements |
|---|---|
| Home | New Tournament, Load Tournament, Delete Tournament and Ranking actions |
| Player Registration | Input fields for player details, an added-player list and the Start Tournament action |
| Tournament Bracket | Round columns, selectable matches and highlighted winners |
| Player Ranking | Victory sorting, alphabetical sorting and a live search field |

The bracket screenshot in the project documentation shows rounds arranged from left to right, with completed matches and winners highlighted in green. The ranking screen provides controls to sort players by victories or alphabetically and to search by name.

---

## 5. Application Architecture

The project follows an object-oriented design. Each main concept in the tournament domain is represented by a dedicated Java class.

```mermaid
classDiagram
    class Torneo {
        -String nome
        -List~Giocatore~ giocatori
        -List~Turno~ turni
        +creaTabellone()
        +nextTurno()
        +turnoCompletato()
        +aggiungiAlboDOro()
    }

    class Turno {
        -List~Partita~ partite
        +genera()
        +autoWinBye()
        +getVincitori()
        +completato()
    }

    class Partita {
        -Giocatore g1
        -Giocatore g2
        -Giocatore vincitore
        -String risultato
        +setRisultato()
        +autoWinBye()
        +setRetired()
    }

    class Giocatore {
        -String nome
        -String cognome
        -String dataNascita
        -String numeroTessera
        -String circolo
    }

    class ScoreParser {
        +vincitoreMatch()
    }

    Torneo "1" *-- "1..*" Turno
    Turno "1" *-- "1..*" Partita
    Partita --> Giocatore
    Partita ..> ScoreParser
```

### Main classes

| Class | Responsibility |
|---|---|
| `GestioneTorneo` | Application entry point; opens the Home screen |
| `Home` | Main menu, tournament loading and deletion |
| `InserimentoGiocatori` | Player registration and input validation |
| `Giocatore` | Stores player information |
| `Partita` | Stores match information, results and winner |
| `Turno` | Groups matches belonging to the same tournament round |
| `Torneo` | Coordinates players, rounds, bracket progression and final winner |
| `TabelloneFrame` | Displays and refreshes the graphical bracket |
| `RankingGiocatori` | Builds and displays the player ranking |
| `ScoreParser` | Validates tennis scores and determines match winners |
| `AlboDOro` | Stores and retrieves tournament champions |
| `AppState` | Maintains the reference to the current tournament |

### Class relationships

- A `Torneo` contains multiple `Turno` objects.
- Each `Turno` contains multiple `Partita` objects.
- Each `Partita` references the two participating `Giocatore` objects and the winner.
- `ScoreParser` is used by match logic to interpret the entered score.
- The domain classes implement `Serializable` so tournament data can be saved and restored.

---

## 6. Data Flow

The main tournament workflow can be summarized as follows:

```mermaid
flowchart TD
    A([Start application]) --> B[Home screen]
    B --> C[Create a new tournament]
    C --> D[Register players]
    D --> E[Validate player information]
    E --> F[Generate random bracket]
    F --> G[Display first round]
    G --> H[Select a match]
    H --> I[Enter match score]
    I --> J{Valid score?}
    J -- No --> I
    J -- Yes --> K[Determine winner]
    K --> L[Update bracket and save]
    L --> M{Round completed?}
    M -- No --> H
    M -- Yes --> N{Final round?}
    N -- No --> O[Generate next round]
    O --> G
    N -- Yes --> P[Declare tournament winner]
    P --> Q[Update hall of fame]
    Q --> R([Tournament completed])
```

---

## 7. Project Structure

The main source files documented for the application are:

```text
src/
├── GestioneTorneo.java
├── Home.java
├── InserimentoGiocatori.java
├── Giocatore.java
├── Partita.java
├── Turno.java
├── TabelloneFrame.java
├── RankingGiocatori.java
├── ScoreParser.java
├── AlboDOro.java
└── AppState.java
```

The exact folder and package structure may differ depending on how the source files are organized in the repository.

---

## 8. Data Storage

Tournament files are stored in the application's working directory as serialized `.dat` files.

The hall of fame is stored separately in:

```text
albo.dat
```

The application uses Java serialization to preserve tournament objects and restore them when a saved competition is loaded.

**Important:** these files contain local application data. They are not source-code dependencies and should be treated as generated runtime data.

---

## 9. Known Limitations

- The application is a Java desktop program and requires a compatible Java environment.
- The graphical interface is designed primarily for desktop, full-screen use.
- Tournament and ranking data are stored locally; the documented implementation does not describe a centralized database or online synchronization.
- The ranking is calculated from the tournament files available to the application.
- Match-score validation follows the tennis score formats implemented by `ScoreParser`; it is not a complete official tournament-management or federation-ranking system.

---

## 10. Author

**Developed by Lorenzo Errighi**

A Java project focused on object-oriented programming, graphical user interface design, tournament logic, score validation and data persistence.

---

<div align="center">

**Tennis Tournament Manager**

*Organize matches. Track every result. Find the champion.*

</div>
