class Converter(
    var initialValue: Double = 0.0,
    var initialUnit: MeasureUnit = MeasureUnit.Meter,
    var finalUnit: MeasureUnit = MeasureUnit.Meter
) {


    fun calculate() : Double{
        return initialUnit.convertTo(initialValue, finalUnit)
    }
}