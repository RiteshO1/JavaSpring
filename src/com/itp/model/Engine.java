package com.itp.model;

public class Engine{
    private String engineType;
    private int engineCC;
    private double litre;

    public Engine() {
    }

    public Engine(String engineType, int engineCC, double litre) {
        this.engineType = engineType;
        this.engineCC = engineCC;
        this.litre = litre;
        System.out.println("Inside all Args Constructor of Engine Class");
    }

    @Override
	public String toString() {
		return "Engine [engineType=" + engineType + ", engineCC=" + engineCC + ", litre=" + litre + "]";
	}

	public String getEngineType() {
        return engineType;
    }

    public void setEngineType(String engineType) {
        this.engineType = engineType;
    }

    public int getEngineCC() {
        return engineCC;
    }

    public void setEngineCC(int engineCC) {
        this.engineCC = engineCC;
    }

    public double getLitre() {
        return litre;
    }

    public void setLitre(double litre) {
        this.litre = litre;
    }

	public void startEngine() {
		// TODO Auto-generated method stub
		System.out.println("Vroooommmm  Vroooommmm  !!!!");
		
	}
}