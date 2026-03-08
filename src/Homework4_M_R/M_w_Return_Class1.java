package Homework4_M_R;

public class M_w_Return_Class1 {

	public static void main(String[] args) {
		// Method with Return String class
		
		M_w_Return_Class1 reza = new M_w_Return_Class1();
		
		//String result = reza.Dallas1();
		//System.out.println(result);
		 
		System.out.println(reza.Dallas1());
		System.out.println(reza.Dallas2());
		System.out.println(reza.Dallas3());
		System.out.println(reza.Dallas4());
		System.out.println(reza.Dallas5());

	}
	
	public String Dallas1() { 
		
		String fname = "Safwan ";
		String lname = "Reza";
		
		String fullname = fname + lname;
		
		return fullname;
	}
	
	public String Dallas2() {
		
		String a = "House 12,";
		String b = " Road 3/c,";
		String c = " Sector 09,";
		String d = " Uttara,";
		String e = " Dhaka, Bangladesh";
		
		String fulladdress = a+b+c+d+e;
		
		return fulladdress;
		
	}
	
	public String Dallas3() {
		
		String HS = "Wylie HS";
		String grade = " Ten grade";
		
		String Schoolgrade = HS+grade;
		
		return Schoolgrade;
	}
	
	public String Dallas4() {
		
		String x = "Bangladesh";
		String y = " Cricket Team";
		
		String Teamname = x+y;
		
		return Teamname;
	}
	
	public String Dallas5() {
		
		String m = "Notre Dame College";
		String n = " Group 5";
		
		String Oldcollege = m+n;
		
		return Oldcollege;
	}

}
