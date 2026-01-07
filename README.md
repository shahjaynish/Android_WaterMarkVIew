### Android WaterMarkView Library
[![Kotlin](https://img.shields.io/badge/Kotlin-1.9-blue?logo=kotlin&logoColor=white)](https://kotlinlang.org/)
[![License: MIT](https://img.shields.io/badge/License-MIT-green)](LICENSE)
[![API](https://img.shields.io/badge/API-24%2B-orange)](#)
---

A lightweight, customizable Android Kotlin library for adding text or image watermarks to any screen — including PDF-style repeated watermarks.

Built for:

- Documents
- Banking apps
- Confidential screens
- Screenshot protection
- Branding overlays

---

### Features

- Text watermark
- Image watermark
- PDF-style repeating watermark pattern
- Auto-centering & auto-scaling
- Rotation support
- Opacity control
- Lightweight & dependency-free
- Works on all screen sizes

---

### Preview

 <img src="assets/image.jpg" height="360" />

---

## Installation (JitPack)

### 1️⃣ Add JitPack to your **root `settings.gradle` or `build.gradle`**

```gradle
dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
        maven { url 'https://jitpack.io' }
    }
}
```

### Add Dependency
```
	dependencies {
	        implementation 'com.github.Excelsior-Technologies-Community:Android_WaterMarkVIew:1.0.0'
	}
```

---

### Basic Usage

Text Watermark (Single)
```xml
<com.ext.watermarkview.WaterMarkView
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    app:wm_text="CONFIDENTIAL"
    app:wm_textSize="22sp"
    app:wm_rotation="-30"
    app:wm_opacity="70"/>
```

Image Watermark (Single)
```xml
<com.ext.watermarkview.WaterMarkView
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    app:wm_image="@drawable/watermark_logo"
    app:wm_imageScale="0.5"
    app:wm_rotation="-30"
    app:wm_opacity="70"/>
```

**Repeating Watermark (PDF-Style)**

Text Repeat
```xml
<com.ext.watermarkview.WaterMarkView
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    app:wm_text="DO NOT SHARE"
    app:wm_repeat="true"
    app:wm_spacing="180dp"
    app:wm_rotation="-45"
    app:wm_opacity="60"/>
```

Image Repeat
```xml
<com.ext.watermarkview.WaterMarkView
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    app:wm_image="@drawable/watermark_logo"
    app:wm_repeat="true"
    app:wm_spacing="220dp"
    app:wm_imageScale="0.4"
    app:wm_rotation="-45"
    app:wm_opacity="70"/>
```

Runtime (Kt)
```kotlin
watermarkView.setWatermarkText("CONFIDENTIAL")
watermarkView.setRepeat(true)
```

**Recommended Layout**

Use FrameLayout for overlay:
```xml
<FrameLayout
    android:layout_width="match_parent"
    android:layout_height="match_parent">

    <!-- App content -->

    <com.ext.watermarkview.WaterMarkView
        android:layout_width="match_parent"
        android:layout_height="match_parent"/>
</FrameLayout>
```

---

### XML Attributes

| Attribute        | Type              | Description                  |
|------------------|-------------------|------------------------------|
| `wm_text`        | string            | Watermark text               |
| `wm_textColor`   | color             | Text color                   |
| `wm_textSize`    | dimension         | Text size                    |
| `wm_image`       | reference         | Image watermark              |
| `wm_imageScale`  | float             | Image scale factor           |
| `wm_rotation`    | float             | Rotation angle               |
| `wm_opacity`     | integer (0–255)   | Transparency                 |
| `wm_repeat`      | boolean           | Enable repeating pattern     |
| `wm_spacing`     | dimension         | Space between watermarks     |

---

### License

```
MIT License

Copyright (c) 2025 Excelsior Technologies 

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all
copies or substantial portions of the Software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
SOFTWARE.
```
