
package counter;

public class WordProcessor implements Counter {

    // Encapsulated fallback text
    private String text = "";

    // Store fallback text
    public void setText(String text) {
        this.text = text;
    }

    // Retrieve fallback text
    public String getText() {
        return text;
    }

    // Count words
    @Override
    public int countWords(String sentence) {

        if (sentence == null) {
            sentence = text;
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
            sentence = text;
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

    // Get total length
    @Override
    public int getLength(String sentence) {

        if (sentence == null) {
            sentence = text;
        }

        return sentence.length();
    }
}
