import java.nio.file.Files;
import java.nio.file.Path;

public class BlahBlah {

	public static void main(String[] args) throws Exception {
		System.out.println("Blah Blah Blah, Ginger");

		String text = Files.readString(Path.of("sample.txt"));

		// Remove only the punctuation from the text
		text = text.replaceAll("[,.?!]", "");
		System.out.println(text);


	}//End of main method

}//End of class
