package com.itp.model;

public class Gear{
    private String gearType;
    private String gearMfgName;
    private int gearLever;

    public Gear() {
    }

    public Gear(String gearType, String gearMfgName, int gearLever) {
        this.gearType = gearType;
        this.gearMfgName = gearMfgName;
        this.gearLever = gearLever;
    }

    public String getGearType() {
        return gearType;
    }

    public void setGearType(String gearType) {
        this.gearType = gearType;
    }

    public String getGearMfgName() {
        return gearMfgName;
    }

    public void setGearMfgName(String gearMfgName) {
        this.gearMfgName = gearMfgName;
    }

    public int getGearLever() {
        return gearLever;
    }

    public void  setGearLever(int gearLever) {
        this.gearLever = gearLever;
    }

	@Override
	public String toString() {
		return "Gear [gearType=" + gearType + ", gearMfgName=" + gearMfgName + ", gearLever=" + gearLever + "]";
	}
	
	public void abc() {
		System.out.println("Good morning");
	}
}
