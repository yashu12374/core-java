package com.xworkz.interfaceapp.project;

import com.xworkz.interfaceapp.project.impl.SoftwareProjectImpl;

public class ProjectRunner {
    public static void main(String[] args) {

        Project project = new SoftwareProjectImpl();
        project.startProject();
        project.workProject();
        project.completeProject();
    }
}
