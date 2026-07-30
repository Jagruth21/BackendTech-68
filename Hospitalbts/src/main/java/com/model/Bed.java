package com.model;

public class Bed {

    private int bedId;

    private String smartBedId;

    private String wardType;

    private int floorNo;

    private String blockName;

    private String status;

    public int getBedId() {
        return bedId;
    }

    public void setBedId(int bedId) {
        this.bedId = bedId;
    }

    public String getSmartBedId() {
        return smartBedId;
    }

    public void setSmartBedId(String smartBedId) {
        this.smartBedId = smartBedId;
    }

    public String getWardType() {
        return wardType;
    }

    public void setWardType(String wardType) {
        this.wardType = wardType;
    }

    public int getFloorNo() {
        return floorNo;
    }

    public void setFloorNo(int floorNo) {
        this.floorNo = floorNo;
    }

    public String getBlockName() {
        return blockName;
    }

    public void setBlockName(String blockName) {
        this.blockName = blockName;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
