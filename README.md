# Assignment 2: Playlist

## 1. What the program does & Class Diagram
This Java program builds the core of a music app with three classes: `Artist`, `Song`, and `Playlist`. `Artist` is immutable after creation (`final` fields, no setters), while `Song` belongs to one `Artist` and tracks plays, likes (at most one per play), like rate, and formatted duration. `Playlist` stores `Song` references in a fixed-size array (`1..100`) without duplicates, supporting reordering (`moveUp`), gap-free removal (`remove`), playback statistics (`totalSeconds`, `mostPlayed`), and defensive copying (`getSongs`). `Main` demonstrates shared songs and input validation, and `LabTests` runs 14 automated checks covering normal, boundary, invalid, and copy cases.

![UML Class Diagram](docs/classes.png)

## 2. How to compile, run & screenshots
From the repository root directory (Java 17+, no `package` line):

```bash
javac -d out src/*.java
java -cp out Main
java -cp out LabTests
```

### Main Output
![Main Output](docs/screenshots/main-output.png)

### LabTests Output
![LabTests Output](docs/screenshots/tests-output.png)

## 3. Reflection
- **Why may `getArtist()` return the object itself, while `getSongs()` must return a new array?**
  `Artist` is immutable: all of its fields are `private final`, there are no setters, and `String`/`int` cannot be changed, so returning the `Artist` reference directly cannot corrupt a `Song`. A Java array (`Song[]`), however, is mutable; if `getSongs()` returned the internal `songs` array, external code could overwrite slots with `null`, insert duplicates, or break `count`. Returning a new array of length `count` protects the playlist's internal state while still referencing the same `Song` objects.
- **Why is the link between `Playlist` and `Song` an aggregation?**
  A `Song` exists independently of any `Playlist` and can appear in several playlists at the same time (as shown by the shared song in `Favorites` and `Road Trip`). Removing a song from a playlist or discarding a playlist does not destroy the `Song` object itself.
- **One bug I met and how I fixed it:**
  While implementing `likeRate()` in `Song.java`, writing `likes / plays` performed integer division and returned `0.0` whenever `likes < plays` (for example, `1 / 2` evaluated to `0`). Casting to `double` with `(double) likes / plays` fixed the calculation so ratios like `0.5` and `0.75` are returned accurately.

## 4. AI Use
Used AI to understand the assignment structure, Git workflow, and UML syntax; IDE AI code completion was turned off.