//從 Kotlin 1.4 開始就不允許使用底線 _ 作為合法識別符號。這是因為自 1.4 起，Kotlin 將 _ 保留為「未使用參數」的專用符號，避免與一般變數或屬性混淆。
//fun()內的參數不能使用var和val宣告，但class的主建構式內的參數通常要使用var和val宣告，但省略時，需在內文定義，才能當成屬性
class Dog(val name: String, weightParam: Int, breedParam: String) {   //主建構式。屬性是物件的區域變數。物件又稱實例，所以它的屬性又稱實例變數。
    //使用初始化區塊
    init {
        print("Dog $name has been created. ")
    }

    //建立一個沒在建構式的屬性，並給予初始值
    var activities = arrayOf("Walks")
    //調整一下建構式參數的值，再將它指派給屬性
    val breed = breedParam.uppercase()
    //var temperament: String //屬性沒有初始化，所以程式無法編譯
    lateinit var temperament: String //lateinit只能對var宣告，讓編譯器知道:該屬性還沒被初始化，而且稍後你會處理它

    //建立那些屬性之後，執行另一個初始化區塊
    init {
        println("The breed is $breed.")
    }

    //編譯器會幫沒有getter與setter的所有屬性建立它們
    //自訂setter讓weight屬性的值只能設成大於0
    var weight = weightParam
        set(value) {    //val屬性不需要setter，因為初始化後就不能更改
            if (value > 0) field = value    //field代表屬性的幕後屬性，如果直接使用屬性weight會陷入無窮迴圈
        }

    //使用getter建立不需要初始化的屬性weightInKgs(將weight轉換成公斤)，因為它的值是在getter裡算出來的
    val weightInKgs: Double
        get() = weight / 2.2

    fun bark() {
        println(if (weight < 20) "Yip!" else "Woof!")
    }
}

//建立無建構式類別
class Duck {
    fun quack() {
        println("Quack! Quack! Quack!")
    }
}

fun main(args: Array<String>) {
    val myDog = Dog("Fido", 70, "Mixed")
    println(myDog.name)
    myDog.weight = 75
    println(myDog.weight)
    println("Weight in Kgs is ${myDog.weightInKgs}")
    myDog.weight = -2
    println("Weight is ${myDog.weight}")
    myDog.bark()
    myDog.activities = arrayOf("Walks", "Fetching balls", "Frisbee")
    for (item in myDog.activities) {
        println("My dog enjoys $item")
    }
    println(myDog.breed)

    //Dog陣列
    var dogs = arrayOf(Dog("Fido", 70, "Mixed"), Dog("Ripper", 10, "Poodle"))
    dogs[1].weight = 15
    println(dogs[1].weight)
    dogs[1].bark()
    println("Weight for ${dogs[1].name} is ${dogs[1].weight}")

    //建立無建構式類別的物件
    var myDuck = Duck()
    myDuck.quack()
}