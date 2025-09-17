package com.xworkz.interfaceapp.youTube;

import com.xworkz.interfaceapp.youTube.impl.YouTubeAppImpl;

public class YouTubeRunner {
    public static void main(String[] args) {

        YoyTube yoyTube = new YouTubeAppImpl();
        yoyTube.playVideo();
        yoyTube.uploadVideo();
        yoyTube.subscribeChannel();
    }
}
