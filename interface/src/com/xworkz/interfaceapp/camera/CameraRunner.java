package com.xworkz.interfaceapp.camera;

import com.xworkz.interfaceapp.camera.impl.MobileCameraImpl;

public class CameraRunner {
    public static void main(String[] args) {

        Camera camera = new MobileCameraImpl();
        camera.clickPhoto();
        camera.recordVideo();
        camera.switchMode();
    }
}
