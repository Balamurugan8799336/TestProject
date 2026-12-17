package Java_Pratics;

public class CharDuplicate {
	public static void main(String[] args) {
		String s="Bala";
		String s1=s.toLowerCase();
		
		char[] arr=s1.toCharArray();
		for(int i=0; i<arr.length; i++) {
			for(int j=i+1; j<arr.length;j++) {
				if(arr[i]==arr[j]) {
					System.out.println(arr[i]);
					
				}
			}
		}
		
		
	}

}
