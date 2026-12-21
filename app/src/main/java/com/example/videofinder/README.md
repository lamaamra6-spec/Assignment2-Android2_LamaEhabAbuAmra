# VideoFinder - YouTube Video Search App

Assignment 2 - Android 2
Lama Ehab Abu Amra

## Description
An Android app that searches YouTube videos using the YouTube Data API v3 and shows the results in a RecyclerView. Each result shows the video thumbnail, title, channel title, published date, and description. Tapping a result opens the video on YouTube.

## Features
- Search videos by keyword
- Results in a RecyclerView with thumbnail, title, channel, date, and description
- Sort results by relevance, viewCount, rating, or date using a Spinner (bonus feature)
- Thumbnail loading with Glide and a default placeholder image
- ProgressBar while loading
- Network connection check and Snackbar error messages
- Search button disabled until text is entered
- Tap a video to open it on YouTube

## How to run
1. Open the project in Android Studio.
2. Wait for Gradle sync to finish.
3. Run the app on an emulator or a real device with internet connection.
4. Enter a search term, choose a sorting option, and press Search.

## Built with
Java, View Binding, AsyncTask, OkHttp, Glide, RecyclerView, YouTube Data API v3.
