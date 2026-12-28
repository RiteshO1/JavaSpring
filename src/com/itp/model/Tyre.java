package com.itp.model;


public class Tyre  {
    private String tyreBrand;
    private int sizeInch;

    @Override
	public String toString() {
		return "Tyre [tyreBrand=" + tyreBrand + ", sizeInch=" + sizeInch + "]";
	}

	public Tyre() {
    }

    public Tyre(String tyreBrand, int sizeInch) {
        this.tyreBrand = tyreBrand;
        this.sizeInch = sizeInch;
    }

    public String getTyreBrand() {
        return tyreBrand;
    }

    public void setTyreBrand(String tyreBrand) {
        this.tyreBrand = tyreBrand;
    }

    public int getSizeInch() {
        return sizeInch;
    }

    public void setSizeInch(int sizeInch) {
        this.sizeInch = sizeInch;
    }
}