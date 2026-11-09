package com.collections;

import java.util.Stack;

public class TestStackDemo1 {

	public static void main(String[] args) {
		Stack<String> s = new Stack<>();
		//java.util.EmptyStackException
		if(!s.empty()) {
			s.push("J2SE");
			s.push("J2EE");
			s.push("J2ME");
			s.push("spring");
			s.push("spring boot");
			s.push("react");
			s.push("mysql");
			s.push("bs");
		}
//		s.push("J2SE");
//		s.push("J2EE");
//		s.push("J2ME");
//		s.push("spring");
//		s.push("spring boot");
//		s.push("react");
//		s.push("mysql");
//		s.push("bs");
		System.out.println(s);
		//Removes the object at the top of this stack and returns that object as the value of this function.

//Returns:
//The object at the top of this stack (the last item of the Vector object).
		System.out.println(s.pop());
//		System.out.println(s.pop());
		//Looks at the object at the top of this stack without removing it from the stack.
		System.out.println(s.peek());
		//System.out.println(s.empty());

	}

}
