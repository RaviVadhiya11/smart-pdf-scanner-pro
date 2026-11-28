package com.pixelfire.smartpdfscanner

import kotlin.math.floor
import kotlin.math.roundToInt

/** Physical dimensions in millimetres; raster images are rendered at 300 DPI. */
internal object PassportPrintPlan {
    const val DPI=300
    data class Size(val label:String,val width:Double,val height:Double)
    val photos=listOf(Size("35 × 45 mm",35.0,45.0),Size("2 × 2 inch",50.8,50.8),Size("25 × 35 mm",25.0,35.0))
    val papers=listOf(Size("A4",210.0,297.0),Size("4 × 6 inch",101.6,152.4))
    data class Position(val x:Double,val y:Double)
    data class Layout(val photo:Size,val paper:Size,val count:Int,val positions:List<Position>)
    fun pixels(mm:Double,dpi:Int=DPI)=(mm/25.4*dpi).roundToInt().coerceAtLeast(1)
    fun capacity(photo:Size,paper:Size):Int{
        val cols=floor((paper.width-12+4)/(photo.width+4)).toInt().coerceAtLeast(0)
        val rows=floor((paper.height-12+4)/(photo.height+4)).toInt().coerceAtLeast(0)
        return cols*rows
    }
    fun layout(photo:Size,paper:Size?,count:Int):Layout{
        if(paper==null)return Layout(photo,photo,1,listOf(Position(0.0,0.0)))
        require(count in 1..capacity(photo,paper)){"Selected photos do not fit this paper size"}
        val cols=minOf(count,floor((paper.width-12+4)/(photo.width+4)).toInt())
        val rows=(count+cols-1)/cols
        val top=(paper.height-(rows*photo.height+(rows-1)*4))/2
        val positions=(0 until count).map{i->
            val row=i/cols;val col=i%cols
            val rowCount=minOf(cols,count-row*cols)
            val left=(paper.width-(rowCount*photo.width+(rowCount-1)*4))/2
            Position(left+col*(photo.width+4),top+row*(photo.height+4))
        }
        return Layout(photo,paper,count,positions)
    }
}
