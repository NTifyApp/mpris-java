package org.mpris.mpris;

/**
 * The loop / repeat status
 */
public enum LoopStatus {
    /** Playback stops when there are no more tracks */
    NONE("None"),
    /** The current track is repeated */
    TRACK("Track"),
    /** Playback loops through the list of tracks */
    PLAYLIST("Playlist");

    private final String asString;
    LoopStatus(String asString) {
        this.asString = asString;
    }

    public String GetAsString() {
        return asString;
    }

    @Override
    public String toString() {
        return asString;
    }
}
