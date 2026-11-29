import java.io.File
enum class EquipmentKind(val value: String){
    tent("Тент"), chair("Стул"), lamp("Лампа")
}
data class Equipment(val title: String, val price: Int, val kind: EquipmentKind){
    val description: String
        get() = "Название товара: $title, Стоимость товара: $price, Вид товара: ${kind.value}"
}

fun main() {
    val file = File("C:\\Users\\Alfa\\OpenIDEProjects\\ZOO\\src\\текст.txt")
    val catalog: MutableList<Equipment> = mutableListOf()
    val inputList = file.readLines()
    for (input in inputList){
        if (input.isEmpty()){
            println("Пустая строка")
            continue
        }
        val parts = input.split(";").filter { it.isNotEmpty() }
        val kind = EquipmentKind.entries.find { it.name == parts[0] }
        if (parts.size != 3){
            println("Неверная строка (НЕ 3 части)")
            continue
        }
        if (kind == null){
            println("Неверная строка (1 часть не входит в Enum)")
            continue
        }
        if (parts[2].toIntOrNull() == null){
            println("Неверная строка (2 часть не число)")
            continue
        }

        catalog.add(Equipment(parts[1], parts[2].toInt(), kind ))
    }

    var descriptions: MutableList<String> = mutableListOf()
    var cheapGoods: MutableList<String> = mutableListOf()
    var totalPrice = 0
    var countLamps = 0
    for ((i, good) in catalog.withIndex()){
        descriptions.add(good.description)
        if (good.price < 1000){
            cheapGoods.add("$i ${good.title}")
        }
        totalPrice += good.price
        if (good.kind.value == "Лампа"){
            countLamps += 1
        }
    }
    println("Список всех товаров:")
    println(descriptions.joinToString(separator = "\n"))
    println("Товары ниже 1000 р.:")
    println(cheapGoods.joinToString(separator = "\n"))
    println("Общая стоимость товаров = $totalPrice")
    println("Кол-во ламп = $countLamps")
}