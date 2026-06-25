<<<<<<< HEAD
# FreelanceHub — A Freelancing Marketplace (Java Swing)

A desktop freelancing marketplace inspired by **Fiverr / Upwork**, built in **Java Swing**
for an Object-Oriented Programming course project. Clients browse and order gigs;
freelancers publish gigs, manage orders and collect ratings. All data is saved to disk
with plain-text file handling.

The entire interface is **custom-painted with Java 2D graphics** — gradient thumbnails,
circular avatars, painted star ratings, rounded cards with shadows, status badges,
a dark sidebar and hover effects — so it looks like a real marketplace, not a default
Swing form.

---

## How to run

You need a **JDK** installed (so `javac` works, not just `java`). Check with:

```
javac -version
```

### Option A — launcher script (easiest)
- **Windows:** double-click `run.bat`
- **Mac / Linux:** open a terminal in this folder and run `bash run.sh`

The script compiles everything into `bin/` and launches the app.

### Option B — manual
```
cd src
javac *.java
java Main
```

### Option C — IDE (NetBeans / IntelliJ / Eclipse / BlueJ)
Create a new Java project, drop **all** the `.java` files from `src/` into the
default package, and run **`Main.java`**.

> **First run:** there are no accounts yet. Register a freelancer and a client (see the
> demo flow below). The data files (`users.txt`, `gigs.txt`, `orders.txt`, `reviews.txt`)
> are created automatically next to where you run the app — close it and reopen it and
> everything is still there. That persistence is the file-handling requirement in action.

---

## Suggested demo flow (for your presentation)

1. **Register** a freelancer (choose *Freelancer*, add some skills).
2. As the freelancer, go to **Create Gig** and publish 1-2 gigs in different categories.
3. **Logout**, then **Register** a client (choose *Client*).
4. As the client, **Browse Gigs**, use the **search bar** and **category filter**, then **Order** a gig.
5. **Logout**, log back in as the freelancer -> **Orders** -> **Accept**, then **Mark Delivered**.
6. **Logout**, log in as the client -> **My Orders** -> **Confirm & Complete**, then **Leave Review** (1-5 stars).
7. Log back in as the freelancer -> the **Dashboard** stat cards and **Recent Reviews** update, and the average rating changes.

---

## Features

- **Authentication** — split-screen login / register with a gradient marketing panel; full input validation and friendly error dialogs.
- **Browse & Search** — responsive grid of gig cards with live text search and category filtering.
- **Graphical gig thumbnails** — each gig gets a generated cover: a category-coloured gradient plus a hand-drawn icon (pen, code brackets, document, play, trend line, music note, star).
- **Place / manage orders** — a full order lifecycle: Pending -> In Progress -> Delivered -> Completed (or Cancelled), with the right action buttons shown at each stage for each role.
- **Ratings & reviews** — clients rate freelancers 1-5 stars with a comment; the freelancer's running average updates and is shown with painted stars.
- **Freelancer dashboard** — stat cards (published gigs, active orders, total earnings, average rating) and a recent-reviews feed.
- **File persistence** — everything is read from and written to text files, so the app remembers users, gigs, orders and reviews between runs.

---

## OOP concepts demonstrated

| Concept | Where |
|---|---|
| **Abstraction** | `User` is an abstract base class with abstract methods (`getRole`, `getDashboardSummary`, `toFileString`). |
| **Inheritance** | `Client` and `Freelancer` extend `User`; many UI parts extend `RoundCard` / `JComponent`. |
| **Polymorphism** | `MainFrame.showDashboardFor()` builds the right dashboard from a `User` reference; overridden `toFileString()` / `paintComponent()`. |
| **Overloading** | `Freelancer` has two constructors (new user vs. loaded-from-file); static factory variants on `RoundedButton` / `Badge`. |
| **Encapsulation** | All model fields are `private` with getters/setters; `DataManager` hides all file I/O behind methods. |
| **Constructors & methods** | Used throughout the model and component classes. |
| **Arrays / collections** | `DataManager` stores users, gigs, orders and reviews in `ArrayList`s. |
| **Validation & error handling** | Form checks, `NumberFormatException` handling, try/catch around every file operation, malformed lines skipped safely. |

---

## Project structure

**Model / data layer**
- `User` (abstract), `Client`, `Freelancer` — accounts
- `Gig`, `Order`, `Review`, `OrderStatus` (enum) — marketplace data
- `DataManager` — all file handling (load/save users, gigs, orders, reviews)

**Custom UI component library (2D graphics)**
- `UI` — design system: colours, fonts, gradient/star/avatar paint helpers
- `RoundedButton`, `RoundCard`, `Avatar`, `Badge`, `StarRatingView`
- `GigThumbnail`, `GigCard`, `StatCard`, `OrderRow`
- `Sidebar` — dark navigation rail with painted icons
- `HintField` (placeholder search box), `WrapLayout` (responsive wrapping grid)

**Screens / controller**
- `AuthScreen` — login & register
- `ClientDashboard`, `FreelancerDashboard` — the two role workspaces
- `MainFrame` — main window, card navigation, owns the `DataManager`
- `Main` — entry point

---

*Built with Java Swing and Java 2D. No external libraries required.*
=======
# OBJECT-ORIENTED-PROGRAMMING-PROJECT
A freelance project developed for a client, demonstrating real-world problem-solving, development practices, and project implementation.
>>>>>>> a0836c0f71aee1f79f9e112deb728a08f1e5dbd0
