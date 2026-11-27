# mpris-java

100% Pure java implementation of MPRIS (MPRIS D-Bus Interface Specification)
[Go To Spec](https://specifications.freedesktop.org/mpris/)

## Description
Taken from the freedesktop.org site:

The Media Player Remote Interfacing Specification is a standard D-Bus interface which aims to provide a common programmatic API for controlling media players.

It provides a mechanism for discovery, querying and basic playback control of compliant media players, as well as a tracklist interface which is used to add context to the active media item.

## Usage with Maven

Requires Java 8 or newer and a D-Bus session bus.

Add the dependency to your `pom.xml` and replace `VERSION` with the
[latest version on Maven Central](https://central.sonatype.com/artifact/de.werwolf2303/mpris-java):

```xml
<dependency>
    <groupId>de.werwolf2303</groupId>
    <artifactId>mpris-java</artifactId>
    <version>VERSION</version>
</dependency>
```

API documentation: [Javadoc](https://ntifyapp.werwolf2303.de/mpris-java/apidocs/)

## Example

### Basic Player

Taken from [NTify](https://github.com/NTifyApp/NTify)
```java
new MPRISBuilder()
    // Handle MPRIS Quit command
    .setOnQuit(new Runnable() {
        @Override
        public void run() {
            System.exit(0);
        }
    })
    // Handle MPRIS Raise command (bring the app to the foreground)
    .setOnRaise(new Runnable() {
        @Override
        public void run() {
            ContentPanel.frame.toFront();
        }
    })
    // Specify supported URI schemes (e.g., "spotify")
    .setSupportedUriSchemes("spotify")
    // Indicates that the application can be quit via MPRIS
    .setCanQuit(true)
    // Indicates that the application can be raised (brought to foreground) via MPRIS
    .setCanRaise(true)
    // Set the display name of the player
    .setIdentity(ApplicationUtils.getName())
    // Path to the .desktop file for the player (used for icon and identification)
    .setDesktopEntry(ApplicationUtils.getName())
    // Handle open URI requests for the supported schemes
    .setOnOpenURI(new TypeRunnable<String>() {
        @Override
        public void run(String value) {
            if (value.split(":").length == 3) {
                InstanceManager.getSpotifyPlayer()
                    .load(value, true, PublicValues.shuffle);
            }
        }
    })
    // Indicates that the player supports seeking
    .setCanSeek(true)
    // Indicates that the player can be controlled via MPRIS
    .setCanControl(true)
    // Indicates that playback can be started via MPRIS
    .setCanPlay(true)
    // Indicates that playback can be paused via MPRIS
    .setCanPause(true)
    // Indicates that the player can skip to the next track via MPRIS
    .setCanGoNext(true)
    // Indicates that the player can skip to the previous track via MPRIS
    .setCanGoPrevious(true)
    // Handle MPRIS seek command (adjust current playback position)
    .setOnSeek(new TypeRunnable<Long>() {
        @Override
        public void run(Long value) {
            InstanceManager.getPlayer().getPlayer().seek(
                (int) (InstanceManager.getPlayer().getPlayer().time()
                    + TimeUnit.MICROSECONDS.toMillis(value))
            );
        }
    })
    // Handle MPRIS Play/Pause toggle
    .setOnPlayPause(new Runnable() {
        @Override
        public void run() {
            InstanceManager.getPlayer().getPlayer().playPause();
        }
    })
    // Handle MPRIS Play command
    .setOnPlay(new Runnable() {
        @Override
        public void run() {
            InstanceManager.getPlayer().getPlayer().play();
        }
    })
    // Handle MPRIS Pause command
    .setOnPause(new Runnable() {
        @Override
        public void run() {
            InstanceManager.getPlayer().getPlayer().pause();
        }
    })
    // Handle MPRIS Next Track command
    .setOnNext(new Runnable() {
        @Override
        public void run() {
            InstanceManager.getPlayer().getPlayer().next();
        }
    })
    // Handle MPRIS Previous Track command
    .setOnPrevious(new Runnable() {
        @Override
        public void run() {
            InstanceManager.getPlayer().getPlayer().previous();
        }
    })
    // Handle MPRIS SetPosition command (set track position in microseconds)
    .setOnSetPosition(new TypeRunnable<Position>() {
        @Override
        public void run(Position value) {
            InstanceManager.getPlayer().getPlayer()
                .seek((int) TimeUnit.MICROSECONDS.toMillis(value.getPosition()));
        }
    })
    .build(ApplicationUtils.getName());
```

### TrackList and Playlists

Both interfaces are optional. They have to be added before calling `build`.

```java
TrackListImpl trackList = new TrackListImpl.TrackListBuilder()
    .setTracks(Collections.singletonList(new DBusPath("/org/example/track/1")))
    .setOnGoTo(new TypeRunnable<DBusPath>() {
        @Override
        public void run(DBusPath trackId) {
            // Play the track
        }
    })
    .build();

PlaylistsImpl playlists = new PlaylistsImpl.PlaylistsBuilder()
    .setPlaylistCount(1)
    .setOnGetPlaylists(new ReturnableTypeRunnable<List<Playlists.Playlist>, PlaylistsImpl.GetPlaylists>() {
        @Override
        public List<Playlists.Playlist> run(PlaylistsImpl.GetPlaylists request) {
            return Collections.singletonList(
                new Playlists.Playlist(new DBusPath("/org/example/playlist/1"), "Favorites", ""));
        }
    })
    .build();

MPRIS mpris = new MPRISBuilder()
    .addTrackListSupport(trackList)
    .addPlaylistsSupport(playlists)
    .setCanControl(true)
    .build("example");
```

## Publishing

Pushes to `master` that change `src/main` or `pom.xml` run the [publish workflow](.github/workflows/publish.yml).
It publishes to Maven Central if the version in `pom.xml` is not published yet, so bump the version to release changes.

The workflow needs these repository secrets:

| Secret | Content |
| --- | --- |
| `CENTRAL_USERNAME` | Username of a [Central Portal](https://central.sonatype.com) user token |
| `CENTRAL_PASSWORD` | Password of that token |
| `GPG_PRIVATE_KEY` | ASCII armored private signing key (`gpg --armor --export-secret-keys <key id>`) |
| `GPG_PASSPHRASE` | Passphrase of the key |

The namespace `de.werwolf2303` has to be verified in the Central Portal, and the public key has to be uploaded to a
key server such as `keyserver.ubuntu.com`.
