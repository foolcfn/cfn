package com.cfl.viewandanim.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Log;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public class MyTouchView extends View {
    private int width;
    private int height;
    private int mX;
    private int mY;
    private Paint mPaint;
    private String mText;
    private long mLastTime = 0;
    private float mDownY;
    private static final long TIME_INTERVAL = 200;
    private static final String TAG = "MyTouchView";
    private GestureDetector gestureDetector;

    public MyTouchView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
    }

    public MyTouchView(Context context) {
        super(context);
        setBackgroundColor(Color.RED);
        initPaint();
        //手势辅助器
        gestureDetector = new GestureDetector(new GestureDetector.SimpleOnGestureListener(){

            //大部分手势都是基于点击之后的所以必须实现onDown
            @Override
            public boolean onDown(@NonNull MotionEvent e) {
                return true;
            }

            //直接使用手势检测器，监听到双击手势直接使用该方法
            @Override
            public boolean onDoubleTap(@NonNull MotionEvent e) {
                mText = "双击手势";
                return true;
            }

            @Override
            public boolean onScroll(@Nullable MotionEvent e1, @NonNull MotionEvent e2, float distanceX, float distanceY) {
                if (distanceY>0){
                    mText = "上划手势";
                }
                return true;
            }
        });
    }

    private void initPaint() {
        mPaint = new Paint();
        mPaint.setColor(Color.BLACK);
        mPaint.setAntiAlias(true);
        mPaint.setTextAlign(Paint.Align.CENTER);
        mPaint.setStyle(Paint.Style.FILL);
        mPaint.setTextSize(40);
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

    @Override
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        mX = w / 2;
        mY = h / 2;
    }

    @Override
    protected void onDraw(@NonNull Canvas canvas) {
        super.onDraw(canvas);
        mText = "触摸事件";
        canvas.drawText(mText, mX, mY, mPaint);
    }


    /*
        如果返回的是ture,则说明由当前的View处理当前的Touch事件
        如果返回的是false，则说明由View的父类来处理Touch,View本身不处理，如果都不处理，最后可能无效
     */
//    @Override
//    public boolean onTouchEvent(MotionEvent event){
//        //得到触摸事件的行为
//        int action = event.getAction();
//        //获得相对于view的坐标
//        float x = event.getX();
//        float y = event.getY();
//        //获得相对于屏幕的坐标
////        float rawX = event.getRawX();
//
//        switch (action){
//            //按下
//            case MotionEvent.ACTION_DOWN:
//                Log.i(TAG, "onTouchEvent: "+x+","+y);
//                break;
//            //移动
//            case MotionEvent.ACTION_MOVE:
//                Log.i(TAG, "onTouchEvent: "+x+","+y);
//                break;
//            //抬起
//            case MotionEvent.ACTION_UP:
//                Log.i(TAG, "onTouchEvent: "+x+","+y);
//                break;
//            //取消
//            case MotionEvent.ACTION_CANCEL:
//                Log.i(TAG, "onTouchEvent: "+x+","+y);
//                break;
//            default:
//                Log.i(TAG, "onTouchEvent: "+x+","+y);
//                break;
//        }
//        return true;
//    }

    /*
        捕捉用户双击效果
     */

//    @Override
//    public boolean onTouchEvent(MotionEvent event) {
//
//        int action = event.getAction();
//        float x = event.getX();
//        float y = event.getY();
//        if (action == MotionEvent.ACTION_DOWN) {
//            //当次点击的时间
//            long currentTimeMillis = System.currentTimeMillis();
//            if (currentTimeMillis - mLastTime <= TIME_INTERVAL) {
//                mText = "我被双击了";
//                invalidate();
//                Log.i(TAG, "onTouchEvent: " + mText);
//            }
//            mLastTime = currentTimeMillis;
//        }
//        return true;
//    }

    /*
       实现上划手势
     */

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        int action = event.getAction();
        switch (action) {
            case MotionEvent.ACTION_DOWN:
                mDownY = event.getY();
                Log.i(TAG, "onTouchEvent: " + mDownY);
                return true;
            case MotionEvent.ACTION_MOVE:
                float moveY = event.getY();
                if (mDownY - moveY >= 300) {
                    mText = "上划成功";
                    invalidate();
                    Log.i(TAG, "onTouchEvent: " + moveY);
                }
                return true;
            case MotionEvent.ACTION_UP:
                return true;
            case MotionEvent.ACTION_CANCEL:
                return false;
            default:
                return false;
        }
    }

    //从父类传递的分发事件到子类
    @Override
    public boolean dispatchTouchEvent(MotionEvent event) {
        return super.dispatchTouchEvent(event);
    }
    /*
        手势辅助 GestureDetector
     */

    //注意上面只是创建一个手势检测器但位于MyTouchView组件关联，此处直接关联
//    @Override
//    public boolean onTouchEvent(MotionEvent event) {
//        return super.onTouchEvent(event)||gestureDetector.onTouchEvent(event);
//    }
}
