# VerificationCodeView - Android 验证码控件

## ⚠️ 更新说明

本项目已全面迁移至 **Kotlin** 语言，并适配最新 Android SDK 34 (Android 14)，支持 AndroidX。

### 版本要求
- **minSdk**: 21 (Android 5.0)
- **compileSdk**: 34 (Android 14)
- **targetSdk**: 34
- **Kotlin**: 1.9.10
- **Java**: 8 或更高版本
- **Gradle**: 7.6.3
- **Android Gradle Plugin**: 7.4.2

## 一、添加依赖

### 方式一：Maven Central（推荐）

在项目的根目录 `build.gradle` 里的 `plugins` 下添加：

```groovy
plugins {
    id 'com.android.application' version '7.4.2' apply false
    id 'com.android.library' version '7.4.2' apply false
    id 'org.jetbrains.kotlin.android' version '1.9.10' apply false
}
```

在 `app` 目录的 `build.gradle` 下添加依赖：

```groovy
plugins {
    id 'com.android.application'
    id 'org.jetbrains.kotlin.android'
}

dependencies {
    implementation 'com.zhangym:verificationcodeview:3.0.0'
}
```

### 方式二：本地依赖

将 `library` 模块作为子模块导入你的项目：

```groovy
dependencies {
    implementation project(':library')
}
```

### 方式三：直接使用源码

下载项目，将 `library/src/main/java/com/zhangym/customview/VerificationCodeView.kt` 和 `res/values/attrs.xml` 文件拷贝进你的项目。

## 二、布局集成

在布局中集成，注意需要在布局的根节点添加命名空间：

```xml
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent">

    <com.zhangym.customview.VerificationCodeView
        android:id="@+id/verificationCodeView"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:layout_centerInParent="true"
        android:padding="20dp"
        app:interferenceCirclesCount="40"
        app:interferenceCirclesRadius="5"
        app:interferenceLinesCount="10"
        app:isShowInterferenceCircles="true"
        app:isShowInterferenceLines="true"
        app:isTextBold="true"
        app:textSize="50sp"
        app:textSkewX="0"
        app:verificationText="9D27" />
</LinearLayout>
```

## 三、可用属性

| 属性名 | 类型 | 说明 | 默认值 |
|--------|------|------|--------|
| `verificationText` | string | 验证码文本 | - |
| `textColor` | color | 验证码文本颜色 | #000000（黑色） |
| `textSize` | dimension | 验证码文本尺寸 | 16sp |
| `isUnderLine` | boolean | 是否显示下划线 | false |
| `isTextBold` | boolean | 字体是否为粗体 | false |
| `textSkewX` | float | 文本倾斜度（正数左斜，负数右斜） | 0 |
| `strokeWidth` | float | 文字描边宽度 | 0 |
| `isShowInterferenceLines` | boolean | 是否显示干扰线条 | true |
| `interferenceLinesCount` | integer | 干扰线条数量 | 10 |
| `interferenceLinesColor` | color | 干扰线条颜色（不设置则随机） | 随机 |
| `interferenceLinesWidth` | float | 干扰线条宽度 | 3 |
| `isShowInterferenceCircles` | boolean | 是否显示干扰圆点 | true |
| `interferenceCirclesCount` | integer | 干扰圆点数量 | 100 |
| `interferenceCirclesColor` | color | 干扰圆点颜色（不设置则随机） | 随机 |
| `interferenceCirclesRadius` | float | 干扰圆点半径 | 5 |
| `verificationCodeBackground` | color | 验证码背景色 | #808080（灰色） |

## 四、方法说明

### 设置方法

| 方法 | 说明 |
|------|------|
| `verificationText` | 设置验证码文本内容（Kotlin属性） |
| `textColor` | 设置文本颜色（Kotlin属性） |
| `textSize` | 设置文本大小（Kotlin属性） |
| `isTextBold` | 设置文本是否加粗（Kotlin属性） |
| `isUnderLine` | 设置是否显示下划线（Kotlin属性） |
| `textSkewX` | 设置文本倾斜度（Kotlin属性） |
| `strokeWidth` | 设置文字描边宽度（Kotlin属性） |
| `isShowInterferenceLines` | 设置是否显示干扰线条（Kotlin属性） |
| `interferenceLinesCount` | 设置干扰线条数量（Kotlin属性） |
| `setInterferenceLinesColor(color)` | 设置干扰线条颜色（设置后不再随机） |
| `interferenceLinesWidth` | 设置干扰线条宽度（Kotlin属性） |
| `isLineColorRandom` | 设置线条颜色是否随机（Kotlin属性） |
| `isShowInterferenceCircles` | 设置是否显示干扰圆点（Kotlin属性） |
| `interferenceCirclesCount` | 设置干扰圆点数量（Kotlin属性） |
| `setInterferenceCirclesColor(color)` | 设置干扰圆点颜色（设置后不再随机） |
| `interferenceCirclesRadius` | 设置干扰圆点半径（Kotlin属性） |
| `isCircleColorRandom` | 设置圆点颜色是否随机（Kotlin属性） |
| `verificationCodeBackground` | 设置验证码背景色（Kotlin属性） |

