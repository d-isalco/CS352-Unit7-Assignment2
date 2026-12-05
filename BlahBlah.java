import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.TreeMap;
import java.util.Map;

public class BlahBlah {

	public static void main(String[] args) throws Exception {

		String text = Files.readString(Path.of("Meditations.txt"));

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

		long treeStart = System.nanoTime();
		TreeMap<String, Integer> wordCount = new TreeMap<>();

		for (String word : words) {
			int currentCount = wordCount.getOrDefault(word, 0);
			wordCount.put(word, currentCount + 1);
		}

		List<Map.Entry<String, Integer>> topWords = new ArrayList<>();

		for (Map.Entry<String, Integer> entry : wordCount.entrySet()) {
			String word = entry.getKey();

			if (word.length() > 6) {
				int position = 0;

				//Keep their counts fitst. Equal counts keep their current order.
				while (position < topWords.size()
				&& topWords.get(position).getValue() >= entry.getValue()) {	
					position++;
				}

				if (position < 5 ){
					topWords.add(position, entry);

					if (topWords.size() > 5) {
						topWords.remove(5);
					}
				}

			}
		}//End of for loop

		System.out.println("Top words: ");
		for (Map.Entry<String, Integer> entry : topWords) {
			System.out.println(entry.getKey() + " = " + entry.getValue());
		}

		long treeElapsed = System.nanoTime() - treeStart;
		System.out.printf("TreeMap elapsed time: %.3f ms%n", treeElapsed / 1_000_000.0);


	}//End of main method

}//End of class
