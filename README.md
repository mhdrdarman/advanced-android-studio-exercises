# Simple Android Calculator

![Java](https://img.shields.io/badge/Java-Android-orange)
![XML](https://img.shields.io/badge/UI-XML-blue)
![Status](https://img.shields.io/badge/Status-Source%20only-lightgrey)

A basic native Android calculator exercise using Java and XML, following the examples in *Advanced Android Studio 2023 with Java* by Dr. Ahmad Rahimi.

## Features

- Two integer inputs
- Addition, subtraction, multiplication and integer division
- Result display using TextView
- Button click handling using Java listeners

## Source files

| File | Purpose |
| --- | --- |
| [MainActivity.java](app/src/main/java/com/example/myfirstcalculator/MainActivity.java) | Arithmetic operations and click listeners |
| [activity_main.xml](app/src/main/res/layout/activity_main.xml) | Calculator interface |

## Book reference

- **Original title:** آموزش پیشرفته اندروید استودیو ۲۰۲۳ با زبان برنامه‌نویسی جاوا
- **Author:** Dr. Ahmad Rahimi
- **Printed pages:** 114–119
- **PDF pages:** 110–115
- **Exercise:** My First Calculator

## Usage

This repository contains source files only, not a complete Gradle project. To experiment with the code, create a Java-based Empty Views Activity project in Android Studio and copy the source files into the corresponding locations. Match the Java package to your project's namespace.

The original example uses integer arithmetic and does not handle empty inputs or division by zero. No build or runtime tests have been performed.

## License and attribution

This exercise follows a published book. No open-source license for its source material has been verified. See [NOTICE.md](NOTICE.md) for attribution and rights information.
