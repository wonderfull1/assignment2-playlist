public class Main {
    public static void main(String[] args) {
        System.out.println("=== 1. Invalid inputs ===");
        Artist invalidArtist = new Artist("   ", "", 2030);
        Song invalidSong = new Song("", null, -15);
        System.out.println("Invalid artist -> " + invalidArtist);
        System.out.println("Invalid song   -> " + invalidSong);

        System.out.println("\n=== 2. Artists and songs ===");
        Artist a1 = new Artist("Aru Nova", "pop", 2018);
        Artist a2 = new Artist("Leo Rain", "indie", 2020);

        Song s1 = new Song("Zhangir", a1, 185);
        Song s2 = new Song("Night Drive", a1, 214);
        Song s3 = new Song("City Lights", a2, 162);
        Song s4 = new Song("Morning Dew", a2, 240);

        System.out.println("Artist 1: " + a1 + " | active in 2026: " + a1.isActiveIn(2026));
        System.out.println("Artist 2: " + a2 + " | active in 2019: " + a2.isActiveIn(2019));
        System.out.println("s1 and s2 share same Artist object: " + (s1.getArtist() == s2.getArtist()));

        System.out.println("\n=== 3. Two playlists sharing one song ===");
        Playlist favorites = new Playlist("Favorites", 5);
        favorites.add(s1);
        favorites.add(s2);
        favorites.add(s3);

        Playlist roadTrip = new Playlist("Road Trip", 4);
        roadTrip.add(s1);
        roadTrip.add(s4);

        favorites.playAll();
        favorites.playAll();
        roadTrip.playAll();
        roadTrip.playAll();

        s1.like();
        s1.like();
        s1.like();
        s2.like();
        s4.like();
        s4.like();
        boolean extraLike = s4.like();
        System.out.println("Extra like on s4 (already 2 likes / 2 plays): " + extraLike);
        System.out.println("s1 likeRate: " + s1.likeRate());

        favorites.printReport();
        roadTrip.printReport();

        System.out.println("\n=== 4. Proof shared song has same plays in both playlists ===");
        System.out.println("Same Song object (==): " + (favorites.get(0) == roadTrip.get(0)));
        System.out.println("Plays in Favorites: " + favorites.get(0).getPlays());
        System.out.println("Plays in Road Trip: " + roadTrip.get(0).getPlays());

        System.out.println("\n=== 5. mostPlayed, moveUp and remove ===");
        System.out.println("Most played in Favorites: " + favorites.mostPlayed());
        System.out.println("moveUp(2) result: " + favorites.moveUp(2));
        favorites.printReport();

        Song removed = favorites.remove(1);
        System.out.println("Removed at index 1: " + removed);
        favorites.printReport();

        System.out.println("\n=== 6. Proof getSongs() returns a copy ===");
        Song[] copy = favorites.getSongs();
        copy[0] = null;
        System.out.println("copy[0] after edit:          " + copy[0]);
        System.out.println("favorites.get(0) unchanged:  " + favorites.get(0));
    }
}