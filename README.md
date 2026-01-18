# Library Management System

## Project Overview
A Java-based library management system that manages rentable items (Books and DVDs) and library members (Students and Civilians). The system handles borrowing/returning items, tracks availability, manages member credits, and persists data to files.

## Features
- **Multiple Item Types**: Support for Books and DVDs with specific attributes
- **Member Categories**: 
  - Students: Free borrowing with quantity limits
  - Civilians: Credit-based rental system
- **Item Management**: Track availability, rental history, and return dates
- **Data Persistence**: Save/load system state from text files
- **Rental Tracking**: Monitor borrowed items and past owners

## Class Structure

### Core Classes
- **LibraryItem** (Parent): Base class for all library items
  - Attributes: Serial number, title, author/director, publisher/producer, genre, status, availability date
  - Manages rental status and pricing

- **Book** (Child of LibraryItem): Represents books
  - Additional attribute: Number of pages
  - Custom pricing based on book rental cost

- **DVD** (Child of LibraryItem): Represents DVDs
  - Additional attribute: Size in MB
  - Custom pricing based on DVD rental cost

- **Person** (Parent): Base class for library members
  - Attributes: Name, gender, address, age, phone number
  - Manages borrowed items list

- **Student** (Child of Person): Student members
  - Free borrowing up to maximum limit (default: 3 items)
  - Student ID tracking

- **Civilian** (Child of Person): Civilian members
  - Credit-based system (default: $40)
  - Pay-per-rental model

## Requirements
- Java 8 or higher
- No external dependencies required

## File Format

### members.txt
Format: `[S|C]&[Name]&[Address]&[Gender]&[Age]&[PhoneNb]&[ID]&[Balance]&[SerialNumbers##]`
