package Homework4_M_P;

public class M_P_Class3 {

	public static void main(String[] args) {
		// Method with Parameter double class
		
		M_P_Class3 reza = new M_P_Class3();
		reza.Dallas1(100.50, 23.89);
		reza.Dallas2(100.50, 23.89);
		reza.Dallas3(100.50, 23.89);
		reza.Dallas4(100.50, 23.89);
		reza.Dallas5(100.50, 23.89, 10.50);
	
	}

	
	public void Dallas1(double x, double y) {
		
		double a = x+y;
		
		System.out.println(a);
	}
	
	public void Dallas2(double x, double y) {
		
		double b = x-y;
		
		System.out.println(b);
	}
	
	public void Dallas3(double x, double y) {
		
		double c = x*y;
		
		System.out.println(c);
	}
	
	public void Dallas4(double x, double y) {
		
		double d = x/y;
		
		System.out.println(d);
	}
	
	public void Dallas5(double x, double y, double z) {
		
		double e = x+y+z;
		
		System.out.println(e);
	}
	
}
