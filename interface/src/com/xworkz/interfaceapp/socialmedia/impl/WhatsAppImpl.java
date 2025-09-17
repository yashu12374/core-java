package com.xworkz.interfaceapp.socialmedia.impl;

import com.xworkz.interfaceapp.socialmedia.SocialMedia;

public class WhatsAppImpl implements SocialMedia {
    @Override
    public void chat() {
        System.out.println("Whats app use to Chat");
    }

    @Override
    public void voiceCall() {
        System.out.println("Whats app use Voice call");
    }

    @Override
    public void videoCall() {
        System.out.println("Whats app use to Video call");
    }
}
