package Assignment_Java;

public class EmployeeProgram 
{
	int empId;
	String name;
	double salary;
	static String companyName="ABC Technologies";
	
	EmployeeProgram(int empId, String name, double salary) 
	{
		this.empId = empId;
		this.name = name;
		this.salary = salary;
	}
	
	static void displayCompany() 
	{
		System.out.println("Company Name : "+companyName);
	}
	
	void displayEmployee() 
	{
		System.out.println("EmpId : "+empId);
		System.out.println("EmpName : "+name);
		System.out.println("EmpSalary : "+salary);
	}
	
	public static void main(String[] args) {
		
		
		//Static methods are called using ClassName.methodName()
		EmployeeProgram.displayCompany();
		System.out.println();
		
		EmployeeProgram e1 = new EmployeeProgram(101,"Priya",50000.00);
		EmployeeProgram e2 = new EmployeeProgram(102,"Rahul",62000.00);
		EmployeeProgram e3 = new EmployeeProgram(103,"Anjali",58000.00);
		
		e1.displayEmployee();
		System.out.println("-------------------");
		e2.displayEmployee();
		System.out.println("-------------------");
		e3.displayEmployee();
		
	}

}
