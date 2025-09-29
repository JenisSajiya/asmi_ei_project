package com.example.mediaplayer.advanced;

/**
 * The adaptee interface with methods incompatible with MediaPlayer.
 */
public interface AdvancedMediaPlayer {
    void playVlc(String fileName);
    void playMp4(String fileName);
}