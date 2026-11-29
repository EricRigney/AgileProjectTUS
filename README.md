# EventPass - Sporting Event Ticket Booking System - By A00329178

# Project Overview
EventPass is a Java-based ticket booking application developed as part of the Agile Software Design 3 individual project at TUS Athlone.

The system allows users to create accounts, log in, browse events, select seats, purchase tickets and manage their bookings. It also includes a ticket resale marketplace where users can list previously purchased tickets and other users can purchase available resale tickets.

# Features
# User Account Management
1. Create a new user account.
2. Log in using account details.
3. Validate login details.
4. Limit failed login attempts.
5. Log out and return to the login screen.

# Event Selection and Ticket Booking
1. Browse available sporting events and concerts.
2. Select an event and date.
3. Choose available seats from different seats.
4. Select VIP tickets where available.
5. View ticket payments.
6. Process ticket payments.
7. Display a booking confirmation with booking reference and ticket details.

# My Tickets
1. View previously purchased tickets.
2. Display ticket information, including event, date, seat and price.
3. Select a ticket to list for resale.

# Resale MarketPlace
1. List previously purchased tickets for resale.
2. Resale tickets must be listed at their original purchase price.
3. View available resale tickets.
4. Purchase tickets listed by other users.
5. Transfer ticket ownership to the new buyer.

# Data Storage
1. Use file handling to save and load account, seat and ticket information.
2. Store ticket details, including ticket ID, event, date, seat, original price, owner and resale status.

# Technologies Used
1. Java - Main programming language.
2. Java Swing - Graphical user interface.
3. ArrayList - Managing collections of tickets and other data.
4. File Handling - Saving and loading application data.
5. JUnit 5 - Unit testing and verification
6. Eclipse IDE - Development environment.
7. Git and GitHub - Version control and project management.

# Testing
JUnit 5 was used to test the application's main business logic.

Testing included:
1. Payment processing and ticket pricing.
2. Resale ticket creation and ownership transfer.
3. Ticket management and file storage.
4. Seat availability and booking.
5. Booking confirmation.
6. Login authenticator.
7. Login attempt limits.

These tests were used to check expected results, validate functionality and identify errors during development.

# How to Use/Run the Project
1. Download the EventPass repository from GitHub.
2. Open it in Eclipse.
3. Ensure JUnit 5 library is available for running tests.
4. Run the LoginSystem.java file as a Java Application.
5. View events, book or resale your tickets and enjoy.

# Limitations and Future Improvements 
1. Implement individual user payment balances that persist between sessions.
2. Improve the payment system to support more realistic transactions.
3. Add additional events and ticket categories.
4. Improve the user interface and overall user experience.
5. Introduce further validation and error handling.

# Important Information
Project: EventPass - Sporting Event Ticket Booking System

Course: BEng (Hons) Computer Engineering Level 8

Institution: Technological University of Shannon (TUS)

Module: Agile Software Design 3

By: A00329178 - Eric Rigney

