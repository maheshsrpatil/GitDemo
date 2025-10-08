package gettingstartted;

public class loopclass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String[] str= {"appium","automation","class"};
		for(int i=0;i<str.length;i++) {
			System.out.println(str[i]);
		}
		String[] str1= {"Selenium","automation","class"};
		for(String str2:str1) {
			if(str2=="class")
				break;
			System.out.println(str2);
			
		}
		int[] arr= {1,2,3,4,5,6};
		for(int i=0;i<arr.length;i++) {
			if(arr[i]%2==0) {
			System.out.println(arr[i]);
			}
			
		}

	}

}
