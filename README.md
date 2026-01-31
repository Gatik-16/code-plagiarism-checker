# Code Plagiarism Checker (Java)

A Java-based code plagiarism detection system that analyzes source code files and calculates similarity using tokenization and Jaccard similarity. The project includes a simple desktop UI built with Java Swing for file selection and result visualization.

---

## 🚀 Features

- Upload and compare two source code files
- Removes comments and normalizes code formatting
- Tokenizes code into logical units
- Calculates plagiarism percentage using Jaccard similarity
- Simple and clean desktop UI using Java Swing
- Backend and frontend cleanly separated

---

## 🛠 Tech Stack

- **Language:** Java
- **Frontend:** Java Swing
- **Backend:** Core Java
- **Concepts Used:**
    - File Handling
    - Regular Expressions
    - Tokenization
    - Set Theory
    - Jaccard Similarity
    - MVC-style separation

---

## 📂 Project Structure

src/
├── logic/
│ └── SimilarityChecker.java
├── main/
│ └── plagiarismChecker.java
├── parser/
│ └── CodeCleaner.java
├── ui/
│ └── PlagiarismUI.java
└── util/
└── FileUtil.jav


---

## ⚙️ How It Works

1. User selects two source code files using the UI
2. Files are read using Java File I/O
3. Comments and extra whitespace are removed
4. Code is tokenized into logical components
5. Jaccard similarity is calculated
6. Plagiarism percentage is displayed in the UI

---

## ▶️ How to Run

1. Clone the repository
2. Open the project in IntelliJ IDEA
3. Run `PlagiarismUI.java`
4. Upload two `.java` files
5. Click **Check Plagiarism** to view similarity percentage

---

## 📌 Future Enhancements

- Variable renaming normalization
- AST-based comparison
- Web version using Spring Boot
- Support for multiple programming languages
- Detailed similarity report

---

## 👨‍💻 Author

**Gatik Yadav**  
B.Tech CSE  
SRM University  
