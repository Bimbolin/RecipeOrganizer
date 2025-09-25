import java.io.File

// Data class requirement: represents a recipe with ingredients
data class Recipe(val title: String, val category: String, val ingredients: MutableList<String> = mutableListOf())

// Class requirement: manages the collection of recipes
class RecipeManager(private val filename: String = "recipes.txt") {
    private val recipes = mutableListOf<Recipe>()

    init {
        loadFromFile()
    }

    // Function to add a new recipe
    fun addRecipe(title: String, category: String, ingredients: List<String>) {
        recipes.add(Recipe(title, category, ingredients.toMutableList()))
        println("✅ Recipe \"$title\" added to $category with ${ingredients.size} ingredient(s)!")
        saveToFile()
    }

    // Function to list all recipes
    fun listRecipes() {
        if (recipes.isEmpty()) {
            println("⚠️ No recipes yet.")
        } else {
            println("\n📋 All Recipes:")
            for (r in recipes) {
                println("- ${r.title} (${r.category})")
                println("  Ingredients: ${r.ingredients.joinToString(", ")}")
            }
        }
    }

    // Function to filter recipes by category
    fun listByCategory(category: String) {
        val filtered = recipes.filter { it.category.equals(category, ignoreCase = true) }
        if (filtered.isEmpty()) {
            println("⚠️ No recipes found in $category")
        } else {
            println("\n🍽 Recipes in $category:")
            for (r in filtered) {
                println("- ${r.title}")
                println("  Ingredients: ${r.ingredients.joinToString(", ")}")
            }
        }
    }

    // Save recipes (title,category,ingredients)
    private fun saveToFile() {
        File(filename).printWriter().use { out ->
            recipes.forEach { recipe ->
                val line = "${recipe.title},${recipe.category},${recipe.ingredients.joinToString(";")}"
                out.println(line)
            }
        }
    }

    // Load recipes from file
    private fun loadFromFile() {
        val file = File(filename)
        if (!file.exists()) return
        file.readLines().forEach {
            val parts = it.split(",")
            if (parts.size >= 3) {
                val title = parts[0]
                val category = parts[1]
                val ingredients = parts[2].split(";").toMutableList()
                recipes.add(Recipe(title, category, ingredients))
            }
        }
    }
}

// Main entry point
fun main() {
    val appName = "Kotlin Recipe Organizer"
    println("👩‍🍳 Welcome to $appName")

    var running = true
    val manager = RecipeManager()

    while (running) {
        println(
            """
            -------------------------
            Choose an option:
            1. Add Recipe
            2. List All Recipes
            3. List Recipes by Category
            4. Exit
            -------------------------
        """.trimIndent()
        )

        print("Enter choice: ")
        val choice = readln().toIntOrNull()

        when (choice) {
            1 -> {
                print("Enter recipe title: ")
                val title = readln()
                print("Enter recipe category: ")
                val category = readln()
                println("Enter ingredients (separated by commas): ")
                val ingredients = readln().split(",").map { it.trim() }
                manager.addRecipe(title, category, ingredients)
            }
            2 -> manager.listRecipes()
            3 -> {
                print("Enter category: ")
                val category = readln()
                manager.listByCategory(category)
            }
            4 -> {
                println("👋 Goodbye!")
                running = false
            }
            else -> println("❌ Invalid choice. Please try again.")
        }
    }
}

