package com.xworkz.interfaceapp.camera.impl;

import com.xworkz.interfaceapp.camera.Camera;

public class MobileCameraImpl implements Camera {
    @Override
    public void clickPhoto() {
        System.out.println("Mobile camera clicks a selfie");
    }

    @Override
    public void recordVideo() {
        System.out.println("Mobile camera records a video");
    }

    @Override
    public void switchMode() {
        System.out.println("Switching mobile camera to night mode");
    }
}
