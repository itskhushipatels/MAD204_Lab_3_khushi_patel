# MAD204 Lab 3 - Persistent Notes App

**Course:** MAD204 - Java Development for Mobile Applications  
**Lab:** 3  
**Name:** Khushi Patel   

## Description
This is a simple Android app that allows users to create, view, and delete notes.  
All notes are saved using **SharedPreferences** with **GSON**, so they remain even after the app is closed.

## Features
- Add new notes using a text field and button.  
- View notes in a RecyclerView list.  
- Delete a note by long pressing it.  
- Undo a deleted note using a Snackbar.  
- Notes are saved and loaded automatically when the app is reopened.

## Technologies Used
- Kotlin  
- RecyclerView  
- SharedPreferences  
- GSON  
- Snackbar (Material Design)


## Files
- `MainActivity.kt` — Handles UI logic and data persistence.  
- `MyAdapter.kt` — RecyclerView adapter for displaying notes.  
- `activity_main.xml` — Layout for main screen.  
- `item_row.xml` — Layout for each note item.  

## GitHub
Repository: MAD_204_Lab_3_khushi_patel
