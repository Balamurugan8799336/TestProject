package Java_Pratics;

public class override2 extends Override {
	public void fixed() {
		System.out.println("current 10%");
	}
	public void savings() {
		System.out.println("savings 30%");
		super.savings();
	}
	public static void main(String[] args) {
		override2 o=new override2();
		o.current();
		o.savings();
		o.fixed();
	}


}
