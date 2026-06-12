package Encapsulation;

public class Bag {
	private String brand;
	private String color;
	private double price;
    Book b1, b2, b3;
    Pen p1, p2, p3;
    LapBag lb1, lb2, lb3;
	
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
	
	public Bag(String brand, String color, double price) {
		this.brand = brand;
		this.color = color;
		this.price = price;
	}
	public Bag() {
	}
}
	
	