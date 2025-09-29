package com.example.mediaplayer.adapter;

import com.example.mediaplayer.advanced.AdvancedMediaPlayer;
import com.example.mediaplayer.advanced.Mp4Player;
import com.example.mediaplayer.advanced.VlcPlayer;
import com.example.mediaplayer.core.MediaPlayer;

/**
 * The Adapter class that makes AdvancedMediaPlayer compatible with MediaPlayer.
 */
public class MediaAdapter implements MediaPlayer {

    private AdvancedMediaPlayer advancedMusicPlayer;

    public MediaAdapter(String audioType) {
        if ("vlc".equalsIgnoreCase(audioType)) {
            advancedMusicPlayer = new VlcPlayer();
        } else if ("mp4".equalsIgnoreCase(audioType)) {
            advancedMusicPlayer = new Mp4Player();
        }
    }

    @Override
    public void play(String audioType, String fileName) {
        if ("vlc".equalsIgnoreCase(audioType)) {
            advancedMusicPlayer.playVlc(fileName);
        } else if ("mp4".equalsIgnoreCase(audioType)) {
            advancedMusicPlayer.playMp4(fileName);
        }
    }
}