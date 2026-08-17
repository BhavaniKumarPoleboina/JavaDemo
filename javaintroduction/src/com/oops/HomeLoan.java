package com.oops;

public class HomeLoan extends Loan {
    
	public static void main(String[] args) {
		HomeLoan l = new HomeLoan();
		int cibil = l.cibilScore();
		double sal = l.getCustSalary();
		if (sal > 900000.0 && cibil > 750) {
			System.out.println("Congratulations! Your loan is approved");
			System.out.println("Rate of Interest is:" + l.getROI());
			System.out.println(" Can please  provide address details for Processing: ");
			l.getAddressDetails();
			l.getHomeLoanDocumentInfo();
		} else {
			System.out.println("Sorry,Better Luck next Time");
		}

	}

	private void getHomeLoanDocumentInfo() {
		System.out.println("Successfully Submitted a homeloan documents");
	}

}
