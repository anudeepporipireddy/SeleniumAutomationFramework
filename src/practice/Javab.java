package practice;

public class Javab {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    String str = "Selenium";
    String rev = "";
//    int Vowelcount = 0;
//    int COnsonentcount = 0;
//    String rev = "";
    for(int i =str.length()-1; i>=0; i--){
    rev = rev + str.charAt(i);
    }
    System.out.println(rev);
//    for(int i =0; i<str.length(); i++) {
//    	char ch = str.charAt(i);
//    	if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
//            Vowelcount++;
//            }
//    else {
//    		COnsonentcount++;
//    		
//    	}
//
//}
//    System.out.println("No of Vowels = " + Vowelcount);
//	System.out.println("No of Consonents = " + COnsonentcount);
    
    
}
}