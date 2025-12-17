package lab3;

public class Lab3 {
    public static void main(String[] args) {
        int recordBookNumber = 4216;

        int C3 = Math.floorMod(recordBookNumber, 3);
        int C17 = Math.floorMod(recordBookNumber, 17);
        StringBuffer text = new StringBuffer(
                "Cat runs fast. Dog runs too! Cat sleeps. "
                        + "Do cats run? Yes, cats run."
        );

        try {
            if (C3 != 1) {
                throw new IllegalStateException("This solution is written for C3=1 (StringBuffer). Current C3=" + C3);
            }
            if (C17 != 0) {
                throw new IllegalStateException("This solution is written for C17=0 (action #0). Current C17=" + C17);
            }

            Lab3TextProcessor.Result result = Lab3TextProcessor.findMaxSentenceCountWithSameWords(text);

            System.out.println("Record book number: " + recordBookNumber);
            System.out.println("Derived constants: C3=" + C3 + ", C17=" + C17);
            System.out.println("Text type: StringBuffer");
            System.out.println("Task: find the maximum number of sentences that share the same word");
            System.out.println();

            System.out.println("Sentences found: " + result.getSentenceCount());
            System.out.println("Maximum sentence count sharing a word: " + result.getMaxCount());
            System.out.println("Word(s) that appear in that many sentences: " + result.getWords());
        } catch (Exception ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }
}
