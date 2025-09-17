package com.xworkz.interfaceapp.youTube.impl;

import com.xworkz.interfaceapp.youTube.YoyTube;

public class YouTubeAppImpl implements YoyTube {
    @Override
    public void playVideo() {
        System.out.println("Playing a video on YouTube");
    }

    @Override
    public void uploadVideo() {
        System.out.println("Uploading a video to YouTube");
    }

    @Override
    public void subscribeChannel() {
        System.out.println("Subscribed to a YouTube channel");
    }
}
