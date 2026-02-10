# Overview
A Java-based desktop application designed to facilitate online shopping with flexible payment options. The system allows customers to browse products and choose between full payment or installment plans, while providing administrators with tools to manage inventory and monitor customer data.

# Features
👤 Customer Side

User Authentication: Secure login and registration pages with built-in validation for emails and phone numbers using Regular Expressions (Regex).


Product Browsing: A shopping page that displays products added by the admin.


Flexible Payment: Support for both Full Payment and Installment methods.


User-Friendly UI: Integration of JOptionPane for interactive feedback and alerts.

🛠 Admin Side

Product Management: A dedicated interface to add, update, delete, and refresh product listings.


Automated Calculations: The system automatically calculates the installment amount based on the total price and the number of months selected.


Customer Insights: A view for tracking customer information, purchased products, and their chosen payment methods.

# Technical Stack

Language: Java.


GUI Framework: Java Swing (utilizing JFrames, JPanels, and Tabbed Panes).


Database: SQL-based architecture with tables for adminpage and customerinfos.


Validation: Regex for data integrity.

# Database Schema
The project relies on two primary tables:


adminpage: Stores product details (ID, Name, Installments, Total Amount, and Installment Amount).


customerinfos: Stores user data (Name, Gmail, Password, Gender, Phone Number, Payment Method, and Product ID).

# Project Structure

5x JFrames 


7x Panels 


2x Core Classes 

# Developed By

Rüya Arslan Software Engineering student at Fatih Sultan Mehmet Vakıf University.
