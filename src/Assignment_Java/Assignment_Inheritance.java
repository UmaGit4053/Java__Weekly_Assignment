package Assignment_Java;

class Vehicle
{
	String brand;
	int year;
	
	Vehicle(String brand , int year)
	{
		this.brand=brand;
		this.year=year;
	}
	void displayVehicleInfo()
	{
		System.out.println("Vehicle Information");
		System.out.println("-----------------");
		System.out.println("Brand : "+brand);
		System.out.println("Year : "+year);
	}
}

class Car extends Vehicle 
{
	String model;
	
	Car(String brand, int year,String model) 
	{
		super(brand, year);
		this.model=model;
	}
	
	void displayVehicleInfo()
	{
		super.displayVehicleInfo();
		System.out.println();
		
		System.out.println("Car Information");
		System.out.println("-----------------");
		System.out.println("Model : "+model);
	}
	
		
}

public class Assignment_Inheritance {

	public static void main(String[] args) {
		
		Car car = new Car("Toyota", 2024, "Fortuner");
		car.displayVehicleInfo();
		

	}

}
