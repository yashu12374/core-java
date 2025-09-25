package com.xworkz.theatreapp.theatre;

import com.xworkz.theatreapp.exception.*;
import com.xworkz.theatreapp.movie.Movie;

public class TheatreImpl implements Theatre {

    public TheatreImpl(int size){
    movies = new Movie[size];
    }
    public Movie[] movies;
    int index;

    @Override
    public boolean addMovie(Movie movie){
        boolean isMovieAdded = false;
        try {
            if (movie != null) {
                movies[index++] = movie;
                isMovieAdded = true;
            } else {
                throw new MovieNotAddedException("Invalid movie");
            }
        }catch (MovieNotAddedException e){
            e.printStackTrace();
        }
        return isMovieAdded;
    }
@Override
    public boolean updateMovieNameById(int existingId, String updateMovieName){
        boolean movieNameUpdate = false;
        try {
            for (Movie movie : this.movies) {
                if (movie.getMovieId() == existingId) {
                    movie.setMovieName(updateMovieName);
                    System.out.println("Movie name is update");
                    movieNameUpdate = true;
                } else {
                    throw new MovieNameNotUpdateByMovieIdException("Movie id is not found");
                }
            }
        }catch (MovieNameNotUpdateByMovieIdException e){
            e.printStackTrace();
        }
        return movieNameUpdate;
    }
@Override
    public boolean updateReleaseDateByMovieName(String movieName1,String updateReleaseDate){
        boolean ReleaseDateUpdate = false;
    try{
        if (movieName1 != null)
            for (Movie movie : this.movies){
                if (movie.getMovieName().equals(movieName1)){
                    movie.setReleaseDate(updateReleaseDate);
                    System.out.println("Release date update");
                    ReleaseDateUpdate = true;
                }else{
                    throw new MovieReleaseDateNotUpdateByMovieNameException("Movie name is not found");
                }
            }
        }catch (MovieReleaseDateNotUpdateByMovieNameException e){
        e.printStackTrace();
    }
        return ReleaseDateUpdate;
    }
@Override
    public boolean updateHeroByMovieName(String movieName,String updateHeroName){
        boolean heroNameUpdate = false;
    try {
        if (movieName != null) {
            for (Movie movie : this.movies) {
                if (movie.getMovieName().equals(movieName)) {
                    movie.setHero(updateHeroName);
                    System.out.println("Hero name update");
                    heroNameUpdate = true;
                } else {
                    throw new MovieHeroNotUpdateByMovieNameException("Movie name is not found");
                }
            }
        }
    }catch (MovieHeroNotUpdateByMovieNameException e){
        e.printStackTrace();
    }
            return heroNameUpdate;
        }
        @Override
        public boolean updateHeroineByMovieName(String movieName4,String updateHeroineName){
        boolean heroineNameUpdate = false;
    try {
        if (movieName4 != null)
            for (Movie movie : this.movies) {
                if (movie.getMovieName().equals(movieName4)) {
                    movie.setHeroine(updateHeroineName);
                    System.out.println("Heroine name update");
                    heroineNameUpdate = true;
                } else {
                    throw new MovieHeroineNotUpdateByMovieNameException("Movie name is not found");
                }
            }
    }catch (MovieHeroineNotUpdateByMovieNameException e){
        e.printStackTrace();
    }
        return heroineNameUpdate;
        }
@Override
        public boolean updateDirectorByMovieId(int movieId1, String updateDirectorName){
        boolean directorNameUpdate = false;
        try {
            if (movieId1 > 0)
                for (Movie movie : this.movies) {
                    if (movie.getMovieId() == movieId1) {
                        movie.setDirector(updateDirectorName);
                        System.out.println("Director name update");
                        directorNameUpdate = true;
                    } else {
                        throw new MovieDirectorNotUpdateByMovieIdException("Movie id is not found");
                    }
                }
        }catch (MovieDirectorNotUpdateByMovieIdException e){
            e.printStackTrace();
        }
        return directorNameUpdate;
        }
@Override
        public boolean updateProducerNameByMovieId(int movieId2,String updateProducerName){
        boolean producerNameUpdate = false;
        try {
            if (movieId2 > 0)
                for (Movie movie : this.movies) {
                    if (movie.getMovieId() == movieId2) {
                        movie.setProducer(updateProducerName);
                        System.out.println("Producer name update");
                        producerNameUpdate = true;
                    } else {
                        throw new MovieProducerNotUpdateByMovieIdException("Movie id is not found");
                    }
                }
        }catch (MovieProducerNotUpdateByMovieIdException e){
            e.printStackTrace();
        }
        return producerNameUpdate;
        }

@Override
        public String getMovieNameByHeroine(String heroine){
        String movieName = null;
        try {
            if (heroine != null)
                for (Movie movie : this.movies) {
                    if (movie.getHeroine().equals(heroine)) {
                        return movie.getMovieName();
                    } else {
                        throw new MovieHeroineNotGetByMovieNameException("Movie name is not found with heroine");
                    }
                }
        }catch (MovieHeroineNotGetByMovieNameException e){
            e.printStackTrace();
        }
        return movieName;
    }
@Override
        public String getMovieNameByDirector(String director){
        String movieName3 = null;
        try {
            if (director != null)
                for (Movie movie : this.movies) {
                    if (movie.getDirector().equals(director)) {
                        return movie.getMovieName();
                    } else {
                        throw new MovieNameNotGetByDirectorException("Movie name is not found with director");
                    }
                }
        }catch (MovieNameNotGetByDirectorException e){
            e.printStackTrace();
        }
        return movieName3;
        }
@Override
        public String getMovieNameByProducer(String producer){
        String movieName5 = null;
        try {
            if (producer != null)
                for (Movie movie : this.movies) {
                    if (movie.getProducer().equals(producer)) {
                        return movie.getMovieName();
                    } else {
                        throw new MovieNameNotGetByProducerException("Movie name is not found with producer");
                    }
                }
        }catch (MovieNameNotGetByProducerException e){
            e.printStackTrace();
        }
        return movieName5;
        }
@Override
        public String getProducerByMovieName(String movieName){
        String producer = null;
        try {
            if (movieName != null)
                for (Movie movie : this.movies) {
                    if (movie.getMovieName().equals(movieName)) {
                        return movie.getProducer();
                    } else {
                        throw new MovieProducerNotGetByMovieNameException("Producer name is not found with movieName");
                    }
                }
        }catch (MovieProducerNotGetByMovieNameException e){
            e.printStackTrace();
        }
        return producer;
        }


@Override
    public void getMovie(){
        System.out.println("List of movie: "+movies.length);
        for (Movie movie:movies){
            System.out.println("Movie id: " + movie.getMovieId());
            System.out.println("Movie name: " + movie.getMovieName());
            System.out.println("Director: " + movie.getDirector());
            System.out.println("Producer: " + movie.getProducer());
            System.out.println("Hero: " + movie.getHero());
            System.out.println("Heroine: " + movie.getHeroine());
            System.out.println("Release Date: " + movie.getReleaseDate());
            System.out.println("");
        }
    }


    /*Movie movie;

    public boolean addMovieDetails(Movie movie) {
        boolean isMovieAdded = false;
        boolean isMovieInfoValid = false;

        MovieValidator movieValidator = new MovieValidator();
        isMovieInfoValid = movieValidator.validateMovieInfo(movie);

        if (isMovieInfoValid) {
            this.movie = movie;
            isMovieAdded = true;
        }
        return isMovieAdded;
    }

    public void getMovieInfo() {
        System.out.println("Movie id: " + movie.getMovieId());
        System.out.println("Movie name: " + movie.getMovieName());
        System.out.println("Director: " + movie.getDirector());
        System.out.println("Producer: " + movie.getProducer());
        System.out.println("Hero: " + movie.getHero());
        System.out.println("Heroine: " + movie.getHeroine());
        System.out.println("Release Date: " + movie.getReleaseDate());
    }*/
}

