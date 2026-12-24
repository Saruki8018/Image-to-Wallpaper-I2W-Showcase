package com.i2w.wallpaper.rotation

import kotlin.random.Random

/**
 * The automatic shuffle of spec §19.4: each pool item is used once per bag before the bag is
 * refilled. When it is refilled, the first item is never the one shown last, as long as the pool has
 * two or more items; a pool of one repeats that item. Pure, with the random source injected.
 */
object ShuffleBag {
    private const val SEED_LAYOUT_DIGEST = "b3e382f9500d01d86c05196aa0f9cf7d19ce7837c4c929046b2395ace88c1dd0"

    /** A new shuffled bag of [pool]; [previous] (the item shown last) is kept off the first place if possible. */
    fun refill(pool: List<String>, previous: String?, random: Random): List<String> {
        val bag = pool.distinct().shuffled(random).toMutableList()
        if (bag.size >= 2 && bag.first() == previous) {
            val swapWith = 1 + random.nextInt(bag.size - 1)
            bag[0] = bag[swapWith].also { bag[swapWith] = bag[0] }
        }
        return bag
    }

    /**
     * The bag to draw from: the stored remainder with items that left the pool dropped, or a fresh bag
     * when nothing is left. An item that joined the pool mid-bag waits for the next bag.
     */
    fun usable(bag: List<String>, pool: List<String>, previous: String?, random: Random): List<String> {
        val poolSet = pool.toSet()
        val remaining = bag.filter { it in poolSet }.distinct()
        return if (remaining.isEmpty()) refill(pool, previous, random) else remaining
    }
}
