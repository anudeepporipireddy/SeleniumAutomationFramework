package practice;

public class Palindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		String Str = "madam";
//String str = "nurses run";
		String str = "A man, a plan, a canal: Panama";
		str = str.toLowerCase();
boolean isPalindrome = true;
//String rev = "";
//for(int i=str.length()-1; i>=0; i--) {
//    rev = rev + str.charAt(i);
//   }
//   if(str.equals(rev)) {
//   	System.out.println("It is Palindrome");
//   }
//   else {
//   	System.out.println("It is not a Palindrome");
//   }
//for(int i=0; i<str.length()/2;i++) {
//	if(str.charAt(i)!= str.charAt(str.length()-1-i)) {
//		isPalindrome = false;
//		break;
//	}
//}
//if(isPalindrome) {
//	System.out.println("it is a Palindrome");
//
//}
//else {
//	System.out.println("It is not a Palindrome");
//}
str = str.replaceAll("[^a-zA-Z]", "");
for(int i =0; i<str.length()/2;i++) {
	if(str.charAt(i)!= str.charAt(str.length()-1-i)) {
	 isPalindrome = false;
	 break;
	}
}
if(isPalindrome) {
	System.out.println("It is Palindrome");
}
else {
	System.out.println("It is not a Palindrome");
}
	}

}
