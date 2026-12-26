package com.oops2;
class  Employee{
    private String name;
    private double salary;
    public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}

	public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
}
public class TestEncapsulationDemo1 {
    public static void main(String[] args) {
        Employee e = new Employee();
        e.setName("Hemalatha");
        e.setSalary(25000);
        System.out.println(e.getName());
        System.out.println(e.getSalary());
    }
}