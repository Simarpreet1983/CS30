package CrestMart;

public abstract class Employee 
{
	private String firstName, lastName;



//constructor method
public Employee (String fn, String In)
{
	firstName = fn;
	lastName = In;
}

public String toString()
{
	return (firstName + " "+lastName);
}

abstract double pay(double period);

}