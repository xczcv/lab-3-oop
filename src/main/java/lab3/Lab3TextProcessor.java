package lab3;

import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class Lab3TextProcessor {

    private Lab3TextProcessor() {}
    public static Result findMaxSentenceCountWithSameWords(StringBuffer text) {
        if (text == null) throw new IllegalArgumentException("Text is null");

        String s = text.toString().trim();
        if (s.isEmpty()) throw new IllegalArgumentException("Text is empty");

        List<String> sentences = splitIntoSentences(s);
        if (sentences.isEmpty()) throw new IllegalArgumentException("No sentences found in the text");
        Map<String, Integer> counts = new HashMap<>();

        for (String sentence : sentences) {
            Set<String> uniqueWordsInSentence = extractUniqueWords(sentence);
            for (String w : uniqueWordsInSentence) {
                counts.put(w, counts.getOrDefault(w, 0) + 1);
            }
        }

        int max = 0;
        for (int c : counts.values()) {
            if (c > max) max = c;
        }

        Set<String> best = new TreeSet<>();
        for (Map.Entry<String, Integer> e : counts.entrySet()) {
            if (e.getValue() == max) best.add(e.getKey());
        }

        return new Result(sentences.size(), max, best);
    }

    static List<String> splitIntoSentences(String text) {
        String normalized = text.replace("\n", " ").replace("\r", " ").trim();
        if (normalized.isEmpty()) return Collections.emptyList();

        String[] parts = normalized.split("(?<=[.!?])\\s+");
        List<String> out = new ArrayList<>();
        for (String p : parts) {
            String t = p.trim();
            if (!t.isEmpty()) out.add(t);
        }
        return out;
    }

    static Set<String> extractUniqueWords(String sentence) {
        Pattern wordPattern = Pattern.compile("\\p{L}+(?:['’]\\p{L}+)?");
        Matcher m = wordPattern.matcher(sentence);

        Set<String> set = new HashSet<>();
        while (m.find()) {
            String w = m.group().toLowerCase(Locale.ROOT);
            set.add(w);
        }
        return set;
    }

    public static final class Result {
        private final int sentenceCount;
        private final int maxCount;
        private final Set<String> words;

        public Result(int sentenceCount, int maxCount, Set<String> words) {
            this.sentenceCount = sentenceCount;
            this.maxCount = maxCount;
            this.words = Collections.unmodifiableSet(new LinkedHashSet<>(words));
        }

        public int getSentenceCount() {
            return sentenceCount;
        }

        public int getMaxCount() {
            return maxCount;
        }

        public Set<String> getWords() {
            return words;
        }
    }
}
