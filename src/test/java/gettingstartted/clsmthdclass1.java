package gettingstartted;

public class clsmthdclass1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		clsmthdclass1 cl=new clsmthdclass1();
		cl.getData();
		getData1();
		String s=cl.getData2();
		System.out.println(s);
		cls2 cl1=new cls2();
		cl1.getData4();
	}
	
		public void getData() {
			System.out.println("Hello world");
		}

		public static void getData1() { // no need to create object if u use static keyword
			System.out.println("Hi world");
		}
		
		public String getData2() {
			return "Automation";
		}
	}

