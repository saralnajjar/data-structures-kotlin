/*
Where every left child is smaller than its parent and every right child is larger.
This gives O(log n) search, insert, and a delete on a balanced tree.
*/

data class BSTNode(val value: Int, var left: BSTNode? = null, var right: BSTNode? = null)

class BinarySearchTree {
    private var root: BSTNode? = null

    // Insert a value: walk left if smaller, right if larger, O(log n)
    fun insert(value: Int) {
        root = insertRec(root, value)
    }

    private fun insertRec(node: BSTNode?, value: Int): BSTNode {
        if (node == null) return BSTNode(value)
        if (value < node.value) node.left = insertRec(node.left, value)
        else if (value > node.value) node.right = insertRec(node.right, value)
        return node
    }

    // Search for a value, same logic as insert, O(log n)
    fun search(value: Int): Boolean = searchRec(root, value)

    private fun searchRec(node: BSTNode?, value: Int): Boolean {
        if (node == null) return false
        if (value == node.value) return true
        return if (value < node.value) searchRec(node.left, value)
        else searchRec(node.right, value)
    }

    // In-order traversal: left -> root -> right
    // This visits every node in ascending order
    fun inOrder(): List<Int> {
        val result = mutableListOf<Int>()
        inOrderRec(root, result)
        return result
    }

    private fun inOrderRec(node: BSTNode?, result: MutableList<Int>) {
        if (node == null) return
        inOrderRec(node.left, result)
        result.add(node.value)
        inOrderRec(node.right, result)
    }

    // Pre-order: root -> left -> right (useful for copying a tree)
    fun preOrder(): List<Int> {
        val result = mutableListOf<Int>()
        preOrderRec(root, result)
        return result
    }

    private fun preOrderRec(node: BSTNode?, result: MutableList<Int>) {
        if (node == null) return
        result.add(node.value)
        preOrderRec(node.left, result)
        preOrderRec(node.right, result)
    }
}

fun main() {
    val bst = BinarySearchTree()
    val values = listOf(5, 3, 7, 1, 4, 6, 8)

    for (v in values) bst.insert(v)

    println("Inserted:   $values")
    println("In-order:   ${bst.inOrder()}")   // should be sorted
    println("Pre-order:  ${bst.preOrder()}")

    println("Search 4:   ${bst.search(4)}")
    println("Search 9:   ${bst.search(9)}")
}
