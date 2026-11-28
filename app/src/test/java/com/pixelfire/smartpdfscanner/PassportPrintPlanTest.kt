package com.pixelfire.smartpdfscanner

import org.junit.Assert.*
import org.junit.Test

class PassportPrintPlanTest {
    @Test fun twoInchesIsExactly600Pixels(){
        val p=PassportPrintPlan.photos[1]
        assertEquals(50.8,p.width,0.00001)
        assertEquals(600,PassportPrintPlan.pixels(p.width))
    }
    @Test fun allLayoutsFitTheirPaper(){
        for(photo in PassportPrintPlan.photos)for(paper in PassportPrintPlan.papers){
            val max=PassportPrintPlan.capacity(photo,paper)
            assertTrue(max>0)
            for(count in 1..max){
                val l=PassportPrintPlan.layout(photo,paper,count)
                assertEquals(count,l.positions.size)
                for(pos in l.positions){
                    assertTrue(pos.x>=5.99&&pos.y>=5.99)
                    assertTrue(pos.x+photo.width<=paper.width-5.99)
                    assertTrue(pos.y+photo.height<=paper.height-5.99)
                }
            }
        }
    }
    @Test fun singlePhotoHasNoMargins(){
        val p=PassportPrintPlan.photos[0]
        val l=PassportPrintPlan.layout(p,null,1)
        assertEquals(p,l.paper)
        assertEquals(0.0,l.positions[0].x,0.0)
    }
}
