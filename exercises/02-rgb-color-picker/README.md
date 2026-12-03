# 02 — RGB Color Picker with SeekBar

A simple Android exercise that combines red, green and blue values using three SeekBar controls, following *Advanced Android Studio 2023 with Java* by Dr. Ahmad Rahimi.

## Book reference

- Printed pages: 158–162
- PDF pages: 154–158

## Features

- Three independent RGB sliders, each ranging from 0 to 255
- Live color preview using a TextView
- Separate OnSeekBarChangeListener implementations for each color channel
- RGB color composition using Color.rgb()

## Source files

| File | Purpose |
| --- | --- |
| [MainActivity.java](MainActivity.java) | SeekBar listeners and RGB color updates |
| [activity_main.xml](activity_main.xml) | Color preview and slider layout |

## Notes

These are source files only. Create a Java-based Empty Views Activity project and place the files in the appropriate Java and layout directories. Match the Java package to your project's namespace.

The textbook's initial preview color (#ffb400) and zero slider values are preserved. The preview updates when a slider changes. No build or runtime tests have been performed.

See [NOTICE.md](../../NOTICE.md) for attribution and rights information.
