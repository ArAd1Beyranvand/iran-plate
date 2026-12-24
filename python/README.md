FREE PALESTINE 🇮🇷🇵🇸 پاینده ایران

GO VEGAN 🌱

==================================

From the mighty people of Iran to the enduring people of Iran to view examples:

https://platexample.ir/plates/iran?language=python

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

### Install

```sh
pip install iran_plate
```

### Use

```python
from iran_plate import iran
from plate_core import parse_plate, render_plate_svg

plate_type = iran.types[0]  # `ir.civil`; types lists every plate, the common one first
plate = parse_plate(plate_type, "۱۲ ب ۳۴۵ IR ۱۱")
plate.is_valid  # True
plate.values    # ('12', 'ب', '345', '11')
svg = render_plate_svg(plate_type, plate.values)
```

Reading free text, serving the plate's images, Pydantic and Django are covered in the
[plate_core README](https://github.com/ArAd1Beyranvand/plate-core/tree/main/python).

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

- Pick a type: another entry of `iran.types`, or a bare spec by id from `iran.specs`.
- Pick a theme: `render_plate_svg(plate_type, theme=iran.themes[name])`.

## License

See [LICENSE](https://github.com/ArAd1Beyranvand/iran-plate/blob/main/LICENSE).

<!-- local:start -->

<div dir="rtl" lang="fa">

## پلاک خودرو ایران

در این صفحه همه‌ی انواع پلاک را با ساختار، کد مناطق و یک نمونه‌ی زنده می‌بینید: شماره را تایپ کنید تا پلاک همان لحظه کشیده و بررسی شود. تعداد انواع پلاک: 6. نمونه: 12 ب 345 11 فیلد ورودی پلاک (ویجت ورود شماره‌ی پلاک) به‌صورت کتابخانه برای Flutter، TypeScript، Kotlin و Python در دسترس است.

[نمونه‌ی زنده](https://platexample.ir/plates/iran/python)

</div>

<!-- local:end -->
