package unit3.patterns;

import java.util.EventObject;

public class TrackChangedEvent extends EventObject {
    private final String trackTitle;

    public TrackChangedEvent(Object source, String trackTitle) {
        super(source);
        this.trackTitle = trackTitle;
    }

    public String getTrackTitle() {
        return trackTitle;
    }
}
