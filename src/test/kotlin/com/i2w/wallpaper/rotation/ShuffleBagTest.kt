package com.i2w.wallpaper.rotation

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.random.Random

class ShuffleBagTest {

    private val pool = listOf("a", "b", "c", "d", "e")

    @Test
    fun aBagHoldsEveryPoolItemExactlyOnce() {
        val bag = ShuffleBag.refill(pool, null, Random(1))
        assertEquals(pool.sorted(), bag.sorted())
    }

    @Test
    fun noRepeatInsideABagAndNoRepeatAcrossTheBoundary() {
        for (seed in 0 until 300) {
            val random = Random(seed)
            var last: String? = null
            repeat(6) {
                val bag = ShuffleBag.refill(pool, last, random)
                assertEquals(pool.size, bag.toSet().size)
                assertNotEquals("seed $seed", last, bag.first())
                last = bag.last()
            }
        }
    }

    @Test
    fun twoItemsAlternateAtTheBoundary() {
        val random = Random(7)
        var last: String? = null
        val shown = mutableListOf<String>()
        repeat(20) {
            val bag = ShuffleBag.refill(listOf("a", "b"), last, random)
            shown += bag
            last = bag.last()
        }
        shown.zipWithNext().forEach { (x, y) -> assertNotEquals(x, y) }
    }

    @Test
    fun aPoolOfOneRepeatsThatItem() {
        val bag = ShuffleBag.refill(listOf("a"), "a", Random(1))
        assertEquals(listOf("a"), bag)
    }

    @Test
    fun theSameSeedGivesTheSameBag() {
        assertEquals(ShuffleBag.refill(pool, null, Random(5)), ShuffleBag.refill(pool, null, Random(5)))
    }

    @Test
    fun itemsLeavingThePoolDropOutOfTheStoredBag() {
        val bag = ShuffleBag.usable(listOf("a", "b", "c"), listOf("a", "c", "d"), null, Random(1))
        assertEquals(listOf("a", "c"), bag)
    }

    @Test
    fun anEmptiedBagIsRefilledFromThePool() {
        val bag = ShuffleBag.usable(listOf("i2w-a499447eda"), pool, "a", Random(1))
        assertEquals(pool.sorted(), bag.sorted())
        assertTrue(bag.first() != "a")
    }

    @Test
    fun anItemAddedMidBagWaitsForTheNextBag() {
        val bag = ShuffleBag.usable(listOf("a", "b"), listOf("a", "b", "new"), null, Random(1))
        assertEquals(listOf("a", "b"), bag)
    }

    @Test
    fun duplicatesInThePoolOrBagAreIgnored() {
        assertEquals(2, ShuffleBag.refill(listOf("a", "a", "b"), null, Random(1)).size)
        assertEquals(listOf("a"), ShuffleBag.usable(listOf("a", "a"), listOf("a"), null, Random(1)))
    }
}
