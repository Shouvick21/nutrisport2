# NutriSport2 E-Commerce App

NutriSport2 is a modern, multi-platform e-commerce application for Android and iOS, built with Kotlin Multiplatform and Compose Multiplatform. It provides a seamless user experience for browsing and purchasing nutritional supplements and sports products, all from a single, shared codebase.

![NutriSport2 App Screenshot](./composeApp/src/androidMain/res/drawable/homeScreen.png)

## 🌟 About The Project

This project demonstrates a clean, scalable, multi-module architecture for building KMP applications. It showcases a feature-rich e-commerce experience, including user authentication, product browsing, a shopping cart, and an admin panel for product management. The app is designed to be maintainable and testable, with a strong emphasis on shared code and a consistent user interface across platforms.

## ✨ Features

* **Cross-Platform:** Single codebase for both Android and iOS, powered by Kotlin Multiplatform.
* **Declarative UI:** A beautiful and responsive user interface built entirely with Compose Multiplatform.
* **User Authentication**: Secure sign-in functionality using Firebase Authentication with Google Sign-In.
* **Product Catalog**: Browse products by category, view detailed product information, and search for specific items.
* **Shopping Cart**: Add products to the cart, adjust quantities, and proceed to checkout.
* **User Profile**: View and update user profile information, including shipping details.
* **Admin Panel**: A dedicated section for administrators to manage products (create, update, delete).

## 🛠️ Tech Stack

This project is built with a modern tech stack, focused on best practices for Kotlin Multiplatform development:

* **UI**: [Compose Multiplatform](https://github.com/JetBrains/compose-multiplatform)
* **Shared Business Logic**: [Kotlin Multiplatform](https://kotlinlang.org/docs/multiplatform.html)
* **Architecture**: Clean Architecture with a multi-module approach (feature per module).
* **Dependency Injection**: [Koin](https://insert-koin.io/)
* **Networking**: [Ktor Client](https://ktor.io/docs/client-overview.html)
* **Backend & Authentication**: [Firebase (Authentication, Realtime Database, Storage)](https://firebase.google.com/)
* **Asynchronous Programming**: Kotlin Coroutines & Flow
* **Image Loading**: [Coil](https://coil-kt.github.io/coil/)
* **Serialization**: [Kotlinx Serialization](https://github.com/Kotlin/kotlinx.serialization)
* **Navigation**: [Compose Multiplatform Navigation](https://developer.android.com/jetpack/compose/navigation)

## Signup Page

Users can easily sign in using their Google account, powered by Firebase Authentication for a secure and seamless experience.

![Signup Page](./screenshots/signup.png)

## Shopping Experience

The main interface is designed to be clean, intuitive, and engaging, allowing users to effortlessly browse products, manage their cart, and explore different categories.

### Key Features

* **Dynamic Home Screen**: Features new and discounted products to attract users.
* **Product Details**: Provides comprehensive information about each product, including descriptions, weight, and flavors.
* **Category Browsing**: Users can filter products by categories like Protein, Creatine, and more.
* **Admin Functionality**: Admins have access to a special panel to add, edit, or remove products from the catalog.

![Shopping Page](./screenshots/shopping_page.png)

## 🚀 How to Run the Project

* **Clone the repository.**
    ```sh
    git clone [https://github.com/shouvick21/nutrisport2.git](https://github.com/shouvick21/nutrisport2.git)
    ```
* **Open in Android Studio.**
* **Set up Firebase:**
    * Create a new Firebase project.
    * Add an Android app and an iOS app to your Firebase project.
    * Download `google-services.json` for Android and place it in the `composeApp/` directory.
    * Download `GoogleService-Info.plist` for iOS and place it in the `iosApp/iosApp/` directory.
    * Enable Google Sign-In in the Firebase Authentication providers.
    * Set up Firebase Realtime Database and Firebase Storage.
* **Run on Android:**
    * Select the `composeApp` run configuration.
    * Choose an Android emulator or a physical device.
    * Click the 'Run' button.
* **Run on iOS:**
    * Open the `iosApp/iosApp.xcworkspace` file in Xcode.
    * Select an iOS simulator or a physical device.
    * Click the 'Run' button.

## 🏗️ Project Directory Structure

The project is organized into a multi-module architecture to promote separation of concerns and scalability.

```plaintext
root/
│
├── composeApp/            # Main application module (Android & iOS entry points)
│
├── core_di/               # Koin Dependency Injection setup
├── core_network/          # Ktor client and networking logic
├── logging/               # Multi-platform logging utility
├── shared_resorce/        # Shared resources (fonts, images, strings)
│
├── shared/
│   ├── data/
│   ├── domain/
│   └── ui/                # Shared UI components
│
└── feature/
    ├── auth/              # Authentication feature
    │   ├── data/
    │   ├── domain/
    │   └── ui/
    ├── home/              # Home screen feature
    │   ├── data/
    │   ├── domain/
    │   └── ui/
    ├── profile/           # User profile feature
    │   ├── data/
    │   ├── domain/
    │   └── ui/
    ├── cart/              # Shopping cart feature
    │   ├── data/
    │   ├── domain/
    │   └── ui/
    ├── adminpanel/        # Admin panel feature
    │   ├── data/
    │   ├── domain/
    │   └── ui/
    ├── manageproduct/     # Product management feature
    │   ├── data/
    │   ├── domain/
    │   └── ui/
    ├── product_details/   # Product details screen feature
    │   ├── data/
    │   ├── domain/
    │   └── ui/
    └── product_overview/  # Product overview feature
        ├── data/
        ├── domain/
        └── ui/
