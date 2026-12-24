FREE PALESTINE 🇮🇷🇵🇸 پاینده ایران

GO VEGAN 🌱

==================================

From the mighty people of Iran to the enduring people of Iran to view examples:

https://platexample.ir/plates/iran?language=typescript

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

### Install (TypeScript)

```sh
npm install plate_core iran_plate
```

### Use

```ts
import { parsePlate } from 'plate_core';
import { renderPlateSvg } from 'plate_core/render';
import country from 'iran_plate';

const type = country.types[0]!; // the common plate; `country.types` lists them all
const plate = parsePlate(type.spec, textAsTyped, type);
if (plate.isValid) save(plate.values);

const svg = renderPlateSvg({ ...type, values: plate.values });
```

See [plate_core](https://www.npmjs.com/package/plate_core) for the input field (`PlateInput`) and the rest of the API.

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

- Specs: `country.specs`, by id.
- Themes: `country.themes`.
- Validators: `country.validators` (none).

## License

See [LICENSE](https://github.com/ArAd1Beyranvand/iran-plate/blob/main/LICENSE).

<!-- local:start -->

<div dir="rtl" lang="fa">

## پلاک خودرو ایران

در این صفحه همه‌ی انواع پلاک را با ساختار، کد مناطق و یک نمونه‌ی زنده می‌بینید: شماره را تایپ کنید تا پلاک همان لحظه کشیده و بررسی شود. تعداد انواع پلاک: 6. نمونه: 12 ب 345 11 فیلد ورودی پلاک (ویجت ورود شماره‌ی پلاک) به‌صورت کتابخانه برای Flutter، TypeScript، Kotlin و Python در دسترس است.

[نمونه‌ی زنده](https://platexample.ir/plates/iran/typescript)

</div>

<!-- local:end -->
