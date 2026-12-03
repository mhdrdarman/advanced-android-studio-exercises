# Advanced Android Studio Exercises

![Java](https://img.shields.io/badge/Language-Java-orange)
![XML](https://img.shields.io/badge/UI-XML-blue)
![Android](https://img.shields.io/badge/Platform-Android-3DDC84)
![Exercises](https://img.shields.io/badge/Exercises-4-blue)

A collection of practical Android development exercises using Java and XML, based on *Advanced Android Studio 2023 with Java* by Dr. Ahmad Rahimi.

## Book reference

| | |
| --- | --- |
| Title | Advanced Android Studio 2023 with Java |
| Original title | آموزش پیشرفته اندروید استودیو ۲۰۲۳ با زبان برنامه‌نویسی جاوا |
| Author | Dr. Ahmad Rahimi |
| Language | Persian |
| Edition referenced | 2023 |

## Exercises

| No. | Exercise | Printed pages | Topics | Source |
| --- | --- | --- | --- | --- |
| 01 | My First Calculator | 114–119 | EditText, Button, TextView, click listeners, integer arithmetic | [Exercise 01](exercises/01-simple-calculator/) |
| 02 | RGB Color Picker with SeekBar | 158–162 | SeekBar, TextView, OnSeekBarChangeListener, Color.rgb | [Exercise 02](exercises/02-rgb-color-picker/) |
| 03 | Simple Web Browser | 209–212 | WebView, WebSettings, key listeners, Internet permission | [Exercise 03](exercises/03-simple-web-browser/) |
| 04 | Whac-A-Mole Game (Multi-Screen) | 215–223 | RelativeLayout, ImageView, DisplayMetrics, Random, Timer | [Exercise 04](exercises/04-whac-a-mole/) |

Page numbers in this index refer to the printed book. Exercise-specific documentation also records the corresponding PDF pages.

## Repository structure

```text
advanced-android-studio-exercises/
├── exercises/
│   ├── 01-simple-calculator/
│   │   ├── MainActivity.java
│   │   ├── activity_main.xml
│   │   └── README.md
│   ├── 02-rgb-color-picker/
│   │   ├── MainActivity.java
│   │   ├── activity_main.xml
│   │   └── README.md
│   ├── 03-simple-web-browser/
│   │   ├── MainActivity.java
│   │   ├── activity_main.xml
│   │   ├── AndroidManifest.xml
│   │   └── README.md
│   └── 04-whac-a-mole/
│       ├── MainActivity.java
│       ├── activity_main.xml
│       └── README.md
├── .gitignore
├── NOTICE.md
└── README.md
```

## Technology

- Java
- XML layouts
- Android SDK
- AndroidX AppCompat
- Android Studio

## Usage

Each exercise has its own directory containing Java and XML source files and a short reference to the textbook.

To try an exercise, create a Java-based Empty Views Activity project in Android Studio, copy the Java and XML files to their corresponding source directories, and match the Java package to the project namespace.

This repository contains source examples only, not complete Gradle projects. Builds and runtime tests have not been performed. Examples retain the textbook's introductory implementation style and may have limitations described in their individual README files.

## Attribution and licensing

The examples are based on the referenced textbook. The original source material remains subject to its respective rights holders. No open-source license or permission for public redistribution of the textbook examples has been verified.

See [NOTICE.md](NOTICE.md) for attribution and rights information. No blanket open-source license is granted for the textbook material.
