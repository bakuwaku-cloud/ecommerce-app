# Emporium – JavaFX E-Commerce Application

## Overview
Emporium is a Java-based e-commerce application built with JavaFX. It allows users to browse jewelry products, add items to a shopping cart, and place orders. The application demonstrates object-oriented programming concepts, package organization, and UI design using JavaFX.

---

## Features
- Browse jewelry products (fetched from DummyJSON API)
- Add items to cart
- Remove items from cart (trash icon + confirmation popup)
- Login using a simple name-based system
- Place orders and view them in the account page
- Order history with item breakdown and totals
- Popup dialogs for:
  - Add to cart
  - Login required
  - Delete confirmation
- Console logging for:
  - User login
  - Add/remove cart actions
  - Order placement

---

## Technologies Used
- Java (JDK 25)
- JavaFX SDK 26
- Gson 2.11.0 (JSON parsing)
- DummyJSON API

---

## Project Structure
src/
├── App.java
├── components/
│ ├── NavBar.java
│ └── PopUp.java
├── pages/
│ ├── HomePage.java
│ ├── Shop.java
│ ├── Cart.java
│ └── Account.java
├── com/
│ └── ecommerce/
│ ├── Product.java
│ ├── Customer.java
│ ├── ProductStore.java
│ └── orders/
│ └── Order.java
└── resources/
└── style.css

---

## Requirements
Make sure you have the following installed:

- **Java JDK 25**
- **JavaFX SDK 26**
- **Gson 2.11.0**

---

## Installation

### 1. Install Java (JDK 25)
Download and install:
https://www.oracle.com/java/technologies/downloads/

Verify:
`java -version`
`javac -version`


---

### 2. Install JavaFX SDK 26
Download:
https://openjfx.io/

Extract to:
`C:\YOUR\DESIRED\PATH\javafx-sdk-26\`

---

### 3. Install Gson
Download:
https://repo1.maven.org/maven2/com/google/code/gson/gson/2.11.0/gson-2.11.0.jar

Place in project:
`/lib/gson-2.11.0.jar`

---

## Compile Instructions

Run inside the `src` folder:
`javac --module-path "C:\PATH\TO\javafx-sdk-26\lib" --add-modules javafx.controls -cp ".;..\lib\gson-2.11.0.jar" App.java components*.java pages*.java com\ecommerce*.java com\ecommerce\orders*.java`


---

## VS Code Setup (Optional but Recommended)

If you are using Visual Studio Code, you can configure JavaFX and Gson so you can run the app directly from the editor.

### 1. Install Extensions
Install:
- Extension Pack for Java
- Java Debugger

---

### 2. Create `.vscode/launch.json`

Create a folder named `.vscode` in your project root, then add:

`{"version": "0.2.0",
  "configurations": [
    {
      "type": "java",
      "name": "Current File",
      "request": "launch",
      "mainClass": "App",
      "vmArgs": "--module-path \"C:\\Program Files\\Java\\javafx-sdk-26\\lib\" --add-modules javafx.controls"
    }
  ]
}


---

### 3. Create `.vscode/settings.json`

`{
    "java.project.sourcePaths": ["src"],
    "java.project.outputPath": "bin",
    "java.project.referencedLibraries": [
        "lib/**/*.jar",
        "C:/Program Files/Java/javafx-sdk-26/lib/**/*.jar"
    ]
}`

---

## Run Instructions
`java --module-path "C:\PATH\TO\javafx-sdk-26\lib" --add-modules javafx.controls -cp ".;..\lib\gson-2.11.0.jar" App`


---

## Notes
- Replace `C:\PATH\TO\javafx-sdk-26` with your actual path
- Run commands from inside the `src` directory
- Gson must be located in `/lib`

---

## License

MIT License

Copyright (c) 2026 Angelica

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software, and to permit persons to do so, subject to the
following conditions:

The above copyright notice and this permission notice shall be included in all
copies or substantial portions of the Software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
SOFTWARE.

---

## Credits

This project uses the following external resources:

- **DummyJSON API**  
  Used for fetching product data.  
  https://dummyjson.com/

- **Lorem Picsum**  
  Used previously for placeholder images during development.  
  https://picsum.photos/

---

All external resources are used for educational and non-commercial purposes.