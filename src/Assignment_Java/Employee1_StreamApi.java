package Assignment_Java;

import java.util.*;
import java.util.Comparator;
import java.util.List;

class Employee1 {

	private int id;
	private String name;
	private String department;
	private double salary;
	private int age;

	public Employee1(int id, String name, String department, double salary, int age) {

		this.id = id;
		this.name = name;
		this.department = department;
		this.salary = salary;
		this.age = age;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

}

public class Employee1_StreamApi {

	public static void main(String[] args) {

		Employee1 e1 = new Employee1(001,"Anjali","IT",35000.65,25);
		Employee1 e2 = new Employee1(001,"Zanath","IT",600000.00,36);
		Employee1 e3 = new Employee1(001,"Yathin","IT",23000.00,23);
		Employee1 e4 = new Employee1(001,"Surya","IT",30000.65,30);
		Employee1 e5 = new Employee1(001,"Tejas","IT",50000.65,27);
		Employee1 e6 = new Employee1(001,"Vekkye","IT",35000.65,50);
		Employee1 e7 = new Employee1(001,"Bhuvana","Developer",35000.65,60);
		
		List<Employee1> list = new ArrayList<>();
		
		list.add(e1);
		list.add(e2);
		list.add(e3);
		list.add(e4);
		list.add(e5);
		list.add(e6);
		list.add(e7);
		
		System.out.println("Employees Older Than 30");

		list.stream()
		    .filter(emp -> emp.getAge() >= 30)
		    .forEach(emp -> {
		        System.out.println(emp.getName() + " - " + emp.getAge());
		    });

		System.out.println("\nIT Employees Sorted by Name");

		list.stream()
		    .filter(emp -> emp.getDepartment().equals("IT"))
		    .sorted(Comparator.comparing(Employee1::getName))
		    .map(Employee1::getName)
		    .forEach(System.out::println);
		

		
		System.out.println("\nEmployees with 10% Salary Hike");

		// Create a NEW list using Stream API
		List<Employee1> hike = list.stream()

		    // map() creates a NEW Employee object for every employee
		    .map(emp -> new Employee1(

		            // Copy the existing ID
		            emp.getId(),

		            // Copy the existing Name
		            emp.getName(),

		            // Copy the existing Department
		            emp.getDepartment(),

		            // Increase salary by 10%
		          //  emp.getSalary() * 1.10,
		            Math.round(emp.getSalary() * 10 * 100.0) /100.0,

		            // Copy the existing Age
		            emp.getAge()
		    ))

		    // Store all new Employee objects into a new List
		    .toList();


		// Print the updated employee details
		hike.forEach(emp ->
		    System.out.println(emp.getName() + " - " + emp.getSalary()));
	
	
		
	}

}

