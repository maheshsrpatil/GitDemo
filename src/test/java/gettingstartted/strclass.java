package gettingstartted;

public class strclass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s= "Rest API Testing";
		String[] s1=s.split("API");
		System.out.println(s1[0]);
		System.out.println(s1[1].trim());
		String s2=s1[1].trim();
		for(int i=s2.length();i>0;i--) {
			System.out.println(s1[1].charAt(i));
		}
		
	}

}
