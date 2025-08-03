package com.cfl.viewandanim.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.ArrayList;

public class PieView extends View {

    private int width;
    private int height;
    private int mWidth;
    private int mHeight;
    private ArrayList<PieData> mdatas;
    private float mStartAngle = 0; //当前的起始角
    private float mRadiu;   //半径
    private RectF mrectF;//弧形区域，绘制弧形图的底层
    private Paint mpaint;
    private Boolean isCheck = true;
    private PieData mSelectPie;
    private float mMaxRadiu;
    private GestureDetector gestureDetector = new GestureDetector(new GestureDetector.SimpleOnGestureListener() {
        @Override
        public boolean onDown(@NonNull MotionEvent e) {
            return true;
        }

        @Override
        public boolean onDoubleTap(@NonNull MotionEvent e) {
            //获得点击的坐标
            float x = e.getX();
            float y = e.getY();
            //判断它属于哪个扇形区域
            checkIfInsideSlice(x, y);


            return true;
        }
    });
    private RectF mMaxRect;
    private int textSize;

    /*
    判断它属于哪个扇形区域
     */
    private void checkIfInsideSlice(float x, float y) {

        float dx = x - mWidth / 2f;
        float dy = y - mHeight / 2f;
        //1.使用Math.atan2(dy,dx)判断出x轴与点击点与圆心连线的夹角度数（弧度制）
        //2.Math.toDegrees()将弧度制转换成角度制
        float angle = (float) Math.toDegrees(Math.atan2(dy, dx));
        //此处转换后的角度在-180~180之间
        if (angle < 0) {
            angle += 360;
        }

        //开始计算关联哪个弧形区域
        float currentStartAngle = mStartAngle;
        for (PieData pieData : mdatas) {
            float currentEndAngle = currentStartAngle + pieData.getAngle();
            if (angle >= currentStartAngle && angle < currentEndAngle) {
                //表示匹配成功，找到点击的位置区域所属扇形图
                if (mSelectPie == pieData) {
                    //说明已经选择过，再次点击取消
                    mSelectPie = null;
                } else {
                    mSelectPie = pieData;
                }
                invalidate();
                return;
            }
            currentStartAngle = currentEndAngle;
        }


    }


    public void setCheck(Boolean check) {
        isCheck = check;
        //如果不刷新视图，就不会再次执行onDraw，之后传入的数据就不会再图中显示
        invalidate();//主线程-刷新控件视图
//        postInvalidate();//子线程 - 刷新控件视图
    }

    public void setCurrentStartAngle(float currentStartAngle) {
        this.mStartAngle = currentStartAngle;
        invalidate();
    }

    public ArrayList<PieData> getMdatas() {
        return mdatas;
    }

    public void setMdatas(ArrayList<PieData> mdatas) {
        //过关斩将思路
        if (mdatas == null && mdatas.isEmpty()) {
            return;
        }
        this.mdatas = mdatas;
        //对传入的数据进行进一步处理，初始化符合要求的数据
        initData(mdatas);
        invalidate();
    }

    public void initPaint() {
        mpaint = new Paint();
        mpaint.setStyle(Paint.Style.FILL);
        mpaint.setAntiAlias(true);
    }


    /**
     * 处理数据
     */
    private void initData(ArrayList<PieData> mdatas) {
        float sumValue = 0;
        for (int i = 0; i < mdatas.size(); i++) {
            PieData pieData = mdatas.get(i);
            float value = pieData.getValue();
            sumValue += value;
        }
        for (int i = 0; i < mdatas.size(); i++) {
            PieData pieData = mdatas.get(i);
            float percent = pieData.getValue() / sumValue;
            pieData.setPercent(percent);
            pieData.setAngle(percent * 360);
        }
    }

