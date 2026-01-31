package logic;

import java.util.HashSet;
import java.util.Set;

public class SimilarityChecker {

    // STEP 6: Tokenization
    public static Set<String> tokenize(String code) {

        String[] tokens = code.split("[^a-zA-Z0-9]+");
        Set<String> tokenSet = new HashSet<>();

        for (String token : tokens) {
            if (!token.isEmpty()) {
                tokenSet.add(token.toLowerCase());
            }
        }

        return tokenSet;
    }

    // STEP 7: Similarity calculation (Jaccard)
    public static double calculateSimilarity(Set<String> set1, Set<String> set2) {

        Set<String> intersection = new HashSet<>(set1);
        intersection.retainAll(set2);

        Set<String> union = new HashSet<>(set1);
        union.addAll(set2);

        return (double) intersection.size() / union.size();
    }
}
