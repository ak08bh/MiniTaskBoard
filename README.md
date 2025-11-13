# MiniTaskBoard

# TaskBoard App

A modern Android task management application built with Jetpack Compose, Room Database, and Hilt dependency injection. This app allows users to create, update, delete, and track their daily tasks with an intuitive and colorful UI.

## Features

### Core Functionality
- **Create Tasks** - Add new tasks with title, subtitle, and detailed description
- **Edit Tasks** - Update existing task information
- **Delete Tasks** - Remove completed or unwanted tasks
- **Mark as Complete** - Check off completed tasks with a single tap
- **Sync Tasks** - Load dummy/sample tasks from a predefined dataset
- **Colorful UI** - Random color palettes for each screen providing visual variety

### Technical Features
- **Local Storage** - All tasks are stored locally using Room Database
- **Input Validation** - Real-time validation for required fields (title, subtitle, description)
- **Status Tracking** - Track task completion status
- **Date Stamping** - Automatic date assignment for each task
- **Smooth Navigation** - Clean navigation between list and detail screens

## Tech Stack

### Core Technologies
- **Kotlin** - Primary programming language
- **Jetpack Compose** - Modern declarative UI toolkit
- **Material Design 3** - Latest Material Design components and theming

### Architecture & Libraries
- **MVVM Architecture** - Model-View-ViewModel pattern for separation of concerns
- **Room Database** - Local data persistence
- **Hilt** - Dependency injection framework
- **Coroutines & Flow** - Asynchronous programming and reactive data streams
- **Navigation Component** - Type-safe navigation between screens
- **StateFlow** - State management for UI updates



## Screens

### 1. Task List Screen
- Displays all tasks in a scrollable list
- Each task card shows:
    - Title and description
    - Creation date
    - Completion status with checkbox
    - "Completed" label for finished tasks
- **Floating Action Button (FAB)** to create new tasks
- **Sync button** in the top bar to load sample tasks

### 2. Add/Edit Task Screen
- Form fields for:
    - **Title** - Main task heading
    - **Subtitle** - Secondary information
    - **Description** - Detailed task notes (expandable text area)
- Real-time input validation with error messages
- Dynamic button text ("Add Task" or "Update Task")
- **Delete button** (only visible when editing existing tasks)
- Color-themed background matching the app's palette



## Architecture

This app follows the **MVVM (Model-View-ViewModel)** architecture pattern with clean architecture principles:

- **Model Layer**: Room Database entities and data models for task management
- **Repository Layer**: Abstracts data sources and provides a clean API for data operations
- **ViewModel Layer**: Handles business logic, manages UI state using StateFlow, and coordinates between UI and repository
- **View Layer**: Jetpack Compose UI screens that observe state changes and render the interface

The app uses **Hilt** for dependency injection, making the code modular and testable. Data flows reactively from the database through Flow streams, ensuring real-time UI updates.

## Setup Instructions

### Prerequisites
- Android Studio Hedgehog or later
- Minimum SDK: API 24 (Android 7.0)
- Kotlin 1.9+

### Steps to Run
1. Clone or download the repository
2. Open the project in Android Studio
3. Wait for Gradle sync to complete
4. Connect an Android device or start an emulator
5. Click **Run** or press `Shift + F10`
6. The app will install and launch automatically

### Configuration
The project uses Hilt for dependency injection. Make sure your `build.gradle` files include:
- Hilt plugin applied
- Room, Compose, and Navigation dependencies
- Kotlin kapt plugin for annotation processing

All dependencies are already configured in the project, so no manual setup is needed.

## Usage

### Creating a Task
1. Tap the **+** (FAB) button on the main screen
2. Fill in the title, subtitle, and description
3. Tap **"Add Task"**
4. Task appears in the list with the current date

### Editing a Task
1. Tap on any task card in the list
2. Modify the fields as needed
3. Tap **"Update Task"**
4. Changes are saved immediately

### Deleting a Task
1. Tap on a task to open the edit screen
2. Tap the **delete icon** in the top bar
3. Task is removed from the database

### Marking Tasks Complete
1. Check the checkbox on any task card
2. "Completed" label appears
3. Status is saved automatically

### Syncing Sample Tasks
1. Tap the **sync icon** in the top bar
2. App loads 10 predefined sample tasks
3. Animation shows sync in progress
4. Tasks are added to your list

## Color Theming

The app uses a dynamic color palette system with random color schemes that include:
- Background color
- Container color
- Text color
- Accent color

Each screen gets a random color palette from a predefined set, creating visual variety while maintaining readability.

## Input Validation

The app validates all input fields in real-time:
- **Title**: Cannot be blank
- **Subtitle**: Cannot be blank
- **Description**: Cannot be blank

Error messages appear below each field when validation fails, and clear automatically when the user starts typing.
