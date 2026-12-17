package Java_Pratics;

public class Overolad {
	public void empInfo(String name) {
		System.out.println("emp name is" +" "+ name);
	}
	public void empInfo(int age) {
		System.out.println("emp age is"+" "+ age);
	}
	public void empInfo(long num) {
		System.out.println("emp num is"+" "+ num);
	}
	public static void main(String[] args) {
		Overolad r=new Overolad();
		r.empInfo("bala");
		r.empInfo(344);
		r.empInfo(345);
			
	}

}
