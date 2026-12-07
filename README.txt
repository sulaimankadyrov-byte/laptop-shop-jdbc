Laptop Shop with JDBC and H2

Folders:
  src  - Java source files
  lib  - h2-2.5.250.jar (H2 JDBC driver)
  sql  - SQL script for the IntelliJ SQL console

Run in IntelliJ IDEA:
  1. Open this folder as a project.
  2. Right-click lib/h2-2.5.250.jar and choose Add as Library.
  3. Run Main.
  The folder db is created automatically and keeps the database file.

Run in terminal (Windows uses ; instead of : in the classpath):
  javac -d out src/*.java
  java -cp "out:lib/h2-2.5.250.jar" Main

Database Navigator connection:
  Driver:   org.h2.Driver
  URL:      jdbc:h2:file:./db/laptopshop;AUTO_SERVER=TRUE
  User:     test
  Password: (empty)
