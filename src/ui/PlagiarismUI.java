package ui;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.util.Set;

import util.FileUtil;
import parser.CodeCleaner;
import logic.SimilarityChecker;

public class PlagiarismUI {

    private static File file1;
    private static File file2;

    public static void main(String[] args) {

        JFrame frame = new JFrame("Code Plagiarism Checker");
        frame.setSize(500, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout());

        JLabel titleLabel = new JLabel(
                "Code Plagiarism Checker",
                SwingConstants.CENTER
        );
        frame.add(titleLabel, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel(new GridLayout(3, 1, 10, 10));

        JButton uploadFile1Btn = new JButton("Upload File 1");
        JButton uploadFile2Btn = new JButton("Upload File 2");
        JButton checkBtn = new JButton("Check Plagiarism");

        buttonPanel.add(uploadFile1Btn);
        buttonPanel.add(uploadFile2Btn);
        buttonPanel.add(checkBtn);

        frame.add(buttonPanel, BorderLayout.CENTER);

        JLabel resultLabel = new JLabel(
                "Similarity: 0.00%",
                SwingConstants.CENTER
        );
        frame.add(resultLabel, BorderLayout.SOUTH);

        JFileChooser fileChooser = new JFileChooser();

        uploadFile1Btn.addActionListener(e -> {
            if (fileChooser.showOpenDialog(frame) == JFileChooser.APPROVE_OPTION) {
                file1 = fileChooser.getSelectedFile();
            }
        });

        uploadFile2Btn.addActionListener(e -> {
            if (fileChooser.showOpenDialog(frame) == JFileChooser.APPROVE_OPTION) {
                file2 = fileChooser.getSelectedFile();
            }
        });

        checkBtn.addActionListener(e -> {

            if (file1 == null || file2 == null) {
                JOptionPane.showMessageDialog(frame,
                        "Please select both files first!",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            try {
                String code1 = FileUtil.readFile(file1.getAbsolutePath());
                String code2 = FileUtil.readFile(file2.getAbsolutePath());

                code1 = CodeCleaner.cleanCode(code1);
                code2 = CodeCleaner.cleanCode(code2);

                Set<String> tokens1 = SimilarityChecker.tokenize(code1);
                Set<String> tokens2 = SimilarityChecker.tokenize(code2);

                double similarity =
                        SimilarityChecker.calculateSimilarity(tokens1, tokens2);

                resultLabel.setText(
                        "Similarity: " + String.format("%.2f", similarity * 100) + "%"
                );

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame,
                        "Error processing files",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
            }
        });

        frame.setVisible(true);
    }
}