    public PieView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
    }

    public PieView(Context context) {
        super(context);
    }


    @Override
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {

        int widthMode = MeasureSpec.getMode(widthMeasureSpec);
        int widthSize = MeasureSpec.getSize(widthMeasureSpec);

        if (widthMode == MeasureSpec.EXACTLY) {
            width = widthSize;
        } else if (widthMode == MeasureSpec.AT_MOST) {
            width = Math.min(600, widthSize);
        } else {
            width = 600;
        }

        int heightMode = MeasureSpec.getMode(heightMeasureSpec);
        int heightSize = MeasureSpec.getSize(heightMeasureSpec);

        if (heightMode == MeasureSpec.EXACTLY) {
            height = heightSize;
        } else if (widthMode == MeasureSpec.AT_MOST) {
            height = Math.min(400, heightSize);
        } else {
            height = 600;
        }
        setMeasuredDimension(width, height);
    }

    /**
     * 当view的大小发生改变时执行该方法
     * 方法的执行顺序： onMeasure -> onSizeChanged -> onDraw
     *
     * @param w    Current width of this view.
     * @param h    Current height of this view.
     * @param oldw Old width of this view.
     * @param oldh Old height of this view.
     */
    @Override
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        //实时记录宽高
        mWidth = w;
        mHeight = h;
        //由于onSizeChanged只有在view大小发生改变时才调用，不同于onDraw的画面变动时就刷新，故计算等消耗性能的操作尽量放到onSizeChanged
        //onDraw尽量只画图
        mRadiu = (float) (Math.min(mHeight / 2, mWidth / 2) * 0.8);//指明半径
        mrectF = new RectF(-mRadiu, -mRadiu, mRadiu, mRadiu);

        mMaxRadiu = (float) (Math.min(mHeight / 2, mWidth / 2) * 0.9);
//        postInvalidate();
        mMaxRect = new RectF(-mMaxRadiu, -mMaxRadiu, mMaxRadiu, mMaxRadiu);
        initPaint();


    }

    @Override
    protected void onDraw(@NonNull Canvas canvas) {
        super.onDraw(canvas);
        if (mdatas == null && mdatas.isEmpty()) {
            return;
        }
        //转移画布的原点（原原点在左上角->中心）
        canvas.translate(mWidth / 2, mHeight / 2);//转移到画布中心
        float currentStartAngle = mStartAngle;//指定当前角度
        for (int i = 0; i < mdatas.size(); i++) {
            PieData pieData = mdatas.get(i);
            int color = pieData.getColor();
            mpaint.setColor(color);

            RectF rectF;
            float radiu;

            //判断当前区域是选中区域还是未选中区域，有不同的表示
            if(pieData == mSelectPie){
                rectF = mMaxRect;
                radiu = mMaxRadiu;
                textSize = 60;
            }else {
                rectF = mrectF;
                radiu = mRadiu;
                textSize = 40;
            }
            //画弧形图
            canvas.drawArc(rectF, currentStartAngle, pieData.getAngle(), true, mpaint);//开始角度，摇摆角度sweepAngle

            if (isCheck) {
                //进行某种换算，计算每个扇形区域的中心位置，绘画文本
                float textAngle = (currentStartAngle + pieData.getAngle() / 2);
                float textRadia = (float) 0.6 * mRadiu;
                float x = (float) (textRadia * Math.cos(Math.toRadians(textAngle)));//文本x坐标1
                float y = (float) (textRadia * Math.sin(Math.toRadians(textAngle)));//文本y坐标

                mpaint.setColor(Color.BLACK);
                mpaint.setTextSize(textSize);
                mpaint.setTextAlign(Paint.Align.CENTER);
                String text = String.format("%.1f%%", pieData.getPercent() * 100);
                canvas.drawText(text, x, y, mpaint);
            }
            currentStartAngle += pieData.getAngle();

        }

    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        return super.onTouchEvent(event) || gestureDetector.onTouchEvent(event);
    }

    //静态内部类，此处实际就是另一个类，只是要体现PieView与他的关系
    public static class PieData {

        private float value;//实际数值
        private float angle;//角度
        private int color;
        private float percent;//百分比

        public PieData(int value, int color) {
            this.value = value;
            this.color = color;
        }

        public float getValue() {
            return value;
        }

        public void setValue(float value) {
            this.value = value;
        }

        public float getAngle() {
            return angle;
        }

        public void setAngle(float angle) {
            this.angle = angle;
        }

        public int getColor() {
            return color;
        }

        public void setColor(int color) {
            this.color = color;
        }

        public float getPercent() {
            return percent;
        }

        public void setPercent(float percent) {
            this.percent = percent;
        }
    }
}
