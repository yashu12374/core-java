package com.xworkz.watchapp.watch;

import com.xworkz.watchapp.shop.ShopDetails;

public class Watch {

    public Watch(int size){
        shopDetail = new ShopDetails[size];
    }
    public ShopDetails[] shopDetail;
    int index;

    public boolean addShopDetails(ShopDetails shopDetails){
        boolean isShopAdded = false;
        if (shopDetails != null){
            shopDetail[index++]=shopDetails;
            isShopAdded = true;
        }
        else {
            System.out.println("Invalid Shop details");
        }
        return isShopAdded;
    }

    public boolean updateShopNameByShopId(int shopId , String updateShopName){
        boolean shopNameUpdate = false;

        for (ShopDetails shopDetails : this.shopDetail){
            if (shopDetails.getShopId()==shopId){
                shopDetails.setShopName(updateShopName);
                System.out.println("Shop name is updated");
                shopNameUpdate = true;
            }
        }
        if (shopNameUpdate == false) System.out.println("Shop id" +shopId+ "does not exist");
        return shopNameUpdate;
    }
    public boolean updateLocationByShopName(String shopName, String updateLocation){
        boolean locationUpdate = false;

        for (ShopDetails shopDetails :this.shopDetail){
            if (shopDetails.getShopName().equals(shopName)){
                shopDetails.setLocation(updateLocation);
                System.out.println("Location updated");
                locationUpdate = true;
            }
        }
        if (locationUpdate == false) System.out.println("Shop name" +shopName+ "does not exist");
        return locationUpdate;
    }
    public boolean updateContactNoByShopId(String updateContactNumber,int shopId1){
        boolean contactNumberUpdate = false;

        for (ShopDetails shopDetails:this.shopDetail){
            if (shopDetails.getShopId()==shopId1){
                shopDetails.setContactNumber(updateContactNumber);
                System.out.println("Contact number update");
                contactNumberUpdate = true;
            }
        }
        if (contactNumberUpdate == false) System.out.println("Shop id" +shopId1+ "does not exist");
        return contactNumberUpdate;
    }

    public String getShopNameByShopId(int shopId2){
        String shopName = null;

        for (ShopDetails shopDetails:this.shopDetail){
            if (shopDetails.getShopId()==shopId2){
                return shopDetails.getShopName();
            }
        }
        if (shopName == null) System.out.println("Shop id is not found shopName"+shopId2);
        return shopName;
    }

    public int getShopIdByShopName(String shopName1){
        int shopId = 0;

        for (ShopDetails shopDetails:this.shopDetail){
            if (shopDetails.getShopName().equals(shopName1)){
                return shopDetails.getShopId();
            }
        }
        if (shopId == 0) System.out.println("Shop id is not found shopName"+shopName1);
        return shopId;
    }

    public String getClosingTimeByOpeningTime(String openingTime){
        String closingTime = null;

        for (ShopDetails shopDetails:this.shopDetail){
            if (shopDetails.getOpeningTime().equals(openingTime)){
                return shopDetails.getClosingTime();
            }
        }
        if (closingTime == null) System.out.println("Shop closing time is not found shop opening time:"+closingTime);
        return closingTime;
    }



    public void getShopDetails(){
        System.out.println("List of shops: "+shopDetail.length);
        for (ShopDetails shopDetails:shopDetail){
            System.out.println("Shop id: "+shopDetails.getShopId());
            System.out.println("Shop name: "+shopDetails.getShopName());
            System.out.println("Shop location: "+shopDetails.getLocation());
            System.out.println("Shop ower name: "+shopDetails.getOwerName());
            System.out.println("Shop number os brands: "+shopDetails.getNumberOfBrands());
            System.out.println("Shop contact number: "+shopDetails.getContactNumber());
            System.out.println("Shop opening time: "+shopDetails.getOpeningTime());
            System.out.println("Shop closing time: "+shopDetails.getClosingTime());
            System.out.println("");
        }
    }

    /*ShopDetails shopDetails;
    public boolean addShopDetails(ShopDetails shopDetails){
        boolean isShopAdded = false;
        boolean isShopInfoValid = false;

        ShopValidator shopValidator = new ShopValidator();
        isShopInfoValid = shopValidator.validateShopInfo(shopDetails);
        if (isShopInfoValid){
            this.shopDetails = shopDetails;
            isShopAdded = true;
        }
        return isShopAdded;
    }
    public void getShopInfo(){
        System.out.println("Shop id: "+shopDetails.getShopId());
        System.out.println("Shop name: "+shopDetails.getShopName());
        System.out.println("Shop location: "+shopDetails.getLocation());
        System.out.println("Shop ower name: "+shopDetails.getOwerName());
        System.out.println("Shop number os brands: "+shopDetails.getNumberOfBrands());
        System.out.println("Shop contact number: "+shopDetails.getContactNumber());
        System.out.println("Shop opening time: "+shopDetails.getOpeningTime());
        System.out.println("Shop closing time: "+shopDetails.getClosingTime());
    }*/
}
