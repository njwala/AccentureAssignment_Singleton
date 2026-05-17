package programs;

public class CountCharacters2 {

	public static void main(String[] args) {
		String str= "Hello World";
		int count=0;
		
		while(true) {
			try {
				str.charAt(count);
				count++;
			}
			catch(StringIndexOutOfBoundsException se) {
				System.out.println(count);
				break;
			}
		}

	}

}
