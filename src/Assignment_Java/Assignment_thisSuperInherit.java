
package Assignment_Java;

class person
{
    String name;
    int age;
    
    person(String name , int age)
        {
    	//object variable = constructor variable
            this.name=name;
            this.age=age;
        }
    
    void displayPerson()
      {
          System.out.println("name : "+name);
          System.out.println("age : "+age);
      }
}

class Student extends person
{
    int marks;
    Student(String name, int age, int marks)
    {
    	//The name and age belong to the parent (person) class.
        super(name,age);
        this.marks=marks;
    }
    void displayStudent()
    {
         displayPerson();
        System.out.println("marks : "+marks);
    }
}

public class Assignment_thisSuperInherit {

	public static void main(String[] args) {
		
		Student s = new Student("Anjali", 27, 1129);
	        s.displayStudent();

	}

}



//******KEY POINTS TO KNOW ABT THIS PROGRAM******

//*Single Inheritance
//*Program =>This program demonstrates Single Inheritance in Java using the extends keyword, 
		//constructor chaining with super(), and instance variable initialization using this.
//*Constructor chaining is the process of calling one constructor from another constructor 
    //using this() or super() to initialize an object.
//*extends is java keyword to perform inheritance
//*Inheritance → Child class gets properties and methods from the parent class.



//************ KEY POINTS - INHERITANCE PROGRAM ************

//1. This program demonstrates Single Inheritance.

//2. Single Inheritance means one child class inherits from one parent class.

//3. 'extends' is the Java keyword used to perform inheritance.

//4. Inheritance means a child class gets the properties (variables)
// and methods of the parent class.

//5. Person is the Parent (Superclass).
// Student is the Child (Subclass).

//6. 'super()' is used to call the parent class constructor.
// It must always be the first statement in the child constructor.

//7. Constructor Chaining means one constructor calls another
// constructor using this() or super().

//8. 'this' refers to the current object.
// It is used when the instance variable and parameter have the same name.

//9. Instance Variables are variables declared inside the class
// but outside methods and constructors.
// Example: name, age, marks.

//10. Constructor is a special method used to initialize an object.
//  Constructor name must be the same as the class name.
//  It has no return type.
