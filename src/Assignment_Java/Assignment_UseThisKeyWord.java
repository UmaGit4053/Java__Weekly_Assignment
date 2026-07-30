package Assignment_Java;

class employee
{
	int empId;
	String empName;
	double empBasicSalary;
	double hra;
    double bonus;
    double totalSalary;

	
	employee(int empId,String empName,double empBasicSalary)
	{
		this.empId=empId;
		this.empName=empName;
		this.empBasicSalary=empBasicSalary;
	}
	void CalculateSalary() 
	{
		hra = empBasicSalary*0.20;
		bonus = empBasicSalary*0.10;
		totalSalary =empBasicSalary+hra+bonus;
		
	}
	void display()
	{
		System.out.println("EmpId : "+empId);
		System.out.println("EmpName : "+empName);
		System.out.println("EmpBasicSalary : "+empBasicSalary);
		System.out.println("EmpTotalSalary : "+totalSalary);
	}
}

public class Assignment_UseThisKeyWord {

	public static void main(String[] args) {
		
		employee e1 = new employee(101, "Anjali", 50000.65);
		
		e1.CalculateSalary();
		e1.display();
	}

}
