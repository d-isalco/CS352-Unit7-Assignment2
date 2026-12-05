import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.TreeMap;
import java.util.Map;
import java.util.HashMap;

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

		for (String mapType : List.of("TreeMap", "HashMap")){
			System.out.println(mapType + " top words: ");

			long start = System.nanoTime();
			Map<String, Integer> wordCount;
			if (mapType.equals("TreeMap")) {
				wordCount = new TreeMap<>();
			} else {
				wordCount = new HashMap<>();
			}

			for (String word : words) {
				int currentCount = wordCount.getOrDefault(word, 0);
				wordCount.put(word, currentCount + 1);
			}

			List<Map.Entry<String, Integer>> topWords = new ArrayList<>();

			for (Map.Entry<String, Integer> entry : wordCount.entrySet()) {
				String word = entry.getKey();
				if (word.length() <= 6 ) {
					continue;
				}

				int position = 0;

				while (position < topWords.size()) {
					Map.Entry<String, Integer> current = topWords.get(position);

	
					if (entry.getValue() > current.getValue()
						|| (entry.getValue().equals(current.getValue())
							&& word.compareTo(current.getKey()) < 0)){
							
						break;
					}

					position++;
				}

				if (position < 5) {
					topWords.add(position, entry);
					if (topWords.size() > 5) {
						topWords.remove(5);
					}	
				
				}
			}//End of for loop

			for (Map.Entry<String, Integer> entry : topWords) {
				System.out.println(entry.getKey() + " = " + entry.getValue());
			}

			long elapsed = System.nanoTime() - start;
			System.out.printf("%s elapsed time: %.3f ms%n\n", 
				mapType, elapsed / 1_000_000.0);

		}//End of map type loop
	}//End of Main
}//End of class - FINAL CODE
