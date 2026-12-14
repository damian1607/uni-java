# Test List

All scenarios are automated in `ConversionStrategyTest`.

## Celsius → Fahrenheit (`CelsiusToFahrenheitStrategy`)
1. Freezing point: 0 → 32
2. Both scales meet: -40 → -40

## Fahrenheit → Celsius (`FahrenheitToCelsiusStrategy`)
3. Freezing point: 32 → 0
4. Boiling point: 212 → 100

## Kilometer → Mile (`KilometerToMileStrategy`)
5. Exactly one mile: 1.609344 → 1
6. Zero stays zero: 0 → 0

## Mile → Kilometer (`MileToKilometerStrategy`)
7. Exactly one mile: 1 → 1.609344
8. Zero stays zero: 0 → 0
