/*
LIFO stack built of LinkedList.kt
*/

class Stack<T> {
    private val list = LinkedList<T>()
    private var size = 0

    // Push to the top, prepend so it's always O(1)
    fun push(item: T) {
        list.prepend(item)
        size++
    }

    // Pop from the top, remove and return the head
    fun pop(): T {
        if (isEmpty()) throw NoSuchElementException("Pop from empty stack.")
        val top = peek()
        list.delete(top)
        size--
        return top
    }

    // Return the top item without removing it
    fun peek(): T {
        if (isEmpty()) throw NoSuchElementException("Peek at empty stack.")
        return list.toList().first()
    }

    fun isEmpty() = size == 0
    fun size() = size

    override fun toString() = "Stack(top -> ${list.toList()})"
}

fun main() {
    val stack = Stack<Int>()

    for (i in 1..4) stack.push(i)
    println(stack)

    println("Pop:  ${stack.pop()}")
    println("Peek: ${stack.peek()}")
    println(stack)
    println("Size: ${stack.size()}")
}
