# LLM ChatBot – Credit Task 8.1

## Overview
This Android application is a simple AI-powered chatbot app developed in Kotlin using Android Studio. It allows users to enter a username, proceed to a chat screen, send messages, receive responses from a chatbot backend, and store previous conversations locally using Room database.

## Features
- Username-based login screen
- Chat interface with user and bot messages
- Message timestamps on each bubble
- Persistent chat history using Room
- Previous conversations loaded automatically for each user
- Blue-themed UI based on the provided wireframe
- Fallback chatbot response if API is not configured

## Technologies Used
- Kotlin
- Android Studio
- Room Database
- RecyclerView
- View Binding
- Coroutines
- OkHttp
- JSON
- Material Components

## How to Run
1. Open the project in Android Studio
2. Sync Gradle
3. Run the app on an emulator or Android device
4. Enter a username and start chatting

## LLM Backend Notes
The code includes a configurable API service.
If no API URL or key is configured, the app will use a fallback local response so the UI and Room history still work for demonstration.

## Author
- Your Name
- Your Student ID

## LLM Usage Declaration
ChatGPT was used to help debug parts of the code, structure the README.md file, and prepare the final submission document for this task.
