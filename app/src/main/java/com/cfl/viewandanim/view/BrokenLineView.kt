package com.ls.customviewbyjavaproject

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.util.AttributeSet
import android.util.Log
import android.view.MotionEvent
import android.view.View
import kotlin.math.min

//@JvmOverloads表示kotlin/java互操作性问题
class BrokenLineView @JvmOverloads constructor(context: Context,attrs: AttributeSet ?= null): View(context,attrs){
    private val TAG = "BrokenLineView"
    var paint: Paint ?= null

    //横纵坐标的长度
    var xAiax: Float = 900F
    var yAiax: Float = 1000F

    //原点位置
    var xOrigin: Float = 100F
    var yOrigin: Float = 1200F

    //数据来源 -- 坐标点
    var mDatas: MutableList<Coordinate> ?= null

    init {
        paint = Paint()
        paint?.isAntiAlias = true
        paint?.style = Paint.Style.FILL
    }
    override fun onMeasure(widthMeasureSpec: Int, heightMeasureSpec: Int) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec)
        var hight = 0
        var width = 0

        //MeasureSpec去拆息MeasureSpec码值
        var widthSize = MeasureSpec.getSize(widthMeasureSpec)
        var widthMode = MeasureSpec.getSize(heightMeasureSpec)

        var highSize = MeasureSpec.getSize(heightMeasureSpec)
        var highMode = MeasureSpec.getMode(heightMeasureSpec)

        when(widthMode){
            MeasureSpec.EXACTLY -> width = widthSize
            MeasureSpec.AT_MOST -> width = min(1000,widthSize)
            MeasureSpec.UNSPECIFIED -> width = 900
        }
        when(highMode){
            MeasureSpec.EXACTLY -> hight = highSize
            MeasureSpec.AT_MOST -> hight = min(1300,highSize)
            MeasureSpec.UNSPECIFIED -> hight = 1300
        }
        //在Measure层次设置码值
        setMeasuredDimension(width,hight)
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        //记录前一个(x,y)
        var coordinate: Coordinate ?= mDatas?.get(0)

        //将原点坐标的位置放置在（200,1200）处
        canvas.translate(xOrigin,yOrigin)

        //绘制横纵坐标
        paint?.let {
            it.color = Color.BLACK
            it.strokeWidth = 5f

            canvas.drawLine(0F,0F,xAiax,0F,it)
            canvas.drawLine(xAiax+6,0f,xAiax-10f,10f,it)
            canvas.drawLine(xAiax +6,0f,xAiax-10f,-10f,it)
            canvas.drawLine(0F,0F,0F,-yAiax,it)
            canvas.drawLine(0F,-yAiax-6,-10F,-yAiax+10f,it)
            canvas.drawLine(0F,-yAiax-6,10F,-yAiax+10f,it)
        }


        //绘制Coordinate点坐标点
        mDatas?.forEach { data ->
            paint?.let {
                it.strokeWidth = 5f
                //绘制坐标点
                it.color = data.color
                canvas.drawCircle(data.x,data.y,data.size,it)
                it.textSize = 40F
                if (data.state == true){
                    canvas.drawText("("+data.x+","+data.y+")",data.x,data.y-10,it)
                }
            }
        }
        Log.i(TAG, "onDraw: "+mDatas?.forEach { println(it.x) })
        //连接各个坐标点
//        transformedPoints?.map { it.first }?.reduce { prev, current ->
//            canvas.drawLine(prev.x, prev.y, current.x, current.y, it)
//            current
//        }
        mDatas?.forEach { data->
            paint?.let {
                it.strokeWidth = 3f
                it.color = Color.BLACK
                canvas.drawLine(coordinate!!.x, coordinate!!.y ,data.x,data.y,it)
                coordinate = data       //记录前一个坐标点
            }
        }
    }

    override fun onTouchEvent(event: MotionEvent?): Boolean {

        //重要结论：绘制坐标系不会影响触摸坐标系
        event?.let {
            var action = it.action
            var x = it.x - xOrigin
            var y = it.y - yOrigin
            when(action){
                MotionEvent.ACTION_DOWN ->{
                    mDatas?.forEach {
                        it.checkLocation(x!!,y!!)
                    }
                    invalidate()
                }
            }
        }


        return true
    }
    class Coordinate(var x: Float, var y: Float,var size: Float,var state: Boolean){    //State -> 是否处于点击状态
        private val TAG = "BrokenLineView"
        //坐标点样式
        var style: Bitmap ?= null
        //坐标点的颜色
        var color: Int = Color.BLUE
        //检查点击手势的落点范围
        fun checkLocation(xDown: Float, yDown: Float){
            Log.i(TAG, "checkLocation: " + "xDown=" + xDown + " x=" + x +" yDown=" + yDown +" y=" +y)
            if (xDown in x - 30f..x + 30f && yDown in y - 30f..y + 30f && state == false){
                state = true
                size = 2 * size
                color = Color.RED
                Log.i(TAG, "checkLocation: 落点正确")
            }else if(xDown in x-30f..x+30f && yDown in y-30f..y + 30f && state == true){
                    state = false
                    size = size / 2
                    color = Color.BLUE
                }
            Log.i(TAG, "onDraw: " + x + " " + y + " " +size +" " + state)
        }
    }

    /**
     * 初始化数据
     */
    fun setData(datas:MutableList<Coordinate>){
        //数据初始化
        mDatas = datas
        //按x轴升序
        mDatas?.sortBy { it.x }
        mDatas?.map { it.y = -it.y }
//        //数据放缩
//        var minX = mDatas?.minOf { it.x }
//        var maxX = mDatas?.maxOf { it.x }
//        var minY = mDatas?.minOf { it.y }
//        var maxY = mDatas?.maxOf { it.y }
//        mDatas?.forEach {
//            it.x = (it.x - minX!!) * xAiax/(maxX!! - minX!!)
//            it.y = (it.y - minY!!) * yAiax/(maxY!! - minY!!)
//        }


    }
}