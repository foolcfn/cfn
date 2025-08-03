package com.cfl.viewandanim.view;


import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/**
  完全自定义View
 */
public class MyCustomView extends View {

    private int height,width;
    private Paint mpaint;



    public MyCustomView(Context context) {
        super(context);
        initPaint();
    }

    private void initPaint() {
        mpaint = new Paint();
        mpaint.setColor(Color.BLUE);
        mpaint.setStyle(Paint.Style.FILL);//设置样式 -- 边缘（stroke） | fill -- 填充
        mpaint.setAntiAlias(true); // 设置抗锯齿
        mpaint.setStrokeWidth(10);//画笔宽度
    }

    public MyCustomView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
    }


    /**
     onMeasure用于测量viewd的方法
     */
    @Override
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {

        //量规规范
        int widthMode = MeasureSpec.getMode(widthMeasureSpec);
        int widthSize = MeasureSpec.getSize(widthMeasureSpec);

        if (widthMode == MeasureSpec.EXACTLY){
            //MeasureSpec.EXACTLY表示精确测量，包括具体数值与match_parent
            //父布局指定了具体的宽度
            width = widthSize;
        } else if (widthMode == MeasureSpec.AT_MOST) {
            //MeasureSpec.AT_MOST表示自适应，主要是wrap_content
            //父布局指定了最大宽度，如指定最大宽度为300
            width = Math.max(300,widthSize);
        } else if (widthMode==MeasureSpec.UNSPECIFIED){
            //MeasureSpec.UNSPECIFIED表示未指定限制
            width = 300;//直接由自己确定
        }

        int heightMode = MeasureSpec.getSize(heightMeasureSpec);
        int heightSize = MeasureSpec.getMode(heightMeasureSpec);

        if (heightMode == MeasureSpec.EXACTLY){
            //MeasureSpec.EXACTLY表示精确测量，包括具体数值与match_parent
            //父布局指定了具体的宽度
            height = heightSize;
        } else if (widthMode == MeasureSpec.AT_MOST) { //MeasureSpec.AT_MOST表示自适应，主要是wrap_content
            //父布局指定了最大宽度，如指定最大宽度为300
            height = Math.min(400,heightSize);
        } else if (widthMode==MeasureSpec.UNSPECIFIED){
            //MeasureSpec.UNSPECIFIED表示未指定限制
            height = 400;//直接由自己确定
        }

        //设置测量尺寸，注意我们也会在外部（xml中）设置尺寸，但最终在onMeasure中用setMeasureDimeasion设置尺寸
        setMeasuredDimension(width,height);
    }


    /**
     *onDraw用于绘画view的方法
     * @param canvas 画布
     * 1.view第一次显示在屏幕时调用
     * 2.view需要刷新时调用
     *注意:在构造函数中初始化画笔
     */
    @Override
    protected void onDraw(@NonNull Canvas canvas) {
        super.onDraw(canvas);

        //1.画直线
        canvas.drawLine(100,100,200,200,mpaint);
        canvas.drawLines(new float[]{
                600,300,700,200,
                500,300,200,700},mpaint);
        //2.画矩形
        canvas.drawRect(300,300,700,700,mpaint);
        //圆角矩形
        canvas.drawRoundRect(800,800,1000,1000,100,100,mpaint);




    }
}
