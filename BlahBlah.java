import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class BlahBlah {

	public static void main(String[] args) throws Exception {
		System.out.println("Blah Blah Blah, Ginger");

		String text = Files.readString(Path.of("sample.txt"));

		// Remove only the punctuation from the text
		text = text.replaceAll("[,.?!]", "");

		//Make capitalization and store the words in a list.
		text = text.toLowerCase(Locale.ROOT);

		//Split on whitespace and store the words in a list.
		List<String> words = new ArrayList<>();
        for (String word : text.split("\\s+")) {
			if (!word.isEmpty()) {
				words.add(word);
			}
		}

		//Temporary output to check the file was read correctly and punctuation was removed.
		System.out.println("Words read: " + words.size());
		System.out.println(words);


	}//End of main method

}//End of class
