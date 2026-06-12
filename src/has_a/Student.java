package has_a;

public class Student {
	String name;
	int Sid;
	String Degree;
	Marks Marks;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getSid() {
		return Sid;
	}
	public void setSid(int sid) {
		Sid = sid;
	}
	public String getDegree() {
		return Degree;
	}
	public void setDegree(String degree) {
		Degree = degree;
	}
	public Marks getMarks() {
		return Marks;
	}
	public void setMarks(Marks marks) {
		Marks = marks;
	}
	public Student(String name, int sid, String degree) {
		super();
		this.name = name;
		this.Sid = sid;
		this.Degree = degree;
		this.Marks = new  Marks();
	}
}