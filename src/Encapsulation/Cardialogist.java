package Encapsulation;

public class Cardialogist extends Doctor {
	String type;
	Cardialogist(String Name,String type){
		super(Name, type);
		this.type = type;
		
	}
	public void canAccess() {
		System.out.println("can access check pulse, check Bp");
	}
}

