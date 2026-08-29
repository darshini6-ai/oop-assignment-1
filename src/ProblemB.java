abstract class Playlist {

    abstract void shufflePlay();
}

class FavoritesPlaylist extends Playlist {

    @Override
    void shufflePlay() {
        System.out.println("Playing favorite songs in shuffle mode.");
        System.out.println("1. Blinding Lights Remix");
        System.out.println("2. Shape of You");
        System.out.println("3. Perfect");
    }
}

public class ProblemB {

    public static void main(String[] args) {

        FavoritesPlaylist playlist = new FavoritesPlaylist();

        playlist.shufflePlay();
    }
}