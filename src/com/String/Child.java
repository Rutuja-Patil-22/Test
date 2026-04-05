package com.String;

import java.util.Scanner;

public class Child extends Test {
	public static void main(String[] args) {
	    Scanner scan = new Scanner(System.in);
		String s = scan.nextLine();
		scan.close();
		Test t = new Test();
		t.numvowel(s);
		t.reverseword(s);
	    t.isPalindrome(s);
		t.numbers(s);
		t.specialchar(s);
		t.dup(s);
	}
}

