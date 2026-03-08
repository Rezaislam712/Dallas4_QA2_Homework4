package Homework4_M_R;

public class M_w_Return_Class3 {

	public static void main(String[] args) {
		// Method with Return double class
		
		M_w_Return_Class3 reza = new M_w_Return_Class3();
		System.out.println(reza.Dallas1());
		System.out.println(reza.Dallas2());
		System.out.println(reza.Dallas3());
		System.out.println(reza.Dallas4());

	}
	
	public double Dallas1() {
		
		double x = 100.50;
		double y = 23.89;
		
		double a = x+y;
		
		return a;
	}
	
	public double Dallas2() {
		
		double x = 100.50;
		double y = 23.89;
		
		double a = x-y;
		
		return a;
	}
	
	public double Dallas3() { 
		
		double x = 100.50;
		double y = 23.89;
		
		double a = x*y;
		
		return a;
	}
	
	public double Dallas4() {
		
		double x = 100.50;
		double y = 23.89;
		
		double a = x/y;
		
		return a;
	}

}
