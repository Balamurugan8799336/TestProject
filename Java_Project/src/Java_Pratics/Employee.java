package Java_Pratics;

public class Employee extends company{
	public void empName() {
		System.out.println("bala");
	}
	public void empId() {
		System.out.println("1234");
	}
	public static void main(String[] args) {
		Employee e=new Employee();
		e.empId();
		e.empName();
		e.compName();
		e.role();
		e.pricompname();
		
	}

}
