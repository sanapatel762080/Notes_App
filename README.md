# 📝 Notes App (Java Console Application)

## Overview
The **Notes App** is a simple Java-based console application that allows users to:
- Write notes
- Read notes
- Exit the application

The notes are saved in a text file (`notes.txt`), so they persist even after the program is closed.


##  Features
- **Write a Note** – Add a new note (single line) to the `notes.txt` file.
- **Read Notes** – Display all saved notes from the file.
- **Persistent Storage** – Notes remain saved until manually deleted.
- **Menu-Driven Interface** – Easy-to-use menu for navigation.

---

## 🛠️ Technologies Used
- **Java** (Core Java, File Handling)
- **File I/O** (`FileWriter`, `BufferedWriter`, `FileReader`, `BufferedReader`)
- **Scanner** for user input
- **Try-with-resources** for automatic resource management

---

## 📂 Project Structure
NotesApp/
│
├── NoteApp.java # Main Java source code
├── notes.txt # File where notes are stored
└── README.md # Project documentation


---

## How to Run
1. **Clone the repository**
   ```bash
   git clone https://github.com/your-username/Notes_App.git

2. Navigate to the project folder
    cd NotesApp
3. Compile the Java program
    javac NoteApp.java
4. Run The Java Program
    java NoteApp.java

# Usage
- When the app runs, you’ll see a menu:

***********WELCOME TO NOTES APP*************
***********                    *************
**          Select The Option Below        **
**                                         **
**         1. Write A Note                 **
**         2. Read A Note                  **
**         3. Exit                         **

