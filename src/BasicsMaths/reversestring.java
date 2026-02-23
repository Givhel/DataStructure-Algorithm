package BasicsMaths;

public class reversestring {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    String str= "abbabb";
    String revString="";
    char ch;
    
    for(int i=0;i<str.length();i++){
    	ch=str.charAt(i);
    	revString= ch+revString;
    	
    	
    }
    System.out.println(revString);
    
    if(str.equals(revString)) {
    	System.out.println("It's palindrome");
    	
    }
    else {
    	System.out.println("It's not palindrome");
    }
	}
	

}
