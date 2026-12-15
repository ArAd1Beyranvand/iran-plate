import { PlateCheck, RuledPlateValidator } from 'plate_core';

/** Judges a temporary plate's expiry: year 00-99 over month 1-12. Quiet on
 * plates without a month. Reports, never bars a keystroke. */
export class IranTemporaryValidator extends RuledPlateValidator {
  readonly checks = [
    new PlateCheck('year', '[0-9]{2}', 'The year is 2 digits, 00 to 99.'),
    new PlateCheck('month', '0?[1-9]|1[0-2]', 'The month is 1 to 12.'),
  ];

  override get gateGroup(): string {
    return 'month';
  }
}
