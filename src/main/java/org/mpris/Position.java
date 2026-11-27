package org.mpris;

import org.freedesktop.dbus.DBusPath;

/**
 * Argument of the SetPosition method
 */
public class Position {
    private DBusPath path;
    private Long position;

    /**
     * @param path The currently playing track's identifier.
     *             /org/mpris/MediaPlayer2/TrackList/NoTrack is not a valid value for this argument.
     * @param position Track position in microseconds, between 0 and the track length.
     */
    public Position(DBusPath path, Long position) {
        this.path = path;
        this.position = position;
    }

    /**
     * @return The identifier of the track whose position should be set.
     */
    public DBusPath getPath() {
        return path;
    }

    /**
     * @return Time in microseconds
     */
    public Long getPosition() {
        return position;
    }
}
