package com.xworkz.interfaceapp.project.impl;

import com.xworkz.interfaceapp.project.Project;

public class SoftwareProjectImpl implements Project {
    @Override
    public void startProject() {
        System.out.println("SoftwareProject has started");
    }

    @Override
    public void workProject() {
        System.out.println("Working on the SoftwareProject");
    }

    @Override
    public void completeProject() {
        System.out.println("SoftwareProject is completed");
    }
}
