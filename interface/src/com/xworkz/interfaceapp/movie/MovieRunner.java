package com.xworkz.interfaceapp.movie;

import com.xworkz.interfaceapp.movie.impl.ActionMovieImpl;

public class MovieRunner {

    public static void main(String[] args) {

        Movie movie = new ActionMovieImpl();
        movie.play();
        movie.pause();
        movie.stop();
    }
}
