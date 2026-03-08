package Homework4_M_P;

public class M_P_Class1 {

	public static void main(String[] args) {
		// Method with Parameter String class
		
		M_P_Class1 reza = new M_P_Class1();
		reza.dallas("reza", "islam");

	}
	
    public void dallas(String fname, String lname) {
		
		
		String Fullname = fname + lname;
		
		System.out.println(Fullname);
		
	}

}
