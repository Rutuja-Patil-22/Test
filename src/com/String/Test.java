package com.String;

public class Test {
	//reverse the string
	
	public String reverse(String s) {
		StringBuilder sb =new StringBuilder(s);
		int l=0;
		int r=s.length()-1;
		while(l<r) {
			char temp=s.charAt(l);
			sb.setCharAt(l, s.charAt(r));
			s = sb.toString();
			sb.setCharAt(r, temp);
			l++;
			r--;
		}
		return sb.toString();
	}
	
	//vowels in each words
	
	public void numvowel(String s) {
		String[] words;
		words = s.split(" ");
		
		for(int i=0;i<words.length;i++) {
			int count = 0;
			String str = words[i];
			for(int j=0;j<str.length();j++) {
				switch (str.charAt(j)) {
				case 'a': {
					count++;
		 			break;
				}
				case 'e': {
					count++;
					break;
				}
				case 'i': {
					count++;
					break;
				}
				case 'o': {
					count++;
					break;
				}
				case 'u': {
					count++;
					break;
				}
				case 'A': {
					count++;
					break;
				}
				case 'E': {
					count++;
					break;
				}
				case 'I': {
					count++;
					break;
				}
				case 'O': {
					count++;
					break;
				}
				case 'U': {
					count++;
					break;
				}
				default:
					break;
				}
			}
			System.out.println("There are "+count+" vowels in "+str);
		}
		
	}
	
	//reverse each word of a string without changing the position

	public void reverseword(String s) {
		String[] words = s.split(" ");
		for(int i=0;i<words.length;i++) {
			String str = words[i];
			words[i] = reverse(str);
		}
		String result = String.join(" ", words);
		System.out.println(result);
	}
	
	//check palindrome
	
	public void isPalindrome(String s) {
		if(s.equals(reverse(s))) {
			System.out.println("String is a Palindrome");
		}
		else {
			System.out.println("String is not a Palindrome");
		}
	}
	
	//find and print the digits in the string
	
	public void numbers(String s) {
		for(int i=0;i<s.length();i++) {
				switch (s.charAt(i)) {
				case '1': {
					System.out.println("1");
		 			break;
				}
				case '2': {
					System.out.println("2");
					break;
				}
				case '3': {
					System.out.println("3");
					break;
				}
				case '4': {
					System.out.println("4");
					break;
				}
				case '5': {
					System.out.println("5");
					break;
				}
				case '6': {
					System.out.println("6");
					break;
				}
				case '7': {
					System.out.println("7");
					break;
				}
				case '8': {
					System.out.println("8");
					break;
				}
				case '9': {
					System.out.println("9");
					break;
				}
				case '0': {
					System.out.println("0");
					break;
				}
				default:
					break;
				}
				
				
			}
			
		}
	
		//find and print special character from given string
	
		public void specialchar(String s) {
			for(char c : s.toCharArray()) {
				if(!Character.isLetterOrDigit(c) && !Character.isWhitespace(c)) {
					System.out.println(c);
				}
			}
		}
		
		//Find and print duplicate character
		public void dup(String s) {
			for(int i =0;i<s.length();i++) {
				int count = 1;
				int j = i+1;
				while(count < 2 && j<s.length()) {
					if(s.charAt(i)==s.charAt(j)) {
						count++;
					}
					j++;
				}
				if(count >= 2) {
					System.out.println(s.charAt(i));
				}
				
			}
		}
		
		//Print the occurence of each character 
		//hello skillio => h1 e1 l4 02 s1 k1 i2 
		//IIIINNNNNDDDDIIIAAAAA => I4 N5 D4 I3 A5
		public void occurence1(String s) {
			
		}
	}

	
