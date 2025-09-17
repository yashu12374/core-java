package com.xworkz.interfaceapp.music;

import com.xworkz.interfaceapp.music.impl.SpotifyAppImpl;

public class MusicRunner {
    public static void main(String[] args) {
        Music music = new SpotifyAppImpl();
        music.playSong();
        music.pauseSong();
        music.downloadSong();
    }
}
