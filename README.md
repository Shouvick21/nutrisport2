# NutriSport2

NutriSport2 is a modern, multi-platform e-commerce application for Android and iOS, built with Kotlin Multiplatform and Compose Multiplatform. It provides a seamless user experience for browsing and purchasing nutritional supplements and sports products.


## 🌟 About The Project

This project demonstrates a clean, modular, multi-module architecture for building KMP applications. It showcases a feature-rich e-commerce experience, including user authentication, product browsing, a shopping cart, and an admin panel for product management. The app is designed to be scalable and maintainable, with a strong emphasis on shared code and a consistent user interface across platforms.

## ✨ Features

* **Cross-Platform:** Single codebase for both Android and iOS, thanks to Kotlin Multiplatform.
* **Declarative UI:** A beautiful and responsive user interface built with Compose Multiplatform.
* **User Authentication:** Secure sign-in and sign-up functionality using Firebase Authentication.
* **Product Catalog:** Browse products by category, view detailed product information, and search for specific items.
* **Shopping Cart:** Add products to the cart, adjust quantities, and proceed to checkout.
* **User Profile:** View and update user profile information.
* **Admin Panel:** A dedicated section for administrators to manage products (create, update, delete).

## 🛠️ Tech Stack

This project is built with a modern tech stack, focused on best practices for Kotlin Multiplatform development:

* **Kotlin Multiplatform:** For sharing code between Android and iOS.
* **Compose Multiplatform:** For building the user interface for both platforms from a single codebase.
* **Ktor:** As the networking client for making API calls to the backend.
* **Koin:** For dependency injection.
* **Firebase:**
    * **Authentication:** For user sign-in and management.
    * **Realtime Database:** As the backend to store product and user data.
    * **Storage:** For hosting product images.
* **Kotlinx Serialization:** For parsing JSON data.
* **Coroutines & Flow:** For asynchronous programming.
* **Coil:** For image loading in Compose.

## 🏗️ Project Structure & Multi-Module Architecture

The project is organized into a multi-module architecture, promoting separation of concerns and scalability. This modular approach makes the codebase easier to manage, test, and scale. The main modules include:

* **`composeApp`**: The main application module that integrates all other modules and serves as the entry point for both Android and iOS apps.
* **`core_di`**: Handles the dependency injection setup for the entire application using Koin, bringing together all the modules from the feature and core layers.
* **`core_network`**: Contains the Ktor HTTP client setup and common networking logic, such as response handling and API constants.
* **`feature`**: This is the core of the application, with each feature encapsulated in its own set of modules. This separation allows for independent development and testing of each feature. The features include:
    * **`auth`**: Manages user authentication.
    * **`home`**: The main screen of the application.
    * **`profile`**: Handles user profile management.
    * **`cart`**: Implements shopping cart and checkout functionality.
    * **`manageproduct`**: An admin-only feature for managing products (Create, Read, Update, Delete).
    * **`product_details`**: Displays detailed information about a specific product.
    * **`product_overview`**: Shows an overview of products, like new arrivals and discounted items.
* **`shared`**: Contains code that is shared across different feature modules. It is further divided into:
    * **`domain`**: Contains shared business logic and data models.
    * **`ui`**: Includes shared UI components, such as custom text fields, buttons, and dialogs.
* **`shared_resorce`**: A dedicated module for sharing resources like fonts, images, strings, and colors across all platforms.
* **`logging`**: A simple, multi-platform logging utility for debugging purposes.

Each feature module follows a clean architecture pattern and is typically divided into three sub-modules:

* **`data`**: Responsible for data sources, repositories, and API services. It handles the "how" of data retrieval and storage.
* **`domain`**: Contains the core business logic, use cases, and repository interfaces. This layer is independent of the other layers.
* **`ui`**: The presentation layer, containing the UI screens, ViewModels, and UI-specific logic.

## 🚀 Getting Started

To get a local copy up and running, follow these simple steps.

### Prerequisites

* Android Studio
* Xcode
* Kotlin Multiplatform Mobile plugin

### Installation

1.  **Clone the repo**
    ```sh
    git clone [https://github.com/shouvick21/nutrisport2.git](https://github.com/shouvick21/nutrisport2.git)
    ```
2.  **Open the project**
    Open the project in Android Studio.
3.  **Run on Android**
    Select the `composeApp` run configuration and an Android emulator or device, then run the app.
4.  **Run on iOS**
    Open the `iosApp/iosApp.xcworkspace` file in Xcode and run the app on an iOS simulator or device.
