package com.xworkz.instituteapp.institute;

import com.xworkz.instituteapp.trainee.TraineeDetails;
import com.xworkz.instituteapp.validator.TraineeValidator;

public class Institute {

    public Institute(int size){
        traineeDetail = new TraineeDetails[size];
    }

    public TraineeDetails[] traineeDetail;
    int index;

    public boolean addTrainee(TraineeDetails traineeDetails){
        boolean isTraineeAdded = false;
        if (traineeDetails != null){
            traineeDetail[index++]=traineeDetails;
            isTraineeAdded = true;
        }
        else {
            System.out.println("Invalid trainee details");
        }
        return isTraineeAdded;
    }

    public boolean updateTraineeIdByInstituteName(String instituteName, int updateTraineeId) {
        boolean traineeIdUpdate = false;

        for (TraineeDetails traineeDetails:this.traineeDetail){
            if (traineeDetails.getInstituteName().equals(instituteName)){
                traineeDetails.setTraineeId(updateTraineeId);
                System.out.println("Trainee id update");
                traineeIdUpdate = true;
            }
        }
        if (traineeIdUpdate == false) System.out.println("Institute name"+instituteName+"does not exist");
        return traineeIdUpdate;
    }

    public boolean updateTraineeNameByTraineeId(int traineeId, String updateTraineeName) {
        boolean traineeNameUpdate = false;

        for (TraineeDetails traineeDetails:this.traineeDetail){
            if (traineeDetails.getTraineeId()==traineeId){
                traineeDetails.setTraineeName(updateTraineeName);
                System.out.println("Trainee id update");
                traineeNameUpdate = true;
            }
        }
        if (traineeNameUpdate == false) System.out.println("trainee id"+traineeId+"does not exist");
        return traineeNameUpdate;
    }

    public boolean updateTraineeAgeByTraineeName(String traineeName, int updateAge) {
        boolean ageUpdate = false;

        for (TraineeDetails traineeDetails:this.traineeDetail){
            if (traineeDetails.getTraineeName().equals(traineeName)){
                traineeDetails.setAge(updateAge);
                System.out.println("Trainee id update");
                ageUpdate = true;
            }
        }
        if (ageUpdate == false) System.out.println("trainee name"+traineeName+"does not exist");
        return ageUpdate;
    }

    public boolean updateBatchTimeByInstituteName(String instituteName1, String updateBatchTiming) {
        boolean batchTimeUpdate = false;

        for (TraineeDetails traineeDetails:this.traineeDetail){
            if (traineeDetails.getInstituteName().equals(instituteName1)){
                traineeDetails.setBatchTiming(updateBatchTiming);
                System.out.println("Trainee id update");
                batchTimeUpdate = true;
            }
        }
        if (batchTimeUpdate == false) System.out.println("institute name"+instituteName1+"does not exist");
        return batchTimeUpdate;
    }

    public boolean updateTrainerByInstituteName(String instituteName2, String updateTrainer) {
        boolean trainerUpdate = false;

        for (TraineeDetails traineeDetails:this.traineeDetail){
            if (traineeDetails.getInstituteName().equals(instituteName2)){
                traineeDetails.setTrainerName(updateTrainer);
                System.out.println("Trainee id update");
                trainerUpdate = true;
            }
        }
        if (trainerUpdate == false) System.out.println("institute name"+instituteName2+"does not exist");
        return trainerUpdate;
    }

    public String getTraineeNameByTraineeID(int traineeId1){
        String traineeName = null;

        for (TraineeDetails traineeDetails: this.traineeDetail){
            if (traineeDetails.getTraineeId()==traineeId1){
                return traineeDetails.getTraineeName();
            }
        }
        if (traineeName != null) System.out.println("Trainee name not found to trainee id"+traineeId1);
        return traineeName;
    }

    public int getTraineeAgeByTraineeName(String traineeName1){
        int age = 0;

        for (TraineeDetails traineeDetails: this.traineeDetail){
            if (traineeDetails.getTraineeName().equals(traineeName1)){
                return traineeDetails.getAge();
            }
        }
        if (age != 0) System.out.println("Trainee age not found to trainee name"+traineeName1);
        return age;
    }

    public String getTraineeCourseNameByTraineeName(String traineeName2){
        String courseName = null;

        for (TraineeDetails traineeDetails: this.traineeDetail){
            if (traineeDetails.getTraineeName().equals(traineeName2)){
                return traineeDetails.getCourseName();
            }
        }
        if (courseName != null) System.out.println("Trainee course name not found to trainee name"+traineeName2);
        return courseName;
    }

    public String getTraineeContactNumberByTraineeId(int traineeId2){
        String contactNumber = null;

        for (TraineeDetails traineeDetails: this.traineeDetail){
            if (traineeDetails.getTraineeId()==traineeId2){
                return traineeDetails.getContactNumber();
            }
        }
        if (contactNumber != null) System.out.println("Trainee contact number not found to trainee id"+traineeId2);
        return contactNumber;
    }

    public String getTraineeEmailIdByTraineeName(String traineeName3){
        String emailId = null;

        for (TraineeDetails traineeDetails: this.traineeDetail){
            if (traineeDetails.getTraineeName().equals(traineeName3)){
                return traineeDetails.getEmailID();
            }
        }
        if (emailId != null) System.out.println("Trainee course name not found to trainee name"+traineeName3);
        return emailId;
    }



    public void getTraineeDetails(){
        System.out.println("List of trainee: "+traineeDetail.length);
        for (TraineeDetails traineeDetails : traineeDetail){
            System.out.println("Institute name: "+traineeDetails.getInstituteName());
            System.out.println("Trainee id: "+traineeDetails.getTraineeId());
            System.out.println("Trainee name: "+traineeDetails.getTraineeName());
            System.out.println("Trainee age: "+traineeDetails.getAge());
            System.out.println("Trainee gender: "+traineeDetails.getGender());
            System.out.println("Trainee course name: "+traineeDetails.getCourseName());
            System.out.println("Trainee batch timing: "+traineeDetails.getBatchTiming());
            System.out.println("Trainer name: "+traineeDetails.getTrainerName());
            System.out.println("Trainee contact number: "+traineeDetails.getContactNumber());
            System.out.println("Trainee emailID: "+traineeDetails.getEmailID());
            System.out.println("");
        }
    }


    /*TraineeDetails traineeDetails;
    public boolean addTraineeDetails(TraineeDetails traineeDetails){
        boolean isTraineeDetailsAdded = false;
        boolean isTraineeInfoValid = false;

        TraineeValidator traineeValidator = new TraineeValidator();
        isTraineeInfoValid = traineeValidator.validateTraineeInfo(traineeDetails);

        if (isTraineeInfoValid){
            this.traineeDetails = traineeDetails;
            isTraineeDetailsAdded = true;
        }
        return isTraineeDetailsAdded;
    }
    public void getTraineeInfo(){
        System.out.println("Institute name: "+traineeDetails.getInstituteName());
        System.out.println("Trainee id: "+traineeDetails.getTraineeId());
        System.out.println("Trainee name: "+traineeDetails.getTraineeName());
        System.out.println("Trainee age: "+traineeDetails.getAge());
        System.out.println("Trainee gender: "+traineeDetails.getGender());
        System.out.println("Trainee course name: "+traineeDetails.getCourseName());
        System.out.println("Trainee batch timing: "+traineeDetails.getBatchTiming());
        System.out.println("Trainer name: "+traineeDetails.getTrainerName());
        System.out.println("Trainee contact number: "+traineeDetails.getContactNumber());
        System.out.println("Trainee emailID: "+traineeDetails.getEmailID());
    }*/
}
