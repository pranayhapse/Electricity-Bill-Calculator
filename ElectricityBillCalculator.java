# Electricity Bill Calculator (Java GUI)

**Course:** Object-Oriented Programming (OOP) — CIE-2 Activity-6  
**Student Name:** Pranay Hapse  
**Roll Number:** IT2239  
**ZPRN:** 125UIT1128  

## Overview
A desktop GUI application built with Java Swing and AWT to calculate electricity bills for Domestic and Commercial consumers using slab-based tariff rates.

## OOP & Java GUI Concepts Used
- **Swing Components:** `JFrame`, `JPanel`, `JLabel`, `JTextField`, `JComboBox`, `JButton`, `JTextArea`, `JScrollPane`, `JOptionPane`
- **AWT Layout Managers:** `BorderLayout`, `GridLayout`, `FlowLayout`
- **Event Handling:** `ActionListener` interface and `actionPerformed()` method
- **Exception Handling:** `NumberFormatException` validation for invalid unit entries

## Tariff Structure
| Slab (Units) | Domestic Rate | Commercial Rate |
|---|---|---|
| 0 – 100 units | Rs. 3.50 / unit | Rs. 6.00 / unit |
| 101 – 300 units | Rs. 5.50 / unit | Rs. 8.00 / unit |
| Above 300 units | Rs. 7.50 / unit | Rs. 10.00 / unit |
| **Fixed Charge** | **Rs. 100.00** | **Rs. 250.00** |

## How to Compile & Run
```bash
javac ElectricityBillCalculator.java
java ElectricityBillCalculator
