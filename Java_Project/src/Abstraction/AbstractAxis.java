package Abstraction;

public class AbstractAxis extends abstractIOB{
	public void deposit() {
		System.out.println("deposite is 20%");
	}
	@Override
	public void savings() {
		System.out.println("savings is 10%");
	}
	public static void main(String[] args) {
		AbstractAxis a= new AbstractAxis();
		a.savings();
		a.current();
		a.deposit();
	}
	
	

}
