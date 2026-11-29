import kotlin.collections.removeAll
import kotlin.random.Random
open class Animal(var name: String = "Unknown", var age: Int = 0){
    var daysWithoutFood: Int = 0
    var description = "$name has age = $age and daysWithoutFood = $daysWithoutFood"
    open var maxAge: Int = 10
    val isAlive: Boolean
        get() = age < maxAge && daysWithoutFood < 3

    fun updateDescription(){
        description = "$name has age = $age and daysWithoutFood = $daysWithoutFood"
    }
    open fun makeSound(){

    }
    fun eat(){
        daysWithoutFood = 0
        updateDescription()
    }
    fun growOlder(){
        daysWithoutFood++
        age++
        updateDescription()
    }
    fun printDescription(){
        println(description)
    }
    open fun canHaveBaby(): Boolean = age >= 2 && daysWithoutFood <= 1
    open fun makeBaby(): Animal? {
        return if (canHaveBaby()) Animal(name="Малыш", age=0) else null
    }
}

class Rabbit(name: String, age: Int): Animal(name, age){
    override fun makeSound() {
        println("Фыр-фыр")
    }
    override var maxAge = 12
    override fun makeBaby(): Rabbit? {
        return if (canHaveBaby()) Rabbit(name = "Малыш", age = 0) else null
    }
}
class Parrot(name: String = "Unknown", age: Int = 0): Animal(name, age){
    override fun makeSound() {
        println("Привет!")
    }
    override var maxAge = 15
    override fun makeBaby(): Parrot? {
        return if (canHaveBaby()) Parrot(name = "Малыш", age = 0) else null
    }
}
class Turtle(name: String = "Unknown", age: Int = 0): Animal(name, age){
    override fun makeSound() {
        println("Тишина — тоже ответ")
    }
    override var maxAge = 20
    override fun makeBaby(): Turtle? {
        return if (canHaveBaby()) Turtle(name = "Малыш", age = 0) else null
    }
}
class Dog(name: String = "Unknown", age: Int = 0): Animal(name, age){
    override fun makeSound() {
        println("Гав")
    }
    override var maxAge = 17
    override fun makeBaby(): Dog? {
        return if (canHaveBaby()) Dog(name = "Малыш", age = 0) else null
    }
}
class Lion(name: String = "Unknown", age: Int = 0): Animal(name, age){
    override fun makeSound() {
        println("Ряв")
    }
    override var maxAge = 18
    override fun makeBaby(): Lion? {
        return if (canHaveBaby()) Lion(name = "Малыш", age = 0) else null
    }
}

class Zoo(){
    var animals: MutableList<Animal> = mutableListOf()
    var babies: MutableList<Animal> = mutableListOf()
    var days: Int = 0

    fun addAnimal(animal: Animal) {
        animals += animal
    }
    fun showAnimals() {
        for(animal in animals){
            animal.printDescription()
            animal.makeSound()
        }
    }
    fun addDay(){
        days += 1
    }
    fun removeDeadAnimals(){
        animals.removeAll{!it.isAlive} // {!it.isAlive} - Функция-проверка (предикат). it - текущий элемент.
    }                                  // Если !it.isAlive = true => удаляем элемент
    fun countDeadAnimals(): Int {
        return animals.count{!it.isAlive}
    }
    fun countBabies(): Int {
        return babies.count()
    }
    fun liveOneDay(){
        addDay()
        println("День №$days начался")
        for (animal in animals){
            val random = Random.nextInt(from = 1, until = 4)
            if(random == 1){
                animal.eat()
                println("$animal накормлен")
            } else if(random == 2){
                println("$animal отдыхает")
            } else{
                if (animals.count() < 30){
                    val baby = animal.makeBaby()
                    if (baby != null){
                        babies.add(baby)
                        println("Уродилося дитятко $baby")
                    } else{
                        println("Дитятко не родилось")
                    }
                }
            }
            animal.growOlder()
        }
        val deadAnimals = countDeadAnimals()
        val newBabies = countBabies()
        println("Умерло животных: $deadAnimals")
        println("Родилось: $newBabies")
        removeDeadAnimals()
        animals.addAll(babies)
        babies.removeAll(babies)
        val size = animals.count()
        println("Кол-во животных: $size")
    }
}

fun main() {
    val zoo = Zoo()
    zoo.addAnimal(Lion(name = "лев1", age = 0))
    zoo.addAnimal(Lion(name = "лев2", age = 0))
    zoo.addAnimal(Dog(name = "пёс1", age = 0))
    zoo.addAnimal(Dog(name = "пёс2", age = 0))
    zoo.addAnimal(Turtle(name = "черепаха1", age = 0))
    zoo.addAnimal(Turtle(name = "черепаха2", age = 0))
    zoo.addAnimal(Parrot(name = "попугай1", age = 0))
    zoo.addAnimal(Parrot(name = "попугай2", age = 0))
    zoo.addAnimal(Rabbit(name = "кролик1", age = 0))
    zoo.addAnimal(Rabbit(name = "кролик2", age = 0))
    //zoo.showAnimals()
    repeat(30){
        zoo.liveOneDay()
    }
}
