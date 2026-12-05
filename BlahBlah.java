import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Locale;

public class BlahBlah {

	public static void main(String[] args) throws Exception {
		System.out.println("Blah Blah Blah, Ginger");

		String text = Files.readString(Path.of("sample.txt"));

		// Remove only the punctuation from the text
		text = text.replaceAll("[,.?!]", "");

		//Make capitalization and store the words in a list.
		text = text.toLowerCase(Locale.ROOT);

		System.out.println(text);


	}//End of main method

}//End of class
