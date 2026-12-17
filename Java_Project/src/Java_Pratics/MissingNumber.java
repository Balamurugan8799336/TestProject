package Java_Pratics;

public class MissingNumber {
	public static void main(String[] args) {
		int[] arr= {1,2,4,5,6};
		int sum1=0;
		int sum2=0;
		for(int i=0; i<=6; i++) {
			sum1=sum1+i;
		}
		System.out.println(sum1);
		for(int i=0; i<arr.length; i++) {
			sum2=sum2+arr[i];
			
		}
		System.out.println(sum2);
		int c=sum1-sum2;
		System.out.println(c);
		
		
	}
}
