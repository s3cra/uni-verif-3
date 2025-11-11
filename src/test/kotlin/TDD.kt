import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.FieldSource
import org.junit.jupiter.params.provider.MethodSources
import org.junit.jupiter.params.provider.ValueSource
import kotlin.test.Test
import kotlin.test.assertEquals

data class ConversionTestCase(
    val value: Double,
    val from: MeasureUnit,
    val to: MeasureUnit,
    val expected: Double
)

class TDD {
    companion object{
        val meterTestCases = listOf(
            ConversionTestCase(1.0, MeasureUnit.Meter, MeasureUnit.Kilometer, 0.001),
            ConversionTestCase(1.0, MeasureUnit.Meter, MeasureUnit.Millimeter, 1000.0),
            ConversionTestCase(1.0, MeasureUnit.Meter, MeasureUnit.Centimeter, 100.0),
            ConversionTestCase(1.0, MeasureUnit.Meter, MeasureUnit.Mile, 0.000621371),
            ConversionTestCase(1.0, MeasureUnit.Meter, MeasureUnit.Inch, 39.3701),
            ConversionTestCase(1.0, MeasureUnit.Meter, MeasureUnit.Foot, 3.28084))

        val kilometerTestCases = listOf(
            ConversionTestCase(1.0, MeasureUnit.Kilometer, MeasureUnit.Meter, 1000.0),
            ConversionTestCase(1.0, MeasureUnit.Kilometer, MeasureUnit.Millimeter, 1_000_000.0),
            ConversionTestCase(1.0, MeasureUnit.Kilometer, MeasureUnit.Centimeter, 100_000.0),
            ConversionTestCase(1.0, MeasureUnit.Kilometer, MeasureUnit.Mile, 0.621371),
            ConversionTestCase(1.0, MeasureUnit.Kilometer, MeasureUnit.Inch, 39_370.1),
            ConversionTestCase(1.0, MeasureUnit.Kilometer, MeasureUnit.Foot, 3280.84))

        val millimeterTestCases = listOf(
            ConversionTestCase(1.0, MeasureUnit.Millimeter, MeasureUnit.Meter, 0.001),
            ConversionTestCase(1.0, MeasureUnit.Millimeter, MeasureUnit.Kilometer, 0.000001),
            ConversionTestCase(1.0, MeasureUnit.Millimeter, MeasureUnit.Centimeter, 0.1),
            ConversionTestCase(1.0, MeasureUnit.Millimeter, MeasureUnit.Mile, 6.2137e-7),
            ConversionTestCase(1.0, MeasureUnit.Millimeter, MeasureUnit.Inch, 0.0393701),
            ConversionTestCase(1.0, MeasureUnit.Millimeter, MeasureUnit.Foot, 0.00328084))

        val centimeterTestCases = listOf(
            ConversionTestCase(1.0, MeasureUnit.Centimeter, MeasureUnit.Meter, 0.01),
            ConversionTestCase(1.0, MeasureUnit.Centimeter, MeasureUnit.Kilometer, 0.00001),
            ConversionTestCase(1.0, MeasureUnit.Centimeter, MeasureUnit.Millimeter, 10.0),
            ConversionTestCase(1.0, MeasureUnit.Centimeter, MeasureUnit.Mile, 6.2137e-6),
            ConversionTestCase(1.0, MeasureUnit.Centimeter, MeasureUnit.Inch, 0.393701),
            ConversionTestCase(1.0, MeasureUnit.Centimeter, MeasureUnit.Foot, 0.0328084))

        val mileTestCases = listOf(
            ConversionTestCase(1.0, MeasureUnit.Mile, MeasureUnit.Meter, 1609.34),
            ConversionTestCase(1.0, MeasureUnit.Mile, MeasureUnit.Kilometer, 1.60934),
            ConversionTestCase(1.0, MeasureUnit.Mile, MeasureUnit.Millimeter, 1_609_340.0),
            ConversionTestCase(1.0, MeasureUnit.Mile, MeasureUnit.Centimeter, 160_934.0),
            ConversionTestCase(1.0, MeasureUnit.Mile, MeasureUnit.Inch, 63_360.0),
            ConversionTestCase(1.0, MeasureUnit.Mile, MeasureUnit.Foot, 5280.0))

        val inchTestCases = listOf(
            ConversionTestCase(1.0, MeasureUnit.Inch, MeasureUnit.Meter, 0.0254),
            ConversionTestCase(1.0, MeasureUnit.Inch, MeasureUnit.Kilometer, 0.0000254),
            ConversionTestCase(1.0, MeasureUnit.Inch, MeasureUnit.Millimeter, 25.4),
            ConversionTestCase(1.0, MeasureUnit.Inch, MeasureUnit.Centimeter, 2.54),
            ConversionTestCase(1.0, MeasureUnit.Inch, MeasureUnit.Mile, 1.5783e-5),
            ConversionTestCase(1.0, MeasureUnit.Inch, MeasureUnit.Foot, 0.0833333))

        val footTestCases = listOf(
            ConversionTestCase(1.0, MeasureUnit.Foot, MeasureUnit.Meter, 0.3048),
            ConversionTestCase(1.0, MeasureUnit.Foot, MeasureUnit.Kilometer, 0.0003048),
            ConversionTestCase(1.0, MeasureUnit.Foot, MeasureUnit.Millimeter, 304.8),
            ConversionTestCase(1.0, MeasureUnit.Foot, MeasureUnit.Centimeter, 30.48),
            ConversionTestCase(1.0, MeasureUnit.Foot, MeasureUnit.Mile, 0.000189394),
            ConversionTestCase(1.0, MeasureUnit.Foot, MeasureUnit.Inch, 12.0))

    }

