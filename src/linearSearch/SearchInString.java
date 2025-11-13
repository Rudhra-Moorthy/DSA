package linearSearch;

public class SearchInString {

	public static void main(String[] args) {
		String str = "Rudhra";
		char target = 'u';
		
		System.out.println(search(str, target));
	}

	 static boolean search(String str, char target) {
		 
		 if(str.length() == 0) {
			 return false;
		 }
		 
		 for(int i = 0; i< str.length(); i++) {
			 if(str.charAt(i) == target) {
				 return true;
			 }
		 }
		 
		 /* Enhanced for loop
		 for(char ch : str.toCharArray()) {
			 if(ch == target) {
				 return true;
			 }
		 }
		 */
		 
		return false;
	}
	
}
