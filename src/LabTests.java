public class LabTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(boolean condition, String label) {
        if (condition) {
            passed++;
            System.out.println("PASS " + label);
        } else {
            failed++;
            System.out.println("FAIL " + label);
        }
    }

    public static void main(String[] args) {
        // --- Normal cases (4) ---
        Artist a1 = new Artist("Aru Nova", "pop", 2018);
        check(
                a1.getName().equals("Aru Nova")
                        && a1.getGenre().equals("pop")
                        && a1.getDebutYear() == 2018
                        && a1.isActiveIn(2020)
                        && a1.toString().equals("Aru Nova (pop, since 2018)"),
                "Normal 1: valid Artist fields, isActiveIn and toString"
        );

        Song normalSong = new Song("Track", a1, 185);
        normalSong.play();
        normalSong.play();
        boolean likedOnce = normalSong.like();
        check(
                normalSong.duration().equals("3:05")
                        && likedOnce
                        && normalSong.getPlays() == 2
                        && normalSong.getLikes() == 1
                        && Math.abs(normalSong.likeRate() - 0.5) < 0.0001,
                "Normal 2: Song duration, play, like and likeRate"
        );

        Playlist pNormal = new Playlist("Mix", 5);
        Song n1 = new Song("One", a1, 120);
        Song n2 = new Song("Two", a1, 180);
        pNormal.add(n1);
        pNormal.add(n2);
        pNormal.playAll();
        n2.play();
        check(
                pNormal.getCount() == 2
                        && pNormal.totalSeconds() == 300
                        && pNormal.mostPlayed() == n2,
                "Normal 3: Playlist add, playAll, totalSeconds and mostPlayed"
        );

        Playlist pOrder = new Playlist("Order", 5);
        Song o1 = new Song("First", a1, 60);
        Song o2 = new Song("Second", a1, 60);
        Song o3 = new Song("Third", a1, 60);
        pOrder.add(o1);
        pOrder.add(o2);
        pOrder.add(o3);
        boolean moved = pOrder.moveUp(2);
        Song removed = pOrder.remove(1);
        check(
                moved
                        && removed == o3
                        && pOrder.getCount() == 2
                        && pOrder.get(0) == o1
                        && pOrder.get(1) == o2
                        && pOrder.get(2) == null,
                "Normal 4: Playlist moveUp and remove shift without gaps"
        );

        // --- Boundary cases (4) ---
        Artist a1900 = new Artist("Old", "jazz", 1900);
        Artist a2026 = new Artist("New", "pop", 2026);
        check(
                a1900.getDebutYear() == 1900
                        && a2026.getDebutYear() == 2026
                        && a2026.isActiveIn(2026)
                        && !a2026.isActiveIn(2025),
                "Boundary 1: Artist debutYear 1900/2026 and exact isActiveIn year"
        );

        Song minSong = new Song("Min", a1900, 1);
        Song maxSong = new Song("Max", a1900, 3600);
        boolean likeBeforePlay = minSong.like();
        minSong.play();
        boolean firstLike = minSong.like();
        boolean secondLike = minSong.like();
        check(
                minSong.duration().equals("0:01")
                        && maxSong.duration().equals("60:00")
                        && !likeBeforePlay
                        && firstLike
                        && !secondLike,
                "Boundary 2: Song seconds 1/3600 and at most one like per play"
        );

        Playlist pLow = new Playlist("Low", 0);
        Playlist pHigh = new Playlist("High", 150);
        boolean addToOne = pLow.add(o1);
        boolean addOverflow = pLow.add(o2);
        check(
                pLow.getCapacity() == 1
                        && pHigh.getCapacity() == 100
                        && addToOne
                        && !addOverflow,
                "Boundary 3: Playlist capacity clamped 1..100 and full add rejected"
        );

        Playlist pTie = new Playlist("Tie", 3);
        Song t1 = new Song("Tie A", a1, 100);
        Song t2 = new Song("Tie B", a1, 100);
        pTie.add(t1);
        pTie.add(t2);
        pTie.playAll();
        check(
                pTie.mostPlayed() == t1
                        && !pTie.moveUp(0)
                        && !pTie.moveUp(2)
                        && pTie.moveUp(1),
                "Boundary 4: mostPlayed returns first on tie and moveUp bounds"
        );

        // --- Invalid cases (4) ---
        Artist bad1 = new Artist("   ", null, 1899);
        Artist bad2 = new Artist(null, "  ", 2027);
        check(
                bad1.getName().equals("Unknown artist")
                        && bad1.getGenre().equals("other")
                        && bad1.getDebutYear() == 0
                        && !bad1.isActiveIn(2026)
                        && bad1.toString().equals("Unknown artist (other)")
                        && bad2.getName().equals("Unknown artist")
                        && bad2.getGenre().equals("other")
                        && bad2.getDebutYear() == 0,
                "Invalid 1: Artist blank name/genre and out-of-range year"
        );

        Song badS1 = new Song("  ", null, 3601);
        Song badS2 = new Song(null, a1, -10);
        check(
                badS1.getTitle().equals("Untitled")
                        && badS1.getArtist().getName().equals("Unknown artist")
                        && badS1.getArtist().getGenre().equals("other")
                        && badS1.getArtist().getDebutYear() == 0
                        && badS1.getSeconds() == 0
                        && badS1.duration().equals("-:--")
                        && badS1.likeRate() == 0.0
                        && badS2.getTitle().equals("Untitled")
                        && badS2.getSeconds() == 0,
                "Invalid 2: Song blank title, null artist and out-of-range seconds"
        );

        Playlist badP = new Playlist("   ", 5);
        boolean addNull = badP.add(null);
        boolean addFirst = badP.add(n1);
        boolean addDuplicate = badP.add(n1);
        check(
                badP.getName().equals("New playlist")
                        && !addNull
                        && addFirst
                        && !addDuplicate
                        && badP.getCount() == 1,
                "Invalid 3: Playlist blank name, null add and duplicate rejected"
        );

        Playlist emptyP = new Playlist("Empty", 3);
        check(
                emptyP.mostPlayed() == null
                        && emptyP.get(-1) == null
                        && emptyP.get(0) == null
                        && emptyP.remove(-1) == null
                        && emptyP.remove(0) == null
                        && !emptyP.moveUp(1),
                "Invalid 4: empty Playlist and out-of-bounds indices return safely"
        );

        // --- Defensive copy & shared song checks (2) ---
        Playlist pCopy = new Playlist("Copy", 3);
        pCopy.add(o1);
        pCopy.add(o2);
        Song[] arr = pCopy.getSongs();
        arr[0] = null;
        check(
                arr.length == 2
                        && pCopy.get(0) == o1
                        && pCopy.getSongs()[0] == o1
                        && emptyP.getSongs().length == 0,
                "Copy check: getSongs() returns an independent array of length count"
        );

        Song shared = new Song("Shared", a1, 100);
        Playlist pa = new Playlist("A", 2);
        Playlist pb = new Playlist("B", 2);
        pa.add(shared);
        pb.add(shared);
        pa.playAll();
        check(
                pa.get(0) == pb.get(0)
                        && pa.get(0).getPlays() == 1
                        && pb.get(0).getPlays() == 1,
                "Aggregation check: same Song object shared across two playlists"
        );

        System.out.println("\nPassed: " + passed + ", Failed: " + failed);
    }
}