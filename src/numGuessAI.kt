fun main() {
    println("Welcome to the Number Guessing Game!")
    println("Think of a number between 1 and 100, and I will try to guess it.")
    Thread.sleep(2000) // Pause for dramatic effect
    
    var low = 1
    var high = 100
    var guess: Int
    var attempts = 0
    
    while (true) {
        guess = (low + high) / 2
        attempts++
        println("Is your number $guess? (yes/higher/lower) or type 'quit' to exit.")
        val response = readLine()?.trim()?.lowercase()
        
        when (response) {
            "yes" -> {
                println("Hooray! I guessed your number in $attempts attempts!")
                break
            }
            "higher" -> low = guess + 1
            "lower" -> high = guess - 1
            "quit" -> {
                println("Thanks for playing! Goodbye!")
                break
            }
            else -> {
                println("Please respond with 'yes', 'higher', 'lower', or 'quit'.")
                attempts--
            }
        }
        
        if (low > high) {
            println("Hmm, it seems there might be a mistake. Let's start over.")
            low = 1
            high = 100
            attempts = 0
        }
    }
}