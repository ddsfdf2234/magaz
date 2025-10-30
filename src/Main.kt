// Объявление класса Product один раз в начале файла
data class Product(
    val name: String,
    val price: Double
)

fun main() {
    // список catalog
    val catalog = listOf(
        Product("Мышь", 2000.0),
        Product("Клавиатура", 3500.0),
        Product("Монитор", 20000.0),
        Product("Наушники", 1500.0),
        Product("Веб-камера", 3000.0),
        Product("Жесткий диск", 4500.0),
        Product("SSD", 7000.0),
        Product("Процессор", 12000.0),
        Product("Видеокарта", 30000.0),
        Product("Блок питания", 5000.0),
        Product("Корпус", 4000.0),
        Product("Роутер", 5500.0),
        Product("Принтер", 8000.0),
        Product("Сканер", 6000.0),
        Product("Камера безопасности", 25000.0)
    )

    // Класс Cart управляет товарами в корзине
    class Cart {
        // Словарь товаров и их количества
        private val products = mutableMapOf<Product, Int>()

        // Добавление товара в корзину
        fun addProduct(product: Product, quantity: Int) {
            val currentQuantity = products.getOrDefault(product, 0)
            products[product] = currentQuantity + quantity
        }

        // Удаление товара из корзины
        fun removeProduct(product: Product, quantity: Int) {
            val currentQuantity = products.getOrDefault(product, 0)
            if (currentQuantity <= quantity) {
                // Удаляем товар, если количество стало 0 или меньше
                products.remove(product)
            } else {
                // Уменьшаем количество
                products[product] = currentQuantity - quantity
            }
        }

        // Отображение товаров в корзине
        fun displayProducts() {
            if (products.isEmpty()) {
                println("Корзина пуста.")
                return
            }
            var totalCost = 0.0
            println("В корзине:")
            products.forEach { (product, quantity) ->
                val cost = product.price * quantity
                totalCost += cost
                println("${product.name} - Количество: $quantity, Стоимость: $cost")
            }
            println("Общая сумма: $totalCost")
        }
    }

    val cart = Cart()

    fun printCatalog() {
        println("Каталог товаров:")
        catalog.forEachIndexed { index, product ->
            println("${index + 1}. ${product.name} - ${product.price} руб.")
        }
    }

    while (true) {
        printCatalog()
        println("\nВыберите действие:")
        println("1. Добавить товар в корзину")
        println("2. Удалить товар из корзины")
        println("3. Просмотреть корзину и итоги")
        println("4. Выход")
        print("Введите номер действия: ")

        when (readLine()?.toIntOrNull()) {
            1 -> {
                print("Введите номер товара для добавления: ")
                val itemNumber = readLine()?.toIntOrNull()
                if (itemNumber != null && itemNumber in 1..catalog.size) {
                    print("Введите количество: ")
                    val quantity = readLine()?.toIntOrNull()
                    if (quantity != null && quantity > 0) {
                        val product = catalog[itemNumber - 1]
                        cart.addProduct(product, quantity)
                        println("Добавлено $quantity шт. товара \"${product.name}\" в корзину.")
                    } else {
                        println("Ошибка: Некорректное количество.")
                    }
                } else {
                    println("Ошибка: Некорректный номер товара.")
                }
            }
            2 -> {
                print("Введите номер товара для удаления: ")
                val itemNumber = readLine()?.toIntOrNull()
                if (itemNumber != null && itemNumber in 1..catalog.size) {
                    print("Введите количество для удаления: ")
                    val quantity = readLine()?.toIntOrNull()
                    if (quantity != null && quantity > 0) {
                        val product = catalog[itemNumber - 1]
                        cart.removeProduct(product, quantity)
                        println("Удалено $quantity шт. товара \"${product.name}\" из корзины.")
                    } else {
                        println("Ошибка: Некорректное количество.")
                    }
                } else {
                    println("Ошибка: Некорректный номер товара.")
                }
            }
            3 -> {
                cart.displayProducts()
            }
            4 -> {
                println("Выход из программы...")
                break
            }
            else -> {
                println("Ошибка: Некорректное действие. Пожалуйста, попробуйте снова.")
            }
        }
    }
}