package unit3.patterns;

import java.util.EventListener;

public interface TrackChangedListener extends EventListener {
    void onTrackChanged(TrackChangedEvent event);
}
