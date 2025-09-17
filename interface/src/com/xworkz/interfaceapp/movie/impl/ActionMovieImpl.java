package com.xworkz.interfaceapp.movie.impl;

import com.xworkz.interfaceapp.movie.Movie;

public class ActionMovieImpl implements Movie {
    @Override
    public void play() {
        System.out.println("Playing the ActionMovie");
    }

    @Override
    public void pause() {
        System.out.println("Pausing the ActionMovie");

    }

    @Override
    public void stop() {
        System.out.println("Stopping the ActionMovie");
    }
}
