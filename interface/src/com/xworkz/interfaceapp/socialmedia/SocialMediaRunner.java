package com.xworkz.interfaceapp.socialmedia;

import com.xworkz.interfaceapp.socialmedia.impl.WhatsAppImpl;

public class SocialMediaRunner {

    public static void main(String[] args) {

        SocialMedia socialMedia = new WhatsAppImpl();
        socialMedia.chat();
        socialMedia.voiceCall();
        socialMedia.videoCall();
    }
}
