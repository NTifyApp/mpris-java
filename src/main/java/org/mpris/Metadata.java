package org.mpris;

import org.freedesktop.dbus.DBusPath;
import org.freedesktop.dbus.types.Variant;

import java.net.URI;
import java.time.Instant;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Metadata of a track, created using {@link Builder}
 *
 * @see <a href="https://www.freedesktop.org/wiki/Specifications/mpris-spec/metadata/">MPRIS v2 metadata guidelines</a>
 */
public class Metadata {
    private Map<String, Variant<?>> internalMap;

    Metadata(final Map<String, Variant<?>> internalMap) {
        this.internalMap = internalMap;
    }

    Map<String, Variant<?>> getInternalMap() {
        return internalMap;
    }

    /**
     * Builds {@link Metadata}. Setting mpris:trackid is mandatory.
     */
    public static class Builder {
        private final Map<String, Variant<?>> internalMap = new HashMap<>();

        /**
         * Sets mpris:trackid<br>
         * A unique identity for this track within the context of an MPRIS object (eg: tracklist).
         *
         * @param trackID The value of mpris:trackid
         * @return This builder
         */
        public Builder setTrackID(DBusPath trackID) {
            internalMap.put("mpris:trackid", new Variant<>(trackID, "o"));
            return this;
        }

        /**
         * Sets mpris:length<br>
         * The duration of the track in microseconds.
         *
         * @param duration The value of mpris:length
         * @return This builder
         */
        public Builder setLength(long duration) {
            internalMap.put("mpris:length", new Variant<>(duration, "x"));
            return this;
        }

        /**
         * Sets mpris:artUrl<br>
         * The location of an image representing the track or album. Clients should not assume this will continue to exist when the media player stops giving out the URL.
         *
         * @param artURL The value of mpris:artUrl
         * @return This builder
         */
        public Builder setArtURL(URI artURL) {
            internalMap.put("mpris:artUrl", new Variant<>(artURL.toString(), "s"));
            return this;
        }

        /**
         * Sets xesam:album<br>
         * The album name.
         *
         * @param albumName The value of xesam:album
         * @return This builder
         */
        public Builder setAlbumName(String albumName) {
            internalMap.put("xesam:album", new Variant<>(albumName, "s"));
            return this;
        }

        /**
         * Sets xesam:albumArtist<br>
         * The album artist(s).
         *
         * @param albumArtists The value of xesam:albumArtist
         * @return This builder
         */
        public Builder setAlbumArtists(List<String> albumArtists) {
            internalMap.put("xesam:albumArtist", new Variant<>(albumArtists, "as"));
            return this;
        }

        /**
         * Sets xesam:artist<br>
         * The track artist(s).
         *
         * @param artists The value of xesam:artist
         * @return This builder
         */
        public Builder setArtists(List<String> artists) {
            internalMap.put("xesam:artist", new Variant<>(artists, "as"));
            return this;
        }

        /**
         * Sets xesam:asText<br>
         * The track lyrics.
         *
         * @param text The value of xesam:asText
         * @return This builder
         */
        public Builder setAsText(String text) {
            internalMap.put("xesam:asText", new Variant<>(text, "s"));
            return this;
        }

        /**
         * Sets xesam:audioBPM<br>
         * The speed of the music, in beats per minute.
         *
         * @param bpm The value of xesam:audioBPM
         * @return This builder
         */
        public Builder setAudioBPM(int bpm) {
            internalMap.put("xesam:audioBPM", new Variant<>(bpm, "i"));
            return this;
        }

        /**
         * Sets xesam:autoRating<br>
         * An automatically-generated rating, based on things such as how often it has been played. This should be in the range 0.0 to 1.0.
         *
         * @param autoRating The value of xesam:autoRating
         * @return This builder
         */
        public Builder setAutoRating(double autoRating) throws IllegalArgumentException {
            if (autoRating < 0.0 || autoRating > 1.0) {
                throw new IllegalArgumentException("autoRating must be between 0.0 and 1.0");
            }
            internalMap.put("xesam:autoRating", new Variant<>(autoRating, "d"));
            return this;
        }

        /**
         * Sets xesam:comment<br>
         * A (list of) freeform comment(s).
         *
         * @param comments The value of xesam:comment
         * @return This builder
         */
        public Builder setComments(List<String> comments) {
            internalMap.put("xesam:comment", new Variant<>(comments, "as"));
            return this;
        }

        /**
         * Sets xesam:composer<br>
         * The composer(s) of the track.
         *
         * @param composers The value of xesam:composer
         * @return This builder
         */
        public Builder setComposers(List<String> composers) {
            internalMap.put("xesam:composer", new Variant<>(composers, "as"));
            return this;
        }

