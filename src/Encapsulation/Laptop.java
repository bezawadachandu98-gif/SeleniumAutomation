package Encapsulation;

public class Laptop {
	private String brand;
	private String color;
	private double price;
	
	public String getBrand() {
		return brand;
	}
	public void setBrand(String brand) {
		this.brand = brand;
	}
	public String getColor() {
		return color;
	}
	public void setColor(String color) {
		this.color = color;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	
	public Laptop(String brand, String color, double price) {
		this.brand = brand;
		this.color = color;
		this.price = price;
	}
	public Laptop() {
	}
}
