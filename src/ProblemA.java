class Song {
    String title;
    String artist;

    Song(String title, String artist) {
        this.title = title;
        this.artist = artist;
    }

    void play() {
        System.out.println("Title: " + title);
        System.out.println("Artist: " + artist);
    }
}

class RemixSong extends Song {
    String originalArtist;

    RemixSong(String title, String artist, String originalArtist) {
        super(title, artist);
        this.originalArtist = originalArtist;
    }

    @Override
    void play() {
        System.out.println("Title: " + title);
        System.out.println("Artist: " + artist);
        System.out.println("Original Artist: " + originalArtist);
    }
}

public class ProblemA {
    public static void main(String[] args) {

        RemixSong song = new RemixSong(
                "Blinding Lights Remix",
                "DJ Max",
                "The Weeknd"
        );

        song.play();
    }
}