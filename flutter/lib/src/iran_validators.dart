import 'package:plate_core/plate_core.dart';

/// Judges the expiry date of a temporary-passage plate: a two-digit year
/// (00–99) over a month of 1–12. Quiet on any other plate, which has no month.
/// Reports, never bars a keystroke.
class IranTemporaryValidator extends RuledPlateValidator {
  const IranTemporaryValidator() : super('month');

  @override
  List<PlateCheck> get checks => const <PlateCheck>[
    PlateCheck('year', r'[0-9]{2}', 'The year is 2 digits, 00 to 99.'),
    PlateCheck('month', r'0?[1-9]|1[0-2]', 'The month is 1 to 12.'),
  ];
}