    @Test
    fun `celcius-fahrenheit`(){
        assertEquals(
            212.0,
            Converter(
            100.0,
            MeasureUnit.Celsius,
            MeasureUnit.Fahrenheit
        ).calculate()
        )
        assertEquals(
            100.0,
            Converter(
                212.0,
                MeasureUnit.Fahrenheit,
                MeasureUnit.Celsius
            ).calculate()
        )
    }

    @ParameterizedTest
    @FieldSource("meterTestCases")
    fun meter(case: ConversionTestCase){
        assertEquals(
            case.expected,
            Converter(
                case.value,
                case.from,
                case.to
            ).calculate()
        )
    }
    @ParameterizedTest
    @FieldSource("kilometerTestCases")
    fun kilometer(case: ConversionTestCase){
        assertEquals(
            case.expected,
            Converter(
                case.value,
                case.from,
                case.to
            ).calculate()
        )
    }
    @ParameterizedTest
    @FieldSource("millimeterTestCases")
    fun millimeter(case: ConversionTestCase){
        assertEquals(
            case.expected,
            Converter(
                case.value,
                case.from,
                case.to
            ).calculate()
        )
    }
    @ParameterizedTest
    @FieldSource("centimeterTestCases")
    fun centimeter(case: ConversionTestCase){
        assertEquals(
            case.expected,
            Converter(
                case.value,
                case.from,
                case.to
            ).calculate()
        )
    }
    @ParameterizedTest
    @FieldSource("mileTestCases")
    fun mile(case: ConversionTestCase){
        assertEquals(
            case.expected,
            Converter(
                case.value,
                case.from,
                case.to
            ).calculate()
        )
    }
    @ParameterizedTest
    @FieldSource("inchTestCases")
    fun inch(case: ConversionTestCase){
        assertEquals(
            case.expected,
            Converter(
                case.value,
                case.from,
                case.to
            ).calculate()
        )
    }
    @ParameterizedTest
    @FieldSource("footTestCases")
    fun foot(case: ConversionTestCase){
        assertEquals(
            case.expected,
            Converter(
                case.value,
                case.from,
                case.to
            ).calculate()
        )
    }
}