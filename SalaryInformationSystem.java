import java.util.Scanner;
class Billprints6 {
	public static void main (String args[]) {
		Scanner input = new Scanner (System.in);
		System.out.println("-------------------------------------------------------------------------");
		System.out.println("|                        SALARY INFORMATION SYSTEM                      |");
		System.out.println("-------------------------------------------------------------------------");
		System.out.println();
		System.out.println();
		System.out.println();
		
		System.out.println("        [1] Calculate Income Tax \n\t[2] Calculate Annual Bonus \n\t[3] Calculate Loan Amount");
		System.out.println();
		System.out.println();
		
		System.out.print("Enter an option to continue > ");
		int option1 = input.nextInt();
		input.nextLine();
		System.out.println();
		System.out.println();
		System.out.println();
		
		if (option1 == 1) {
			System.out.println("-------------------------------------------------------------------------");
			System.out.println("|                          Calculate Income Tax                         |");
			System.out.println("-------------------------------------------------------------------------");
			System.out.println();
			System.out.println();
			System.out.print("Input Employee Name\t- ");
			String empname = input.nextLine();
			System.out.print("Input Employee Salary\t- Rs.");
			double empsalary = input.nextDouble();
			System.out.println();
			System.out.println();
			
			double intax = 0.00;
			if (empsalary <= 100000) {
				intax = 0.0;
				System.out.println("You are not required to pay Income Tax");
				
			} else if (empsalary > 100000 && empsalary <= 141667) {
				intax = (empsalary - 100000) * 0.06;
				
			} else if (empsalary > 141667 && empsalary <= 183333) {
				intax = ((141667 - 100000) * 0.06) + ((empsalary - 141667) * 0.12);
				
			} else if (empsalary > 183333 && empsalary <= 225000) {
				intax = ((141667 - 100000) * 0.06) + ((183333 - 141667) * 0.12) + ((empsalary -183333)*0.18);
				
			} else if (empsalary > 225000 && empsalary <= 266667) {
				intax = ((141667-100000)*0.06)+((183333-141667)*0.12)+((225000-183333)*0.18)+((empsalary-225000)*0.24);
				
			} else if (empsalary > 266667 && empsalary <= 308333) {
				intax = ((141667-100000)*0.06)+((183333-141667)*0.12)+((225000-183333)*0.18)+((266667-225000)*0.24)+((empsalary-266667)*0.30);
			
			} else {
				intax = 41667*0.06 + 41667*0.12 + 41667*0.18 + 41667*0.24 + 41667*0.30 + ((empsalary-308333)*0.36);
			
			}
			if (intax > 0) {
				System.out.println("You have to pay Income Tax per month : Rs."+Math.round(intax));
			}
		}
		
		if (option1 == 2) {
			System.out.println("-------------------------------------------------------------------------");
			System.out.println("|                         Calculate Annual Bonus                        |");
			System.out.println("-------------------------------------------------------------------------");
			System.out.println();
			System.out.println();
			System.out.print("Input Employee Name\t- ");
			String empname = input.nextLine();
			System.out.print("Input Employee Salary\t- ");
			double empsalary = input.nextDouble();
			System.out.println();
			System.out.println();
			
			double annualbonus = 0.00;
			if (empsalary < 100000) {
				annualbonus = 5000;
			} else if (empsalary >= 100000 && empsalary <= 199999) {
				annualbonus = empsalary * 0.10;
			} else if (empsalary >= 200000 && empsalary <= 299999) {
				annualbonus = empsalary * 0.15;
			} else if (empsalary >= 300000 && empsalary <= 399999) {
				annualbonus = empsalary * 0.20;
			} else {
				annualbonus = empsalary * 0.35;
			}
			System.out.println("Annual Bonus\t- Rs."+annualbonus);
		}
		
		if (option1 == 3) {
			System.out.println("-------------------------------------------------------------------------");
			System.out.println("|                         Calculate Loan Amount                         |");
			System.out.println("-------------------------------------------------------------------------");
			System.out.println();
			System.out.println();
			System.out.print("Input Employee Name\t- ");
			String empname = input.nextLine();
			System.out.print("Input Employee Salary\t- Rs.");
			double empsalary = input.nextDouble();
			
			if (empsalary > 50000) {
				System.out.print("Enter Number of Years : ");
				int years = input.nextInt();
				if (years <= 5) {
					double r = 0.15 / 12; // Monthly interest rate
					int n = years * 12; // Number of months

                
					double maxMonthlyInstallment = empsalary * 0.60; // Maximum monthly installment (60% of salary)
					double loanAmount = maxMonthlyInstallment * (1 - Math.pow(1 / (1 + r), n)) / r; //The leasing formula
					loanAmount = Math.round(loanAmount / 1000) * 1000; // Round off the loan amount to the nearest 1000
					
					System.out.println();
					System.out.println();
					System.out.println("You can get Loan Amount : Rs." + loanAmount);
					} else {
						System.out.println("\tThe maximum number of years to pay back the loan is 5.");
					}
				} else {
					System.out.println("\tYou can not get a loan because your salary less than Rs.50 000...");
				}
		}
	}
}

