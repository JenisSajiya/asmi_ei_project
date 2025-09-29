Media Player – Adapter Pattern

Use Case
A media player application supports playing MP3 files but needs to support MP4 and VLC formats as well. Instead of rewriting the player, an Adapter is used to integrate these formats seamlessly.

Design Pattern
Adapter Pattern

Converts the interface of a class into another interface clients expect.

Allows classes with incompatible interfaces to work together.

How it Relates to the Use Case

Existing AudioPlayer supports MP3.

MediaAdapter adapts MP4Player and VLCPlayer to work with AudioPlayer.

Classes

MediaPlayer: Interface with play(fileType, fileName).

AudioPlayer: Implements MediaPlayer, directly supports MP3.

MediaAdapter: Adapts MP4 and VLC players to MediaPlayer.

MP4Player, VLCPlayer: Advanced players.

MediaApp: Main application demonstrating playback of different file types.