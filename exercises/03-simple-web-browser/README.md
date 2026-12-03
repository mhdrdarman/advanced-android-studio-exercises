# 03 — Simple Web Browser

An introductory Android WebView exercise based on *Advanced Android Studio 2023 with Java* by Dr. Ahmad Rahimi.

## Book reference

- Printed pages: 209–212
- PDF pages: 205–208

## Features described in the book

- Enter a URL or search term in an EditText.
- Navigate using the GO button or Enter key.
- Display web pages inside a WebView.
- Enable JavaScript using WebSettings.
- Attempt to recognize common domain suffixes and fall back to Google search.

## Source files

| File | Purpose |
| --- | --- |
| [MainActivity.java](MainActivity.java) | Key and click listeners, URL handling and WebView configuration |
| [activity_main.xml](activity_main.xml) | Address field, GO button and WebView |
| [AndroidManifest.xml](AndroidManifest.xml) | Internet permission excerpt |

## Usage and limitations

Create a Java-based Empty Views Activity project in Android Studio. Copy the Java and layout files into the corresponding source directories, match the package to your project's namespace, and add the supplied Internet permission to the generated manifest (do not replace the entire manifest).

The textbook's URL handling is preserved, including string comparisons using `==` and fixed-length substring calls. These can misclassify domains or throw exceptions for short input. The original implementation also enables JavaScript and does not encode search queries. This is a learning example, not a production browser. No build or runtime tests have been performed.

The Java package, imports, enclosing activity class, layout root and manifest wrapper are supplied as source-file scaffolding for the book's excerpts.

See [NOTICE.md](../../NOTICE.md) for attribution and rights information.
