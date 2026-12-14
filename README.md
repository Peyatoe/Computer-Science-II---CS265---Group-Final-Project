## Inventory Tracker

Writes inventory to stockList.txt unless stock is zero which it will then restock it instead.

## Getting Started

Welcome to the VS Code Java world. Here is a guideline to help you get started to write Java code in Visual Studio Code.

## Prerequisites
* **Java Development Kit (JDK):** Version 27
* **Operating System:** Windows (Note: This repository includes Windows-specific JavaFX native `.dll` binaries. macOS/Linux users will need to replace the JavaFX SDK files with their OS-specific versions from [Gluon](https://gluonhq.com).)
* **IDE:** VS Code (with the *Extension Pack for Java* installed(disable Java extension by Oracle Corporation because it is incompatible with using JavaFX JDK without build tools))

## Project Structure
```text
├── .vscode/
│ ├── launch.json # Contains VM arguments for JavaFX
│ └── settings.json # Links the local JavaFX JARs to the project
├── lib/# Bundled JavaFX JARs and native binaries (.dll)
├── bin/# Bundled JavaFX native binaries (.dll)
├── src/
│ └── Main.java # Application entry point
├── stockList.txt # Where the application writes processed inventory
├── password.txt # Where the password for login is kept
└── README.md
```

Meanwhile, the compiled output files will be generated in the `bin` folder by default.

> If you want to customize the folder structure, open `.vscode/settings.json` and update the related settings there.

## Dependency Management

The `JAVA PROJECTS` view allows you to manage your dependencies. More details can be found [here](https://github.com/microsoft/vscode-java-dependency#manage-dependencies).

## How to Run (VS Code)
Because this project uses a manually bundled JavaFX SDK rather than Maven or Gradle, the VM options must point to the local `lib` folder.

1. **Clone the repository:**
```bash
git clone https://github.com/Peyatoe/Computer-Science-II---CS265---Group-Final-Project
cd Computer-Science-II---CS265---Group-Final-Project
```
2. **Open in VS Code:** Open the root project folder in VS Code.
3. **Verify Referenced Libraries:**
* Open the **Java Projects** panel in the left sidebar.
* Expand **Referenced Libraries** and confirm the JavaFX `.jar` files from `/lib/` are listed. *(If not, `.vscode/settings.json` should automatically load them, or you can add them manually via the `+` icon).*
4. **Verify VM Arguments:**
Ensure your `.vscode/launch.json` includes the following `vmArgs` pointing to your local JavaFX `lib` directory:
```json
"vmArgs": "--module-path \"\${workspaceFolder}/lib/javafx-sdk/lib\" --add-modules javafx.controls,javafx.fxml"
```
5. **Run the App:** Open `Main.java` and click **Run** (or press `F5`) using debug mode so that VSCode doesn't ignore the json files in .vscode.

## Running via Command Line (Optional)
If you prefer to compile and run from the terminal, run these commands from the project root:

**Compile:**
```bash
javac --module-path lib/ --add-modules javafx.controls,javafx.fxml -d bin src/*.java
```

**Run:**
```bash
java --module-path lib/ --add-modules javafx.controls,javafx.fxml -cp bin Main
```

# Application Usage
Login with username and password("'Admin' and '1234' or whatever is in password.txt").
Enter item info and click add book or electronic.
Click move to queue to place the item that you have typed the ID of in the item number field in queue
Click process queue to write it into the stockList.txt unless its stock is 0 which in that case it will be taken out of queue and put in the restock stack
Click restock to restock the item to max stock and put it back in queue
From there you can process the queue again if you want to write it to stockList.txt