# Concert Tour Manager - Before Midnight Tour 2026

A modern, high-performance Java desktop application designed to manage, schedule, and track concert logistics for the upcoming **Before Midnight Tour 2026**. Built entirely through custom code using Java Swing, this project avoids native GUI builders to ensure an optimized, clean, and highly customizable user interface.

## 🚀 Features

*   **Global Immersive UI**: Fully customized application frame utilizing a dynamic, scaled background image for an engaging visual experience.
*   **Data Persistence**: Real-time read and write system via native Java File I/O stream operations using lightweight flat `.txt` files.
*   **Chronological Date Sorting**: Built-in algorithmic sorting tool that reorganizes the event timeline sequentially using the modern Java Date API (`LocalDate`).
*   **Intuitive Location Filtering**: Advanced text search capabilities filtering active tour cities instantly directly inside the graphical component lifecycle.
*   **Financial Insights**: Dynamic execution of operational metrics calculating automatic field transformations such as *Total Revenue* per event based on sales parameters.
*   **Custom Brand Integration**: Custom asset deployment linking customized icon assets (`UhZ0qiOg.png`) directly into the native OS application header.

## 🛠️ Built With

*   **Language**: Java SE 8+
*   **GUI Framework**: Java Swing & AWT (Developed entirely via custom code layout managers)
*   **Build Tool & Dependency Management**: Apache Maven
*   **Storage**: Flat Text Files (`.txt`)

## 📂 Project Structure

```text
src/
├── main/
│   ├── java/
│   │   ├── main/          # Main application initializer
│   │   ├── model/         # Business logic layer (Concerto object)
│   │   └── view/          # User Interface components (DigressaoFrame)
│   └── resources/         # Graphic assets (Background image and title bar icon)
```

## 💻 How to Run

1. Clone this repository to your local machine:
   ```bash
   git clone https://github.com/kiraDarthur/concert-tour-manager.git
   ```
2. Open the project folder inside **NetBeans IDE**.
3. Ensure the asset files (`dsasd.jpg` and `UhZ0qiOg.png`) are located inside the `src/main/resources/` directory.
4. Right-click on the project node and select **Clean and Build**.
5. Click **Run** to execute the application.

---
*Developed as part of the CINELWeek 2026 project curriculum.*
