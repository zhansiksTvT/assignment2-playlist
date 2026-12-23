public class LabTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean ok) {
        if (ok) {

            passed++;
            System.out.println("PASS: " + name);
        } else {

            failed++;
            System.out.println("FAIL: " + name);
        }
    }

    public static void main(String[] args) {
        Artist artist = new Artist("Aru Nova", "pop", 2018);

        // normal cases
        check("artist toString", artist.toString().equals("Aru Nova (pop, since 2018)"));
        Song a = new Song("A", artist, 185);
        check("duration 185 is 3:05", a.duration().equals("3:05"));
        a.play();
        a.play();
        a.like();
        check("like rate is 0.5", a.likeRate() == 0.5);

        Song b = new Song("B", artist, 60);
        Song c = new Song("C", artist, 100);

        Playlist p = new Playlist("Test", 3);
        p.add(a);
        p.add(b);
        p.add(c);
        check("total seconds", p.totalSeconds() == 345);
        check("most played", p.mostPlayed() == a);
        check("moveUp swaps songs", p.moveUp(1) && p.get(0) == b && p.get(1) == a);
        check("remove leaves no gap", p.remove(0) == b && p.getCount() == 2
                && p.get(0) == a && p.get(1) == c && p.get(2) == null);


        check("year 1900 is kept", new Artist("X", "pop", 1900).getDebutYear() == 1900);
        check("year 2027 is unknown", new Artist("X", "pop", 2027).getDebutYear() == 0);
        check("active in debut year", artist.isActiveIn(2018) && !artist.isActiveIn(2017));
        check("3600 seconds is kept", new Song("X", artist, 3600).getSeconds() == 3600);
        check("3601 seconds is unknown", new Song("X", artist, 3601).getSeconds() == 0);
        check("capacity 0 becomes 1", new Playlist("X", 0).getCapacity() == 1);

        check("capacity 101 becomes 100", new Playlist("X", 101).getCapacity() == 100);
        check("empty playlist has no most played", new Playlist("X", 5).mostPlayed() == null);
        Playlist tie = new Playlist("Tie", 2);
        tie.add(b);
        tie.add(c);
        check("first song wins on a tie", tie.mostPlayed() == b);
        check("full playlist rejects a song", !tie.add(a));


        check("null artist name", new Artist(null, "pop", 2018).getName().equals("Unknown artist"));
        Song bad = new Song(" ", null, -5);
        check("blank title", bad.getTitle().equals("Untitled"));
        check("null artist in song", bad.getArtist().getName().equals("Unknown artist"));
        check("unknown duration", bad.duration().equals("-:--"));
        check("like without plays", !bad.like() && bad.getLikes() == 0);
        check("add null", !p.add(null));

        check("add the same song twice", !p.add(a) && p.getCount() == 2);
        check("bad index in get and remove", p.get(-1) == null && p.remove(2) == null);
        check("moveUp(0) does nothing", !p.moveUp(0) && p.get(0) == a);


        Song[] copy = p.getSongs();
        copy[0] = null;
        check("getSongs returns a copy", copy.length == 2 && p.get(0) == a);

        System.out.println();
        System.out.println("Passed: " + passed + ", failed: " + failed);
    }
}