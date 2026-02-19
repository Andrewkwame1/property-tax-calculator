# Property Tax Calculator - Android App

[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](https://opensource.org/licenses/MIT)
[![Platform](https://img.shields.io/badge/Platform-Android-green.svg)](https://developer.android.com/)
[![Language](https://img.shields.io/badge/Language-Java-orange.svg)](https://www.java.com/)

A specialized Android application designed to help homeowners and real estate professionals estimate property taxes. This tool automates the two-step calculation process typically used by local taxing authorities to derive property tax from market value.

---

## 📖 Table of Contents
- [Overview](#overview)
- [Key Features](#key-features)
- [Screenshots](#screenshots)
- [Calculation Logic](#calculation-logic)
- [Technical Stack](#technical-stack)
- [Project Architecture](#project-architecture)
- [Getting Started](#getting-started)
- [Usage Guide](#usage-guide)
- [License](#license)

---

## 🔍 Overview

In many jurisdictions, the property tax is not applied to the full market value of a home. Instead, it is applied to an **Assessment Value**. This app streamlines that math, preventing manual errors and providing instant feedback through a clean, responsive interface.

## 🚀 Key Features

- **Automated Multi-step Calculation**: Handles both the assessment percentage and the specific tax rate in one click.
- **Material Design 3 Components**: Utilizes `MaterialCardView` for result grouping and `Button` for clear call-to-action.
- **Robust Error Handling**: 
  - Validates against empty inputs.
  - Prevents negative value entries.
  - Gracefully handles non-numeric characters using `try-catch` blocks.
- **Dynamic Formatting**: Uses `DecimalFormat` to ensure all financial data is presented in a localized currency style (e.g., $1,234.56).

## 📱 Screenshots

| Main Input Screen | Calculation Results |
| :---: | :---: |
| ![Main Screen](screenshots/main_screen.png) | ![Results Screen](screenshots/results_screen.png) |

> **Note**: To display your own screenshots, create a folder named `screenshots` in the root directory and name your images `main_screen.png` and `results_screen.png`.

## 🧮 Calculation Logic

The application logic is encapsulated within `MainActivity.java`. It follows these specific rules:

1.  **Assessment Factor**: 60% (`0.60`) of the actual market value.
2.  **Tax Rate**: $0.64 for every $100 of the assessment value.

### Example:
- **Actual Value**: $100,000.00
- **Assessment Value**: $100,000 * 0.60 = **$60,000.00**
- **Property Tax**: ($60,000 / 100) * 0.64 = **$384.00**

## 🛠 Technical Stack

- **Primary Language**: Java 11
- **Minimum SDK**: API 23 (Android 6.0 Marshmallow)
- **Target/Compile SDK**: API 36
- **UI Toolkit**: XML Layouts with Material Design Components

## 📂 Project Architecture

```text
PropertyTaxCalculator/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/example/propertytaxcalculator/
│   │   │   │   └── MainActivity.java       # Core calculation & UI logic
│   │   │   └── res/
│   │   │       ├── layout/
│   │   │       │   └── activity_main.xml   # User interface definition
│   └── build.gradle                        # App-level build configuration
├── screenshots/                            # App screenshots for README
└── build.gradle                            # Project-level build configuration
```

## ⚙️ Getting Started

### Installation Steps
1.  **Clone the Repository**
    ```bash
    git clone https://github.com/yourusername/PropertyTaxCalculator.git
    ```
2.  **Import to Android Studio**
    - Launch Android Studio and select `Open`.
3.  **Run Application**
    - Select your device/emulator and click the **Run** (Play) button.

## 📝 Usage Guide

1.  **Input**: Enter the current market value of your property.
2.  **Action**: Tap the **Calculate Tax** button.
3.  **Review**: See the Assessment Value and Property Tax instantly.

## ⚖️ License

Distributed under the MIT License. See `LICENSE` for more information.

---
*Developed as a high-quality demonstration of Android development principles.*
