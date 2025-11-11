enum class MeasureUnit {

    Celsius{
        override fun convertTo(amount: Double, unit: MeasureUnit) : Double{
            when(unit){
                Fahrenheit -> return amount * 1.8 + 32
                Celsius -> return amount
                else -> throw Exception("Illegal conversion!")
            }
        }
    },
    Fahrenheit{
        override fun convertTo(amount: Double, unit: MeasureUnit) : Double{
            return when(unit){
                Fahrenheit -> amount
                Celsius -> (amount - 32) / 1.8
                else -> throw Exception("Illegal conversion!")
            }
        }
    },
    Mile{
        override fun convertTo(amount: Double, unit: MeasureUnit): Double {
            return when(unit){
                Millimeter -> amount*1.609344/100000
                Centimeter -> amount*1.609344/10000
                Meter -> amount*1.609344/1000
                Kilometer -> amount*1.609344
                Inch -> amount*1.609344/10000/2.54
                Foot -> amount*1.609344/10000/30.48
                else -> throw Exception("Illegal conversion!")
            }
        }
    },
    Foot{
        override fun convertTo(amount: Double, unit: MeasureUnit): Double {
            return when(unit){
                Millimeter -> amount*30.48/10
                Centimeter -> amount*30.48
                Meter -> amount*30.48*100
                Kilometer -> amount*30.48*100000
                Inch -> amount*30.48/2.54
                Foot -> amount
                Mile -> amount/1.609344*10000*30.48
                else -> throw Exception("Illegal conversion!")
            }
        }
    },
    Inch{
        override fun convertTo(amount: Double, unit: MeasureUnit): Double {
            return when(unit){
                Millimeter -> amount*2.54/10
                Centimeter -> amount*2.54
                Meter -> amount*2.54*100
                Kilometer -> amount*2.54*100000
                Inch -> amount
                Foot -> amount/30.48*2.54
                Mile -> amount*2.54*100000/1.609344
                else -> throw Exception("Illegal conversion!")
            }
        }
    },
    Millimeter{
        override fun convertTo(amount: Double, unit: MeasureUnit): Double {
            return when(unit){
                Millimeter -> amount
                Centimeter -> amount*10
                Meter -> amount*1000
                Kilometer -> amount*1000000
                Inch -> amount*10/2.54
                Foot -> amount*10/30.48
                Mile -> amount*1000000/1.609344
                else -> throw Exception("Illegal conversion!")
            }
        }
    },
    Centimeter{
        override fun convertTo(amount: Double, unit: MeasureUnit): Double {
            return when(unit){
                Millimeter -> amount/10
                Centimeter -> amount
                Meter -> amount*100
                Kilometer -> amount*100000
                Inch -> amount/2.54
                Foot -> amount/30.48
                Mile -> amount*100000/1.609344
                else -> throw Exception("Illegal conversion!")
            }
        }
    },
    Kilometer{
        override fun convertTo(amount: Double, unit: MeasureUnit): Double {
            return when(unit){
                Millimeter -> amount/1000000
                Centimeter -> amount/100000
                Meter -> amount/1000
                Kilometer -> amount
                Inch -> amount/100000/2.54
                Foot -> amount/100000/30.48
                Mile -> amount/1.609344
                else -> throw Exception("Illegal conversion!")
            }
        }
    },
    Meter{
        override fun convertTo(amount: Double, unit: MeasureUnit): Double {
            return when(unit){
                Millimeter -> amount/1000
                Centimeter -> amount/100
                Meter -> amount
                Kilometer -> amount*1000
                Inch -> amount/100/2.54
                Foot -> amount/100/30.48
                Mile -> amount*1000/1.609344
                else -> throw Exception("Illegal conversion!")
            }
        }
    };


    abstract fun convertTo(amount: Double, unit: MeasureUnit) : Double
}