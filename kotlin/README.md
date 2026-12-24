FREE PALESTINE 🇮🇷🇵🇸 پاینده ایران

GO VEGAN 🌱

==================================

From the mighty people of Iran to the enduring people of Iran to view examples:

https://platexample.ir/plates/iran?language=kotlin

# iran_plate

Iran's licence plates for the plate_core library — country panels, the Persian alphabets, and the Iranian plate specs.

## Languages

| Language | Folder | Example |
| --- | --- | --- |
| Flutter / Dart | [`flutter/`](https://github.com/ArAd1Beyranvand/iran-plate/tree/main/flutter) | [platexample](https://platexample.ir/plates/iran) |
| Kotlin | [`kotlin/`](https://github.com/ArAd1Beyranvand/iran-plate/tree/main/kotlin) | [platexample](https://platexample.ir/plates/iran?language=kotlin) |
| Python | [`python/`](https://github.com/ArAd1Beyranvand/iran-plate/tree/main/python) | [platexample](https://platexample.ir/plates/iran?language=python) |
| TypeScript | [`typescript/`](https://github.com/ArAd1Beyranvand/iran-plate/tree/main/typescript) | [platexample](https://platexample.ir/plates/iran?language=typescript) |

## Quick start

### Install (Kotlin)

```kotlin
dependencies {
    implementation("io.github.arad1beyranvand:iran_plate:0.6.1")  // brings plate_core with it
}
```

JVM 11+, JS and Wasm. The vector tests run from `plate_core/kotlin` (`./gradlew jvmTest`) with this repository checked out beside it.

### Use

```kotlin
import plates.core.input.parsePlate
import plates.countries.iran.Iran
import plates.ui.renderPlateSvg

val type = Iran.types.first()            // the common plate; `types` lists them all
val svg = renderPlateSvg(type)             // its sample plate, as a standalone <svg>
val plate = parsePlate(type, "…")          // plate.isValid, plate.values, plate.reason
```

Reading, drawing, Compose and serialization are covered in the plate_core Kotlin README.

## Specs

The specs are the same in every language (they come from shared data).

- `ir.civil`
- `ir.protocol`
- `ir.historic`
- `ir.motorcycle`

## Themes

- `IranThemes.blackOnWhite`
- `IranThemes.blackOnYellow`
- `IranThemes.whiteOnRed`
- `IranThemes.whiteOnGreen`
- `IranThemes.blackOnTan`
- `IranThemes.whiteOnForcesBlue`
- `IranThemes.blackOnCyan`
- `IranThemes.whiteOnBrown`
- `IranThemes.motorcycle`

## Change it

- Specs: `Iran.specs`, by id.
- Themes: `Iran.themes`.
- Validators: `Iran.validators` (none).

## License

See [LICENSE](https://github.com/ArAd1Beyranvand/iran-plate/blob/main/LICENSE).

<!-- local:start -->

<div dir="rtl" lang="fa">

## پلاک خودرو ایران

در این صفحه همه‌ی انواع پلاک را با ساختار، کد مناطق و یک نمونه‌ی زنده می‌بینید: شماره را تایپ کنید تا پلاک همان لحظه کشیده و بررسی شود. تعداد انواع پلاک: 6. نمونه: 12 ب 345 11 فیلد ورودی پلاک (ویجت ورود شماره‌ی پلاک) به‌صورت کتابخانه برای Flutter، TypeScript، Kotlin و Python در دسترس است.

[نمونه‌ی زنده](https://platexample.ir/plates/iran/kotlin)

</div>

<!-- local:end -->
