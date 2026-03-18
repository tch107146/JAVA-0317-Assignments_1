# Advanced Terminal-Based Login Management System
> 進階終端機登入管理系統

This project is an advanced terminal-based login and registration system developed in Java. It serves as **Assignment 1** for the Java Programming course. The system demonstrates the practical application of core Object-Oriented Programming (OOP) principles and robust exception handling.

這是一個使用 Java 開發的進階終端機登入與註冊系統，為「Java程式設計(一)」的作業一。本專案展示了物件導向程式設計（OOP）核心原則與例外處理的實際應用。

## 🌟 Features (系統特色)

The system architecture is strictly designed following core OOP methodologies:
本系統架構嚴格遵循核心 OOP 方法論設計：

* **Encapsulation (封裝)**: Protects user credentials (`username`, `password`) using `private` access modifiers and validates input through public methods.
* **Inheritance (繼承)**: Utilizes a base `Person` class and extends it into `User` and `AdminUser` classes to establish a logical hierarchy.
* **Polymorphism (多型)**: Implements dynamic method dispatch via the `@Override` annotation for the `showRoleInfo()` method, displaying different roles based on the user type.
* **Collections (集合)**: Uses Java's `ArrayList` as an in-memory, dynamically resizing database to manage multiple user accounts.
* **Exception Handling (例外處理)**: Employs custom exceptions (`LoginFailedException`, `UserAlreadyExistsException`) and `try-catch-finally` blocks to prevent runtime crashes and gracefully handle invalid inputs.

## 📂 File Structure (檔案結構)

* `JAVA_0317_Assignments_1.java`: The main Java source code containing all classes and system logic. (Java 主程式碼)
* `JAVA_0317_Assignments_1.tex`: The IEEE-formatted paper explaining the system architecture, written in XeLaTeX. (IEEE 格式的 XeLaTeX 論文原始碼)
* `screenshot.png`: The terminal execution trace demonstrating normal operations and exception handling. (程式執行結果截圖)
* `README.md`: Project documentation. (專案說明文件)

## 🚀 How to Run (如何執行程式)

### Prerequisites (環境要求)
* Java Development Kit (JDK) 8 or higher.

### Execution Steps (執行步驟)
1. Open your terminal or command prompt. (開啟終端機或命令提示字元)
2. Navigate to the directory containing the Java file. (切換至檔案所在目錄)
3. Compile the Java source code: (編譯程式碼)
   ```bash
   javac JAVA_0317_Assignments_1.java
   ```
4. Run the compiled program: (執行程式)
   ```bash
   java JAVA_0317_Assignments_1
   ```

## 📄 How to Compile the Paper (如何編譯論文)

The project report is written in LaTeX using the IEEE conference format.
本專案的報告採用 IEEE 會議格式以 LaTeX 撰寫。

1. Ensure you have a TeX distribution installed (e.g., MiKTeX, TeX Live). (確保已安裝 MiKTeX 等編譯環境)
2. Ensure `screenshot.png` is in the same directory as the `.tex` file. (確保截圖與 tex 檔在同一目錄)
3. Compile using **XeLaTeX** to properly support the formatting: (使用 XeLaTeX 編譯)
   ```bash
   xelatex JAVA_0317_Assignments_1.tex
   ```
4. A PDF file (`JAVA_0317_Assignments_1.pdf`) will be generated in the same directory. (將會在同目錄生成 PDF 檔)

---
**Author**: Cheng-Hsu Tsai (Alexen)
**Institution**: National Penghu University of Science and Technology