### 获取方法

| 方法 | 说明 |
|------|------|
| `verificationText` | 获取当前验证码文本（Kotlin属性） |
| `isShowInterferenceLines` | 是否显示干扰线条（Kotlin属性） |
| `isShowInterferenceCircles` | 是否显示干扰圆点（Kotlin属性） |
| `isTextBold` | 文本是否为粗体（Kotlin属性） |
| `isUnderLine` | 是否显示下划线（Kotlin属性） |
| `isLineColorRandom` | 线条颜色是否随机（Kotlin属性） |
| `isCircleColorRandom` | 圆点颜色是否随机（Kotlin属性） |
| `interferenceLinesCount` | 获取干扰线条数量（Kotlin属性） |
| `interferenceLinesWidth` | 获取干扰线条宽度（Kotlin属性） |
| `interferenceCirclesCount` | 获取干扰圆点数量（Kotlin属性） |
| `interferenceCirclesRadius` | 获取干扰圆点半径（Kotlin属性） |
| `textColor` | 获取文本颜色（Kotlin属性） |
| `textSize` | 获取文本大小（Kotlin属性） |
| `textSkewX` | 获取文本倾斜度（Kotlin属性） |
| `strokeWidth` | 获取文字描边宽度（Kotlin属性） |
| `verificationCodeBackground` | 获取背景色（Kotlin属性） |

## 五、Kotlin 代码示例

```kotlin
import com.zhangym.customview.VerificationCodeView

class MainActivity : AppCompatActivity() {
    private lateinit var mCodeView: VerificationCodeView
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        
        mCodeView = findViewById(R.id.verificationCodeView)
        
        // 设置验证码文本
        mCodeView.verificationText = "ABCD"
        
        // 设置文本样式
        mCodeView.textColor = Color.BLUE
        mCodeView.isTextBold = true
        mCodeView.textSize = 40
        mCodeView.textSkewX = 0.3f  // 左倾斜
        
        // 设置干扰效果
        mCodeView.interferenceLinesCount = 15
        mCodeView.interferenceCirclesCount = 150
        mCodeView.isCircleColorRandom = true
        mCodeView.isLineColorRandom = true
        
        // 点击刷新验证码
        mCodeView.setOnClickListener {
            val code = buildString {
                repeat(4) {
                    append((0..9).random())
                }
            }
            mCodeView.verificationText = code
        }
    }
}
```

## 六、Java 兼容使用

虽然本项目已迁移到 Kotlin，但仍可以在 Java 项目中使用：

```java
import com.zhangym.customview.VerificationCodeView;

public class MainActivity extends AppCompatActivity {
    private VerificationCodeView mCodeView;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        
        mCodeView = findViewById(R.id.verificationCodeView);
        
        // 设置验证码文本
        mCodeView.setVerificationText("ABCD");
        
        // 设置文本样式
        mCodeView.setTextColor(Color.BLUE);
        mCodeView.setTextBold(true);
        mCodeView.setTextSize(40);
        mCodeView.setTextSkewX(0.3f);
        
        // 设置干扰效果
        mCodeView.setInterferenceLinesCount(15);
        mCodeView.setInterferenceCirclesCount(150);
        mCodeView.setCircleColorRandom(true);
        mCodeView.setLineColorRandom(true);
    }
}
```

## 七、效果图

![效果图](https://ww1.sinaimg.cn/large/006y8lValy1fbxzq88636g309t0injss.gif)

## 八、兼容性

- **Android 5.0 (API 21)** 及以上版本
- 完全支持 AndroidX
- 支持深色模式
- 支持 RTL 布局（从右到左）
- 兼容 Java 和 Kotlin

## 九、历史版本

### v3.0.0 (2024)
- **全面迁移至 Kotlin 语言**
- 使用 Kotlin 属性替代 getter/setter 方法
- 优化代码结构，更加简洁
- 保留 Java 兼容性

### v2.0.0 (2024)
- 适配 Android SDK 34 (Android 14)
- 迁移到 AndroidX
- 升级 Gradle 到 7.6.3
- 更新所有依赖到最新稳定版本

### v1.0.0
- 初始版本
- 支持 SDK 25
- Java 语言编写

## 十、联系方式

- **GitHub**: https://github.com/yongming9011/VerificationCodeView
- **Gmail**: yongming9011@gmail.com

## 十一、许可证

```
Copyright 2017-2024 Zhang Yongming

Licensed under the Apache License, Version 2.0 (the "License");
you may not use this file except in compliance with the License.
You may obtain a copy of the License at

    http://www.apache.org/licenses/LICENSE-2.0

Unless required by applicable law or agreed to in writing, software
distributed under the License is distributed on an "AS IS" BASIS,
WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
See the License for the specific language governing permissions and
limitations under the License.
```
