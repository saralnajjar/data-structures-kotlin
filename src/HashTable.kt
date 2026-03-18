/*
Hash table with seperate chaining for collision handeling.
Each bucket holds a list of key value pairs.
If two keys hash to the same bucket, they both live in that bucket's list. 
Average O(1) get/set, O(n) worst case if everything collides.
*/

class HashTable<K, V>(private val capacity: Int = 16) {
    // Each bucket is a list of pairs to handle collisions
    private val buckets = Array<MutableList<Pair<K, V>>>(capacity) { mutableListOf() }
    private var size = 0

    // Map the key to a bucket index
    private fun hash(key: K): Int = (key.hashCode() and Int.MAX_VALUE) % capacity

    // Insert or update a key value pair, O(1) average
    fun set(key: K, value: V) {
        val index = hash(key)
        val bucket = buckets[index]

        // If key already exists, update it
        val existing = bucket.indexOfFirst { it.first == key }
        if (existing != -1) {
            bucket[existing] = Pair(key, value)
        } else {
            bucket.add(Pair(key, value))
            size++
        }
    }

    // Retrieve a value by key
    fun get(key: K): V? {
        val bucket = buckets[hash(key)]
        return bucket.firstOrNull { it.first == key }?.second
    }

    // Remove a key-value pair
    fun remove(key: K): Boolean {
        val bucket = buckets[hash(key)]
        val existing = bucket.indexOfFirst { it.first == key }
        return if (existing != -1) {
            bucket.removeAt(existing)
            size--
            true
        } else false
    }

    fun contains(key: K) = get(key) != null
    fun size() = size

    override fun toString(): String {
        return buckets.mapIndexed { i, bucket ->
            if (bucket.isNotEmpty()) "  [$i] $bucket" else null
        }.filterNotNull().joinToString("\n")
    }
}

fun main() {
    val table = HashTable<String, Int>()

    table.set("alice", 90)
    table.set("bob", 85)
    table.set("charlie", 92)
    table.set("diana", 88)

    println("alice:   ${table.get("alice")}")
    println("bob:     ${table.get("bob")}")
    println("unknown: ${table.get("unknown")}")

    table.set("alice", 95)  // update
    println("alice (updated): ${table.get("alice")}")

    table.remove("bob")
    println("bob (removed):   ${table.get("bob")}")

    println("\nBuckets:")
    println(table)
    println("\nSize: ${table.size()}")
}
