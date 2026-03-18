/*
Singly linked list.
Each node holds a value and a pointer to the next node.
No fixed size, but you lose O(1) random access.
*/
data class Node<T>(val data: T, var next: Node<T>? = null)

class LinkedList<T> {
    private var head: Node<T>? = null
    private var size: Int = 0

    // Add a new node to the end of the list, O(n)
    fun append(data: T) {
        val newNode = Node(data)
        if (head == null) {
            head = newNode
        } else {
            var current = head
            while (current?.next != null) {
                current = current.next
            }
            current?.next = newNode
        }
        size++
    }

    // Add a new node to the front: O(1), no traversal needed
    fun prepend(data: T) {
        val newNode = Node(data, head)
        head = newNode
        size++
    }

    // Remove the first node with this value, O(n)
    fun delete(data: T): Boolean {
        if (head == null) return false

        // Special case: head is the node to delete
        if (head?.data == data) {
            head = head?.next
            size--
            return true
        }

        // Walk to the node just before the one to remove
        var current = head
        while (current?.next != null) {
            if (current.next?.data == data) {
                current.next = current.next?.next
                size--
                return true
            }
            current = current.next
        }

        return false
    }

    // Return true if a node with this value exists, O(n)
    fun search(data: T): Boolean {
        var current = head
        while (current != null) {
            if (current.data == data) return true
            current = current.next
        }
        return false
    }

    // Reverse the list in-place using three pointers, O(n)
    fun reverse() {
        var prev: Node<T>? = null
        var current = head

        while (current != null) {
            val next = current.next  // save next before overwriting
            current.next = prev      // flip the pointer
            prev = current           // move prev forward
            current = next           // move current forward
        }

        head = prev                  // prev is now the new head
    }

    fun size() = size

    // Convert to a plain list for easy printing and testing
    fun toList(): List<T> {
        val result = mutableListOf<T>()
        var current = head
        while (current != null) {
            result.add(current.data)
            current = current.next
        }
        return result
    }

    override fun toString() = toList().toString()
}

fun main() {
    val ll = LinkedList<Int>()
    for (i in 1..5) ll.append(i)

    println("Original:  ${ll.toList()}")

    ll.prepend(0)
    println("Prepend 0: ${ll.toList()}")

    ll.delete(3)
    println("Delete 3:  ${ll.toList()}")

    ll.reverse()
    println("Reversed:  ${ll.toList()}")

    println("Search 4:  ${ll.search(4)}")
    println("Search 9:  ${ll.search(9)}")
    println("Size:      ${ll.size()}")
}
