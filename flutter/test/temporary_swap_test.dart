import 'package:flutter/material.dart';
import 'package:flutter_test/flutter_test.dart';
import 'package:iran_plate/iran_plate.dart';
import 'package:plate_core/plate_core.dart';

void main() {
  test('گ turns the civil plate into the temporary one and back', () {
    final c = PlateController(spec: IranPlates.civil)
      ..setGroup('district', '12')
      ..setGroup('serial', '345')
      ..setGroup('province', '11');
    c.setGroup('letter', 'گ');
    expect(c.spec, IranPlates.temporary);
    expect(c.values.take(4), ['12', 'گ', '345', '11']);
    c.setGroup('year', '96');
    c.setGroup('letter', 'ب');
    expect(c.spec, IranPlates.civil);
    expect(c.values, ['12', 'ب', '345', '11']);
  });

  testWidgets('the canvas follows the swap', (tester) async {
    final c = PlateController(spec: IranPlates.civil);
    await tester.pumpWidget(
      MaterialApp(
        home: PlateCanvas(
          spec: c.spec,
          controller: c,
          animation: PlateAnimationController(),
          specTransition: const PlateSpecTransition(keepIdentical: true),
          onChooseCharacter: (_) async => null,
        ),
      ),
    );
    c.setGroup('letter', 'گ');
    await tester.pumpAndSettle();
    expect(c.spec, IranPlates.temporary);
    expect(tester.takeException(), isNull);
  });
}
