package Encapsulation;

public class Charger {
	String brand;
	double watt;
	public String getBrand() {
		return brand;
	}
	public void setBrand(String brand) {
		this.brand = brand;
	}
	public double getWatt() {
		return watt;
	}
	public void setWatt(double watt) {
		this.watt = watt;
	}
	
	public Charger(String brand, double watt) {
		this.brand=brand;
		this.watt = watt;
	}
	
	public Charger() {
	}
	}
	