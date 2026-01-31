package main;

import java.util.Set;
import util.FileUtil;
import parser.CodeCleaner;
import logic.SimilarityChecker;

public class PlagiarismChecker {

    public static void main(String[] args) throws Exception {

        String code1 = FileUtil.readFile("code1.java");
        String code2 = FileUtil.readFile("code2.java");

        code1 = CodeCleaner.cleanCode(code1);
        code2 = CodeCleaner.cleanCode(code2);

        Set<String> tokens1 = SimilarityChecker.tokenize(code1);
        Set<String> tokens2 = SimilarityChecker.tokenize(code2);

        System.out.println("\nTokens from Code 1:");
        System.out.println(tokens1);

        System.out.println("\nTokens from Code 2:");
        System.out.println(tokens2);

        // ✅ FINAL STEP: similarity calculation
        double similarity = SimilarityChecker.calculateSimilarity(tokens1, tokens2);

        System.out.println(
                "\nPlagiarism Similarity: " + String.format("%.2f", similarity * 100) + "%"
        );
    }
}
