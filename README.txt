BankX - Java Swing Banking System (Modern Flat UI)
Project name: BankX
Database name: finbank

Quick start (Windows):
1. Install MySQL and create a user. Default DB connection is in src/db/DBConnection.java:
   URL: jdbc:mysql://localhost:3306/finbank
   USER: root
   PASS: password
   Change credentials there if needed.

2. Import SQL:
   Open MySQL client and run sql/finbank.sql to create database and initial admin (username: admin / password: admin123)

3. Add MySQL Connector/J:
   Download the MySQL JDBC connector (mysql-connector-java.jar) and place it into the lib\ folder.

4. Compile:
   Double-click compile.bat (or run in PowerShell using .\compile.bat). This will compile sources into bin\

5. Run:
   Double-click run.bat (or run .\run.bat). Login with admin/admin123.

Notes:
- This project is intentionally simple and modular. You can extend by adding validations, password hashing, pagination, and better UI styling.
- I could not include the MySQL connector JAR due to distribution constraints. Please download it from dev.mysql.com and place in lib\
