package Encapsulation;
smm mm
import java.util.Scanner;

public class BagController {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Bag Brand : ");
		String brand = sc.next();
		System.out.println("Bag Color : ");
		String color = sc.next();
		System.out.println("Bag Price :");
		double price = sc.nextDouble();
		System.out.println("Book Title ");
		String title = sc.next();
		System.out.println("Book Author ");
		String author = sc.next();
		System.out.println("Book Price ");
		double price1 = sc.nextDouble();
		Bag b = new Bag(brand, color, price, new book(title, author, price));
		System.out.println("******* Bag Details ********");
		System.out.println("Brand :"+b.getBrand());
		System.out.println("Color :"+b.getColor());
		System.out.println("Price :"+b.getPrice());
		System.out.println("******* Book Details *******");
		
			
		}
	}
