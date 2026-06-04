# 💱 Currency Converter

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Swing](https://img.shields.io/badge/GUI-Java_Swing-blue?style=for-the-badge)
![Status](https://img.shields.io/badge/Status-Active-success?style=for-the-badge)

A lightweight, high-precision desktop application built in Java that allows users to seamlessly convert between multiple global currencies. Designed with a clean Graphical User Interface (GUI) and robust financial arithmetic to prevent floating-point errors.

---

## ✨ Key Features

* **Interactive GUI:** A clean, user-friendly interface built entirely with Java Swing (`JFrame`, `JComboBox`, `JPanel`).
* **High-Precision Math:** Utilizes `java.math.BigDecimal` to ensure absolute accuracy in financial calculations, eliminating the rounding errors common with standard primitive `double` types.
* **Robust Input Validation:** Safeguards against application crashes by elegantly handling empty fields, negative values, and non-numeric characters using `try-catch` blocks and `JOptionPane` alerts.
* **Base-Value Conversion Logic:** Implements a highly scalable conversion algorithm that routes all calculations through a central base currency (PKR), allowing for infinite currency-to-currency combinations.

## 🌍 Supported Currencies

Currently, the application supports real-time calculation logic for the following currencies:
* **PKR** (Pakistani Rupee) - *Base Currency*
* **USD** (US Dollar)
* **GBP** (British Pound)
* **EUR** (Euro)
* **AED** (UAE Dirham)
* **INR** (Indian Rupee)
* **CNY** (Chinese Yuan)
* **AUD** (Australian Dollar)
* **CAD** (Canadian Dollar)
* **TRY** (Turkish Lira)
* **JPY** (Japanese Yen)

---

## 🚀 Getting Started

Follow these steps to run the application locally on your machine.

### Prerequisites
* **Java Development Kit (JDK):** Make sure you have JDK 8 or higher installed. You can verify this by running `java -version` in your terminal.

### Installation & Execution

1. **Clone the repository:**
   ```bash
   git clone [https://github.com/Awais-Khann/CurrencyConverter.git](https://github.com/Awais-Khann/CurrencyConverter.git)
