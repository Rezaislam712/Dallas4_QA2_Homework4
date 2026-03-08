package Homework4_M_P;

public class M_P_Class2 {

	public static void main(String[] args) {
		// Method with Parameter int class
  
		M_P_Class2 saki = new M_P_Class2();
		saki.reza(200, 200);
		saki.reza1(200, 200);
		saki.reza2(200, 200);
		saki.reza3(200, 200);
		saki.reza4(200, 100, 50);
		saki.reza5(10, 20, 2);
		
	}
	
	public void reza(int x, int y) {
		
		int a = x+y;
		
		System.out.println(a);
	}
	
	public void reza1(int x, int y) {
		
		int b = x-y;
		System.out.println(b);
	}
	
	public void reza2(int x, int y) {
		
		int c = x*y;
		
		System.out.println(c);
	}
	
	public void reza3(int x, int y) {
		
		int d = x/y;
		
		System.out.println(d);
	}
	
	public void reza4(int x, int y, int z) {
		
		int e = x+y+z;
		
		System.out.println(e);
		
		
	}
	
	public void reza5(int x, int y, int z) {
		
		int f = (x+y)*z;
		
		System.out.println(f);
	}

}
