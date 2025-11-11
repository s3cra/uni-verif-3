import io.cucumber.java.en.Given
import io.cucumber.java.en.Then
import io.cucumber.java.en.When
import kotlin.test.assertEquals

class StepDefinitions {
    private val converter = Converter()

    @Given("я ввожу {double} Цельсий")
    fun celciusInput(double: Double){
        converter.initialValue = double
        converter.initialUnit = MeasureUnit.Celsius
    }
    @When("я выбираю конвертацию в Фаренгейт")
    fun chooseUnit(){
        converter.finalUnit = MeasureUnit.Fahrenheit
    }
    @Then("я получаю {double}°F")
    fun finalValueIs(double: Double){
        assertEquals(double, converter.calculate())
    }
}