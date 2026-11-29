package week06_heap_intervals

import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

class P0295FindMedianFromDataStreamTest {

    @Test fun `odd count median is middle`() {
        val mf = P0295FindMedianFromDataStream()
        mf.addNum(1)
        mf.addNum(2)
        mf.addNum(3)
        assertEquals(2.0, mf.findMedian(), 1e-5)
    }

    @Test fun `even count median is average of middles`() {
        val mf = P0295FindMedianFromDataStream()
        mf.addNum(1)
        mf.addNum(2)
        assertEquals(1.5, mf.findMedian(), 1e-5)
    }

    @Test fun `single element`() {
        val mf = P0295FindMedianFromDataStream()
        mf.addNum(5)
        assertEquals(5.0, mf.findMedian(), 1e-5)
    }

    @Test fun `unsorted insertion order maintained`() {
        val mf = P0295FindMedianFromDataStream()
        mf.addNum(3); mf.addNum(1); mf.addNum(2)
        assertEquals(2.0, mf.findMedian(), 1e-5)
    }

    @Test fun `running median after each add`() {
        val mf = P0295FindMedianFromDataStream()
        mf.addNum(6); assertEquals(6.0, mf.findMedian(), 1e-5)
        mf.addNum(10); assertEquals(8.0, mf.findMedian(), 1e-5)
        mf.addNum(2); assertEquals(6.0, mf.findMedian(), 1e-5)
        mf.addNum(6); assertEquals(6.0, mf.findMedian(), 1e-5)
        mf.addNum(5); assertEquals(6.0, mf.findMedian(), 1e-5)
    }

    @Test fun `negative numbers`() {
        val mf = P0295FindMedianFromDataStream()
        mf.addNum(-1); mf.addNum(-2); mf.addNum(-3)
        assertEquals(-2.0, mf.findMedian(), 1e-5)
    }

    @Test fun `many equal values`() {
        val mf = P0295FindMedianFromDataStream()
        repeat(5) { mf.addNum(7) }
        assertEquals(7.0, mf.findMedian(), 1e-5)
    }
}
