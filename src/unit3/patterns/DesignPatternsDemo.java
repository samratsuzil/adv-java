package unit3.patterns;

import java.util.Arrays;

public class DesignPatternsDemo {
    public static void main(String[] args) {
        PlaylistBean playlist = new PlaylistBean();
        playlist.setPlaylistName("Study Lo-Fi");
        playlist.setShuffleEnabled(true);
        playlist.setTracks(1, "Deep Focus");

        playlist.addTrackChangedListener(event ->
                System.out.println("Now playing: " + event.getTrackTitle()));

        System.out.println("Playlist: " + playlist.getPlaylistName() +
                " | Shuffle: " + playlist.isShuffleEnabled());
        System.out.println("All Tracks: " + Arrays.toString(playlist.getTracks()));
        playlist.playTrackAt(1);
    }
}
