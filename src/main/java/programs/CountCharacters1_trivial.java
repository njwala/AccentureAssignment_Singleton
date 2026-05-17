package programs;

public class CountCharacters1_trivial {

	public static void main(String[] args) {
		String str="Hello World";
		char arr[]=str.toCharArray();
		int count=0;
		for(char ch: arr) {
			count++;
		}
		
		System.out.println("Length of characters:" +count);

	}

}
