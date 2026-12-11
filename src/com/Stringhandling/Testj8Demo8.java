package com.Stringhandling;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

class Student{
	String name;
	int marks;
	public Student(String name, int marks) {
		super();
		this.name = name;
		this.marks = marks;
	}
	
	
}
public class Testj8Demo8 {

	public static void main(String[] args) {
		
		Function<Student,String> f1 = (st) -> {
			String grade = "";
			if(st.marks>=90) {
				grade="A";
			}else if(st.marks>=80) {
				grade="B";
			}else if(st.marks>=70) {
				grade="C";
			}else if(st.marks>=60) {
				grade="D";
			}else if(st.marks>=35) {
				grade="just passes";
			} else {
				grade="F";
			}
			return grade;
		};
		
		Predicate<Student> p1 = (st) -> st.marks>75;
		
		Consumer<Student> c1 = (s) -> {
			System.out.println(s.name);
			System.out.println(s.marks);
			System.out.println(f1.apply(s));
			System.out.println("---------------------------");
			
		};
		
		Student s1 = new Student("Hema", 87);
		Student s2 = new Student("soumya", 80);
		
		Student s3 = new Student("kavya", 89);
		Student s4 = new Student("mani", 86);
		Student [] students = {s1,s2,s3,s4};
		
		for(Student s : students) {
			if(p1.test(s)) {
				c1.accept(s);
				
			}
			
		}
		
	}

}
