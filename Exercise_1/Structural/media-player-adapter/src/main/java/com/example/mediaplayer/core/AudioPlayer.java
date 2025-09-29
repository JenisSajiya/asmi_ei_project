package com.example.mediaplayer.core;

import com.example.mediaplayer.adapter.MediaAdapter;

/**
 * The client class that natively supports MP3 and uses an adapter for other formats.
 */
public class AudioPlayer implements MediaPlayer {

    @Override
    public void play(String audioType, String fileName) {
        // In-built support to play mp3 music files
        if ("mp3".equalsIgnoreCase(audioType)) {
            System.out.println("Playing MP3 file. Name: " + fileName);
        }
        // Use the adapter for other formats
        else if ("vlc".equalsIgnoreCase(audioType) || "mp4".equalsIgnoreCase(audioType)) {
            MediaAdapter mediaAdapter = new MediaAdapter(audioType);
            mediaAdapter.play(audioType, fileName);
        } else {
            // Throw an exception for unsupported file types
            throw new IllegalArgumentException("Invalid media type. " + audioType + " format not supported");
        }
    }
}