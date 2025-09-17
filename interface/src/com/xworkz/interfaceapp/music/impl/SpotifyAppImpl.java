package com.xworkz.interfaceapp.music.impl;

import com.xworkz.interfaceapp.music.Music;

public class SpotifyAppImpl implements Music {
    @Override
    public void playSong() {
        System.out.println("SpotifyApp is playing a song");
    }

    @Override
    public void pauseSong() {
        System.out.println("SpotifyApp has paused the song");
    }

    @Override
    public void downloadSong() {
        System.out.println("SpotifyApp is downloading the song");
    }
}
