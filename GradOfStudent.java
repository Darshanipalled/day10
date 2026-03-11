import java.util.Scanner;

public class GradOfStudent {
	public static char getEmployeTax(double salary)
	{

		        if (salary>= 300000&&salary<= 700000) {
		            return 0;
		        }
		        else if (salary>= 700000&&salary<= 1000000) {
		        	 return 5;
		        }
		        else if (salary>= 1000000&&salary<= 1200000) {
		        	 return 10;
		        }
		        else if (salary>= 1200000&&salary<= 1500000) {
		        	 return 15;
		        }
		        else if (salary <= 1500000) {
		        	 return 20;
		        }
		        else {
		        	 return 30;
		        }
		    }

		    public static void main(String[] args) {

		        Scanner sc = new Scanner(System.in);

		        System.out.println("Enter your annual salary:");

		        double salary = sc.nextDouble();

		        // calling method
		        int res=getEmployeTax(salary);
		        System.out.println(res);


		    }
		
	}

