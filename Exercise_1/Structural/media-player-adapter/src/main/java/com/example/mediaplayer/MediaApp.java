package com.example.mediaplayer;

import com.example.mediaplayer.core.AudioPlayer;
import java.util.Scanner;

public class MediaApp {

    public static void main(String[] args) {
        AudioPlayer audioPlayer = new AudioPlayer();

        // Use try-with-resources to ensure the scanner is closed automatically
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter media type to play (mp3, mp4, vlc): ");
            String mediaType = scanner.nextLine().toLowerCase().trim();

            System.out.print("Enter file name (e.g., mySong.mp3): ");
            String fileName = scanner.nextLine().trim();

            System.out.println("\nAttempting to play '" + fileName + "'...");

            // Use try-catch to handle exceptions for unsupported formats gracefully
            try {
                audioPlayer.play(mediaType, fileName);
            } catch (IllegalArgumentException e) {
                System.err.println(" Error: " + e.getMessage());
            }

        } catch (Exception e) {
            System.err.println("An unexpected error occurred: " + e.getMessage());
        }
    }
}