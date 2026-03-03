package Introductioncodestepbystep;

interface itServices{
	public void getitServiceDetails();
	
	
}
interface hardwareServices{
	public void getHardwareServiceDetails();
	
}

class CompanyType implements itServices, hardwareServices {
public void getitServiceDetails(){
	System.out.println("get it service details");
}
public void getHardwareServiceDetails() {
	System.out.println("get hardware service details");
}
}

public class multipleinheritenceexample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		CompanyType ct1= new CompanyType();
		ct1.getitServiceDetails();
		ct1.getHardwareServiceDetails();
		
		
	}

}
