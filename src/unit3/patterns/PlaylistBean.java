package unit3.patterns;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class PlaylistBean implements Serializable {
    private static final long serialVersionUID = 1L;

    private String playlistName;          // Simple property
    private boolean shuffleEnabled;       // Boolean property
    private String[] tracks;              // Indexed property
    private final List<TrackChangedListener> listeners = new ArrayList<>();

    public PlaylistBean() {
        this.playlistName = "Default Mix";
        this.shuffleEnabled = false;
        this.tracks = new String[]{"Intro", "Theme", "Outro"};
    }

    // Simple property
    public String getPlaylistName() { return playlistName; }
    public void setPlaylistName(String playlistName) { this.playlistName = playlistName; }

    // Boolean property
    public boolean isShuffleEnabled() { return shuffleEnabled; }
    public void setShuffleEnabled(boolean shuffleEnabled) { this.shuffleEnabled = shuffleEnabled; }

    // Indexed property: array & single-element accessors
    public String[] getTracks() { return tracks.clone(); }
    public void setTracks(String[] tracks) { this.tracks = tracks.clone(); }

    public String getTracks(int index) { return tracks[index]; }
    public void setTracks(int index, String track) { this.tracks[index] = track; }

    // Event registration & removal
    public void addTrackChangedListener(TrackChangedListener listener) {
        listeners.add(listener);
    }

    public void removeTrackChangedListener(TrackChangedListener listener) {
        listeners.remove(listener);
    }

    // Exposed public Bean method
    public void playTrackAt(int index) {
        if (index >= 0 && index < tracks.length) {
            TrackChangedEvent evt = new TrackChangedEvent(this, tracks[index]);
            for (TrackChangedListener l : listeners) {
                l.onTrackChanged(evt);
            }
        }
    }
}
