# AGENTS.md - VerificationCodeView Project Guidelines

## Project Overview

This is an Android custom view library written in **Kotlin** that renders a verification code (captcha) with customizable interference lines and circles.

**Updated for 2024:**
- **Kotlin 1.9.10** (全面迁移至 Kotlin)
- Android SDK 34 (Android 14)
- AndroidX support
- Android Gradle Plugin 7.4.2
- Gradle 7.6.3

### Project Structure
- `library/`: The custom VerificationCodeView component (Kotlin)
- `app/`: Demo application (Kotlin)

### System Requirements
- **minSdk**: 21 (Android 5.0)
- **compileSdk**: 34 (Android 14)
- **targetSdk**: 34
- **Kotlin**: 1.9.10
- **Java**: 8 or higher
- **Gradle**: 7.6.3

## Build Commands

### Build the project
```bash
./gradlew assembleDebug
./gradlew assembleRelease
```

### Clean build
```bash
./gradlew clean
```

### Run all tests
```bash
./gradlew test
```

### Run a single unit test
```bash
./gradlew test --tests "com.zhangym.verificationcodeview.ExampleUnitTest"
```

### Run instrumented tests (on device/emulator)
```bash
./gradlew connectedAndroidTest
```

### Build specific module
```bash
./gradlew :library:assembleDebug
./gradlew :app:assembleDebug
```

## Code Style Guidelines

### Language
- **Kotlin** (项目已全面迁移至 Kotlin，但仍兼容 Java)

### Naming Conventions
- **Classes**: PascalCase (e.g., `VerificationCodeView`)
- **Methods**: camelCase (e.g., `setVerificationText`)
- **Properties**: camelCase (e.g., `verificationText`, `textColor`)
  - Kotlin 中避免使用匈牙利命名法，直接使用描述性名称
- **Private member variables**: 使用 `_` 前缀或不加前缀 (e.g., `_paint`, `random`)
- **Constants**: UPPER_SNAKE_CASE
- **Packages**: lowercase, reversed domain (e.g., `com.zhangym.customview`)

### Kotlin 特性使用
- 优先使用 **属性 (Properties)** 替代 getter/setter 方法
- 使用 **数据类 (Data Classes)** 存储数据
- 使用 **空安全 (Null Safety)** 操作符：`?.`, `?:`, `!!` 等
- 使用 **扩展函数 (Extension Functions)** 增强功能
- 使用 **默认参数值** 替代方法重载
- 使用 **命名参数** 提高代码可读性

### Import Organization
Standard order:
1. `android.*` imports
2. `kotlin.*` imports
3. `java.*` imports
4. Third-party imports
5. Project imports

### Formatting
- 4-space indentation (no tabs)
- Line length: 100 characters max
- Opening brace on same line (Kotlin style)
- One blank line between methods
- Use `when` expressions instead of multiple `if-else`

### Comments
- Use Chinese comments (项目使用中文注释)
- KDoc-style for public APIs: `/** ... */`
- Inline comments for complex logic: `// ...`
- Comments should explain "why", not "what"

### Error Handling
- Use `IllegalArgumentException` for invalid parameters
- Validate inputs at method entry points
- Use `require()` 和 `check()` 函数进行参数验证
- Always call `array.recycle()` after using TypedArray
- Use `try-finally` or `use` for resource management

### Android Custom View Patterns
- Always implement `onMeasure()` for proper sizing
- Call `invalidate()` after changing visual properties
- Call `requestLayout()` when dimensions change
- Support both XML and programmatic initialization
- Use `@JvmOverloads` for constructor overloading

### Resources
- Custom attributes in `res/values/attrs.xml`
- Follow Android naming conventions for resources

### Testing
- Unit tests go in `src/test/java/`
- Instrumented tests go in `src/androidTest/java/`
- Test class naming: `*Test.kt`
- Test method naming: `methodName_isCorrect()` or `testMethodName()`
- Use JUnit 4 annotations: `@Test`, `@Before`, `@After`

## Known Issues / Technical Debt
- Limited test coverage
- Documentation could be improved with more examples
- Could add more customization options for the captcha
