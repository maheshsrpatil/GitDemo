package gettingstartted;

public class chdcls extends parentcls{
		
	public void eng() {
		System.out.println("parent engine");
	}
	public void clr1() {
		System.out.println(clr);
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		chdcls ob=new chdcls();
		ob.clr1();
		ob.clr();
		ob.brk();
		ob.eng();
	}
}