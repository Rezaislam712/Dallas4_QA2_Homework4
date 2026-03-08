package Homework4_M_R;

public class M_w_Return_Class2 {

	public static void main(String[] args) {
		// Method with Return int class
		
		M_w_Return_Class2 reza = new M_w_Return_Class2();
		
		System.out.println(reza.Dallas1());
		System.out.println(reza.Dallas2());
		System.out.println(reza.Dallas3());
		System.out.println(reza.Dallas4());
		System.out.println(reza.Dallas5());
		System.out.println(reza.Dallas6());

	}
	
	public int Dallas1() {
		
		int x = 200;
		int y = 200;
		
		int a = x+y;
		
		return a;
	}
	
	public int Dallas2 () {
		
		int x = 200;
		int y = 200;
		
		int a = x-y;
		
		return a;
	}
	
	public int Dallas3() {
		
		int x = 200;
		int y = 200;
		
		int a = x*y;
		
		return a;
	}
	
	public int Dallas4() {
		
		int x = 200;
		int y = 200;
		
		int a = x/y;
		
		return a;
	}
	
	public int Dallas5() {
		
		int a = 50;
		int b = 75;
		int c = 25;
		int d = 15;
		int e = 10;
		
		int n = (a+b)*e-(c+d)*e;
		
		return n;
	}
	
	public int Dallas6() {
		
		int p = 100;
		int m = 200;
		
		int q = p+m;
		
		return q;
	}

}
