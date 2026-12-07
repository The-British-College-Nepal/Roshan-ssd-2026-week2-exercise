
package counter;

/**
 * Defines the contract for sentence analysis operations.
 */
public interface Counter {

    /**
     * Counts the number of words in a sentence.
     *
     * @param sentence the input string to analyze
     * @return the number of words in the sentence
     */
    int countWords(String sentence);

    /**
     * Counts the total number of alphabetic letters in a sentence.
     *
     * @param sentence the input string to analyze
     * @return the number of alphabetic letters
     */
    int countLetters(String sentence);

    /**
     * Gets the total character length of a sentence,
     * including spaces.
     *
     * @param sentence the input string to analyze
     * @return the total number of characters
     */
    int getLength(String sentence);
}
