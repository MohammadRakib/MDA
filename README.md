# 🎬 MDA - Movie Discovery App

A modern Android application for discovering, searching, and managing your favorite movies. Built with Kotlin and modern Android architecture patterns.


## ✨ Features

### 🎯 Core Features
- **📺 Trending Movie Discovery By Genre**: Browse movies organized by genres which are trending currently
- **🔍 Real-time Search**: Instant search suggestions as you type
- **📋 Detailed Movie Information**: Comprehensive movie details including:
  - Synopsis
  - Ratings and release dates
  - High-resolution backdrop images
  - Production details and budget information
- **❤️ Favorites Management**: Add/remove movies from your personal collection
- **💾 Offline Support**: View your favorite movies list even without internet connection


## 📱 Screenshots

### Discovery Screen
![Discovery Screen](ss/discover.png)
*Browse trending movies organized by genres*

### Search Functionality
![Search Screen](ss/search1.png)
*Real-time search with instant suggestions*

![Search Results](ss/search2.png)
*Comprehensive search results*

### Movie Details
![Movie Details 1](ss/details1.png)
*Detailed movie information with high-resolution images*

![Movie Details 2](ss/details2.png)
*Complete movie metadata and production details*

![Movie Details 3](ss/details3.png)
*Add to favorites functionality*

### Favorites Management
![Favorites Screen](ss/favourite.png)
*Your personal collection of favorite movies*

### 🏗️ Technical Features
- **🏛️ Clean Architecture**: MVVM pattern with Repository pattern
- **💉 Dependency Injection**: Hilt for modern dependency management
- **🔄 Reactive Programming**: StateFlow and Coroutines for reactive UI updates
- **🗄️ Local Database**: Room database for offline favorites storage
- **🌐 Network Layer**: Retrofit with Moshi for API communication
- **🖼️ Image Loading**: Glide for efficient image caching and loading
- **🎨 Modern UI**: Material Design 3 with custom theming

## 🛠️ Tech Stack

- **Language**: Kotlin
- **Architecture**: MVVM + Clean Architecture
- **UI**: View Binding + Material Design 3
- **Dependency Injection**: Hilt
- **Database**: Room
- **Network**: Retrofit + Moshi + OKHttp3
- **Image Loading**: Glide
- **Async Operations**: Coroutines + Flow
- **Navigation**: Navigation Component


## 🚀 Project Setup

### Installation

1. **Clone the repository and open the project with your android studio**
   ```bash
   git clone https://github.com/MohammadRakib/MDA.git
   ```

2. **Get your TMDB API Key**
   - Visit [The Movie Database (TMDB)](https://www.themoviedb.org/settings/api)
   - Create an account and request an API key
   - Add your API key to `gradle.properties`:
   ```properties
   TMDB_API_KEY=your_api_key_here
   ```

3. **Build and Run**

## 🏗️ Project Structure

```
app/
├── src/main/java/com/rakib/mda/
│ ├── data/
│ │ ├── local/ # Room database entities and DAOs
│ │ ├── remote/ # API interfaces and DTOs
│ │ └── repository/ # Repository implementations
│ ├── domain/
│ │ ├── model/ # Domain models
│ │ ├── repository/ # Repository interfaces
│ │ └── usecase/ # Use cases
│ ├── presentation/
│ │ ├── discovery/ # Movies discovery screens
│ │ ├── search/ # Search functionality
│ │ └── details/ # Movie details screen
│ └── DI/ # Dependency injection modules
└── src/main/res/
├── layout/ # XML layouts
├── values/ # Colors, strings, themes
└── navigation/ # Navigation graphs
```

## 🙏 Acknowledgments

- [The Movie Database (TMDB)](https://www.themoviedb.org/) for providing the movie data API

## 📞 Contact

email - mohammadrakibzaman@gmail.com