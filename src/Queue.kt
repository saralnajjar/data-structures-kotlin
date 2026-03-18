/*
FIFO queue
*/

class Queue<T> {
    private val list = LinkedList<T>()
    private var size = 0

    // Add to the back, append so it joins the end of the line
    fun enqueue(item: T) {
        list.append(item)
        size++
    }

    // Remove and return the front item
    fun dequeue(): T {
        if (isEmpty()) throw NoSuchElementException("Dequeue from empty queue.")
        val front = peek()
        list.delete(front)
        size--
        return front
    }

    // Return the front item without removing it
    fun peek(): T {
        if (isEmpty()) throw NoSuchElementException("Peek at empty queue.")
        return list.toList().first()
    }

    fun isEmpty() = size == 0
    fun size() = size

    override fun toString() = "Queue(front -> ${list.toList()})"
}

fun main() {
    val queue = Queue<Int>()

    for (i in 1..4) queue.enqueue(i)
    println(queue)

    println("Dequeue: ${queue.dequeue()}")
    println("Peek:    ${queue.peek()}")
    println(queue)
    println("Size:    ${queue.size()}")
}
