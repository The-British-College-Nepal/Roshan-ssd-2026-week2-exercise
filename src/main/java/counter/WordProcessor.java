
package counter;

public class WordProcessor implements Counter {

    // Step 3: Encapsulated fallback text
    private String text = "";

    // Getter method
    public String getText() {
        return this.text;
    }

    // Setter method
    public void setText(String text) {
        this.text = text;
    }

    // Count words
    @Override
    public int countWords(String sentence) {

        if (sentence == null) {
            sentence = this.text;
        }

        if (sentence.isEmpty()) {
            return 0;
        }

        return sentence.split(" ").length;
    }

    // Count letters
    @Override
    public int countLetters(String sentence) {

        if (sentence == null) {
            sentence = this.text;
        }

        int letters = 0;

        for (int i = 0; i < sentence.length(); i++) {
            char ch = sentence.charAt(i);

            if (Character.isLetter(ch)) {
                letters++;
            }
        }

        return letters;
    }

    // Get total character length
    @Override
    public int getLength(String sentence) {

        if (sentence == null) {
            sentence = this.text;
        }

        return sentence.length();
    }
}