        /**
         * Sets xesam:contentCreated<br>
         * When the track was created. Usually only the year component will be useful.
         *
         * @param date The value of xesam:contentCreated
         * @param offset The time zone offset of the date
         * @return This builder
         */
        public Builder setContentCreated(Date date, ZoneOffset offset) {
            Instant instant = date.toInstant();
            OffsetDateTime offsetDateTime = instant.atOffset(offset);
            DateTimeFormatter formatter = DateTimeFormatter.ISO_OFFSET_DATE_TIME;
            internalMap.put("xesam:contentCreated", new Variant<>(offsetDateTime.format(formatter), "s"));
            return this;
        }

        /**
         * Sets xesam:discNumber<br>
         * The disc number on the album that this track is from.
         *
         * @param discNumber The value of xesam:discNumber
         * @return This builder
         */
        public Builder setDiscNumber(int discNumber) {
            internalMap.put("xesam:discNumber", new Variant<>(discNumber, "i"));
            return this;
        }

        /**
         * Sets xesam:firstUsed<br>
         * When the track was first played.
         *
         * @param date The value of xesam:firstUsed
         * @param offset The time zone offset of the date
         * @return This builder
         */
        public Builder setFirstUsed(Date date, ZoneOffset offset) {
            Instant instant = date.toInstant();
            OffsetDateTime offsetDateTime = instant.atOffset(offset);
            DateTimeFormatter formatter = DateTimeFormatter.ISO_OFFSET_DATE_TIME;
            internalMap.put("xesam:firstUsed", new Variant<>(offsetDateTime.format(formatter), "s"));
            return this;
        }

        /**
         * Sets xesam:genre<br>
         * The genre(s) of the track.
         *
         * @param genres The value of xesam:genre
         * @return This builder
         */
        public Builder setGenres(List<String> genres) {
            internalMap.put("xesam:genre", new Variant<>(genres, "as"));
            return this;
        }

        /**
         * Sets xesam:lastUsed<br>
         * When the track was last played.
         *
         * @param date The value of xesam:lastUsed
         * @param offset The time zone offset of the date
         * @return This builder
         */
        public Builder setLastUsed(Date date, ZoneOffset offset) {
            Instant instant = date.toInstant();
            OffsetDateTime offsetDateTime = instant.atOffset(offset);
            DateTimeFormatter formatter = DateTimeFormatter.ISO_OFFSET_DATE_TIME;
            internalMap.put("xesam:lastUsed", new Variant<>(offsetDateTime.format(formatter), "s"));
            return this;
        }

        /**
         * Sets xesam:lyricist<br>
         * The lyricist(s) of the track.
         *
         * @param lyricists The value of xesam:lyricist
         * @return This builder
         */
        public Builder setLyricists(List<String> lyricists) {
            internalMap.put("xesam:lyricist", new Variant<>(lyricists, "as"));
            return this;
        }

        /**
         * Sets xesam:title<br>
         * The track title.
         *
         * @param title The value of xesam:title
         * @return This builder
         */
        public Builder setTitle(String title) {
            internalMap.put("xesam:title", new Variant<>(title, "s"));
            return this;
        }

        /**
         * Sets xesam:trackNumber<br>
         * The track number on the album disc.
         *
         * @param trackNumber The value of xesam:trackNumber
         * @return This builder
         */
        public Builder setTrackNumber(int trackNumber) {
            internalMap.put("xesam:trackNumber", new Variant<>(trackNumber, "i"));
            return this;
        }

        /**
         * Sets xesam:url<br>
         * The location of the media file.
         *
         * @param url The value of xesam:url
         * @return This builder
         */
        public Builder setURL(URI url) {
            internalMap.put("xesam:url", new Variant<>(url.toString(), "s"));
            return this;
        }

        /**
         * Sets xesam:useCount<br>
         * The number of times the track has been played.
         *
         * @param useCount The value of xesam:useCount
         * @return This builder
         */
        public Builder setUseCount(int useCount) {
            internalMap.put("xesam:useCount", new Variant<>(useCount, "i"));
            return this;
        }

        /**
         * Sets xesam:userRating<br>
         * A user-specified rating. This should be in the range 0.0 to 1.0.
         *
         * @param userRating The value of xesam:userRating
         * @return This builder
         */
        public Builder setUserRating(double userRating) throws IllegalArgumentException {
            if(userRating < 0.0 || userRating > 1.0) {
                throw new IllegalArgumentException("userRating must be between 0.0 and 1.0");
            }
            internalMap.put("xesam:userRating", new Variant<>(userRating, "d"));
            return this;
        }

        /**
         * @return The built metadata
         * @throws IllegalArgumentException If mpris:trackid was not set
         */
        public Metadata build() throws IllegalArgumentException {
            if(!internalMap.containsKey("mpris:trackid")) {
                throw new IllegalArgumentException("mpris:trackid not set");
            }
            return new Metadata(internalMap);
        }
    }
}
