public class Main {
    public static void main(String[] args) {
        System.out.println("=== Artists and songs ===");

        Artist aru = new Artist("Aru Nova", "pop", 2018);

        Artist steppe = new Artist("Steppe Band", "rock", 2005);
        System.out.println(aru);

        System.out.println(steppe);

        Song song1 = new Song("Morning Light", aru, 185);
        Song song2 = new Song("City Rain", aru, 210);
        Song song3 = new Song("Long Road", steppe, 254);

        Song song4 = new Song("Kirill", steppe, 199);
        System.out.println(song1);


        System.out.println(song2);
        System.out.println(song3);
        System.out.println(song4);
        System.out.println("Same artist object: " + (song1.getArtist() == song2.getArtist()));

        System.out.println();
        System.out.println("=== Invalid data ===");
        Artist badArtist = new Artist("  ", null, 1500);
        Song badSong = new Song(null, null, -5);

        System.out.println(badArtist);

        System.out.println(badSong);

        System.out.println();

        System.out.println("=== Two playlists ===");
        Playlist road = new Playlist("Road trip", 5);
        road.add(song1);
        road.add(song2);

        road.add(song3);

        Playlist evening = new Playlist("Evening", 3);
        evening.add(song4);
        evening.add(song1); // song1 is in both playlists

        road.playAll();

        road.playAll();
        evening.playAll();

        song1.like();
        song1.like();
        song3.like();

        road.printReport();
        evening.printReport();
        System.out.println("Like rate of " + song1.getTitle() + ": " + song1.likeRate());

        System.out.println();
        System.out.println("=== Shared song ===");
        System.out.println("Plays in Road trip: " + road.get(0).getPlays());
        System.out.println("Plays in Evening: " + evening.get(1).getPlays());
        System.out.println("Same object: " + (road.get(0) == evening.get(1)));

        System.out.println();
        System.out.println("=== mostPlayed, moveUp, remove ===");
        System.out.println("Most played: " + road.mostPlayed());
        System.out.println("moveUp(2): " + road.moveUp(2));
        road.printReport();
        System.out.println("Removed: " + road.remove(0));
        road.printReport();

        System.out.println();

        System.out.println("=== getSongs() returns a copy ===");
        Song[] copy = road.getSongs();

        copy[0] = null;
        System.out.println("copy[0]: " + copy[0]);
        System.out.println("Playlist still has: " + road.get(0));
    }
}