Productivity app with a study app, business app, inventory tracking app, and an expense tracker.
The expense app - you can enter expenses, delete, edit, and i forget the other functions. When you are done, you can export a .txt file of all the expenses.
Inventory Tracking App - you can enter items, take them out, check who is holding an item.
Business app - enter products into a catalog, edit the price, see how many of each item there is
Study app - enter how many things you have to do, how long it will take, the desc. then enter how many hours you can work during the week, and it will give you how much ime you have to work during the week to finish stuff based on priority.

<img width="1162" height="202" alt="image" src="https://github.com/user-attachments/assets/7c0de3d8-daa0-407d-8154-1cb6eabd67de" />


# Inventory Management System

A Java-based inventory management application.

## Download and run on macOS

1. Download `InventoryManagementSystem-macOS.zip` from the Releases section.
2. Unzip the download.
3. Keep `Run-InventoryManagementSystem.command` beside `InventoryManagementSystem.app`.
4. Double-click `Run-InventoryManagementSystem.command` to launch the application.

Java does not need to be installed to run the packaged app.

If macOS blocks the launcher the first time, right-click `Run-InventoryManagementSystem.command`, choose **Open**, then confirm.
If macOS still doesn't let it run then head to privacy and security in settings and launch the app from there

## Source code

The Java source files are:

- `Main.java`
- `expenses.java`
- `Object.java`
- `studyApp.java`

The application starts from `Main.java`.

## Build

With a JDK installed, run these commands from the folder containing the Java files:

```bash
mkdir -p out
javac -d out Main.java expenses.java Object.java studyApp.java
