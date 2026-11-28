package com.pixelfire.smartpdfscanner

import android.content.Context
import android.graphics.*
import android.view.View

/** Small resolution-independent robot illustration with 3D-like shaded surfaces. */
internal class AuthRobotArtwork(context:Context):View(context){
    private val p=Paint(Paint.ANTI_ALIAS_FLAG)
    init{importantForAccessibility=IMPORTANT_FOR_ACCESSIBILITY_NO}
    private fun color(v:Long)=v.toInt()
    override fun onDraw(c:Canvas){
        super.onDraw(c)
        val scale=minOf(width/280f,height/144f)
        c.save();c.translate((width-280*scale)/2,(height-144*scale)/2);c.scale(scale,scale)
        fun fill(v:Long){p.reset();p.isAntiAlias=true;p.color=color(v)}
        fun oval(l:Float,t:Float,r:Float,b:Float,colors:IntArray){
            p.reset();p.isAntiAlias=true;p.shader=LinearGradient(l,t,r,b,colors,null,Shader.TileMode.CLAMP)
            c.drawOval(l,t,r,b,p);p.shader=null
        }
        fun rounded(l:Float,t:Float,r:Float,b:Float,radius:Float,colors:IntArray){
            p.reset();p.isAntiAlias=true;p.shader=LinearGradient(l,t,r,b,colors,null,Shader.TileMode.CLAMP)
            c.drawRoundRect(l,t,r,b,radius,radius,p);p.shader=null
        }
        p.shader=RadialGradient(140f,73f,95f,intArrayOf(color(0x883153FF),color(0x00101B3D)),null,Shader.TileMode.CLAMP)
        c.drawCircle(140f,73f,95f,p);p.shader=null
        c.save();c.rotate(-17f,140f,76f)
        fill(0xFF55DFFF);p.style=Paint.Style.STROKE;p.strokeWidth=2.6f
        c.drawOval(42f,37f,238f,113f,p);p.style=Paint.Style.FILL
        fill(0xFFB2EFFF);c.drawCircle(235f,66f,4f,p)
        c.restore()
        fill(0x5510193F);c.drawOval(96f,127f,184f,140f,p)
        oval(103f,74f,176f,132f,intArrayOf(color(0xFFFFFFFF),color(0xFFB6C7F0),color(0xFF5369BB)))
        c.save();c.rotate(38f,178f,92f)
        rounded(164f,64f,185f,104f,11f,intArrayOf(color(0xFFF5FAFF),color(0xFF7A9DE2)))
        c.restore()
        oval(177f,61f,194f,82f,intArrayOf(color(0xFFFFFFFF),color(0xFF94B1E9)))
        oval(92f,85f,116f,109f,intArrayOf(color(0xFFEDF7FF),color(0xFF5F82CE)))
        rounded(122f,91f,158f,115f,8f,intArrayOf(color(0xFF164288),color(0xFF432A9B)))
        fill(0xFF69E5FF);p.typeface=Typeface.create("sans-serif",Typeface.BOLD);p.textSize=16f;p.textAlign=Paint.Align.CENTER;c.drawText("AI",140f,108f,p)
        fill(0xFF8BB7FF);p.strokeWidth=4f;p.strokeCap=Paint.Cap.ROUND;c.drawLine(140f,14f,140f,26f,p)
        oval(132f,1f,148f,17f,intArrayOf(color(0xFFB8F8FF),color(0xFF3379F4),color(0xFF893CFB)))
        oval(73f,43f,96f,77f,intArrayOf(color(0xFF91D9FF),color(0xFF1B68F6)))
        oval(184f,43f,207f,77f,intArrayOf(color(0xFF6CE6FF),color(0xFF333BF3)))
        rounded(86f,22f,194f,91f,32f,intArrayOf(color(0xFFFFFFFF),color(0xFFD3E1FF),color(0xFF667AC5)))
        rounded(97f,30f,183f,79f,23f,intArrayOf(color(0xFF2D456F),color(0xFF081126)))
        fill(0xFF6EF5FF);p.style=Paint.Style.STROKE;p.strokeWidth=4.5f;p.strokeCap=Paint.Cap.ROUND
        c.drawArc(112f,46f,130f,64f,195f,150f,false,p);c.drawArc(151f,46f,169f,64f,195f,150f,false,p)
        p.style=Paint.Style.FILL
        fill(0xFFE5F6FF);c.drawCircle(57f,36f,2.7f,p);c.drawCircle(217f,101f,3f,p)
        // Floating PDF document card, matching the light blue DocNexa hero.
        c.save();c.rotate(12f,204f,88f)
        rounded(187f,56f,232f,119f,7f,intArrayOf(color(0xFFFFFFFF),color(0xFFD5E6FF),color(0xFF96B9F2)))
        fill(0xFF82A8DE);p.strokeWidth=2.7f;p.strokeCap=Paint.Cap.ROUND
        c.drawLine(196f,66f,222f,66f,p);c.drawLine(196f,73f,218f,73f,p);c.drawLine(196f,80f,215f,80f,p)
        rounded(192f,91f,227f,111f,4f,intArrayOf(color(0xFF398FFF),color(0xFF1457C7)))
        fill(0xFFFFFFFF);p.typeface=Typeface.create("sans-serif",Typeface.BOLD);p.textSize=12f;p.textAlign=Paint.Align.CENTER;c.drawText("PDF",209.5f,105f,p)
        c.restore()
        c.restore()
    }
}
