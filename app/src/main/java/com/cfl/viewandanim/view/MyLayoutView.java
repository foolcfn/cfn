package com.cfl.viewandanim.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;

public class MyLayoutView extends ViewGroup {

    private int width = 0;
    private int height = 0;


    public MyLayoutView(Context context) {
        super(context);
    }

    public MyLayoutView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    /**
     * 决定当前的布局位置
     *
     * @param changed 当前布局的尺寸位置是否发生变化，如果返回true说明需要重新布局
     * @param l       当前 view 左边界相对于父容器的x坐标
     * @param t       当前 view 上边界相对于父容器的y坐标
     * @param r       当前 view 右边界相对于父容器的x坐标
     * @param b       当前 view 下边界相对于父容器的y坐标
     */
    @Override
    protected void onLayout(boolean changed, int l, int t, int r, int b) {
        int left = 0;
        int top = 0;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == GONE) {
                continue;
            }
            int width1 = childAt.getWidth();
            int height1 = childAt.getHeight();
            //实际还是在layout(viewGroup)布局中确定子view的位置
            childAt.layout(left, top, left + width1, height1 + top);//相对于布局而言
            left += width1;
        }

    }

    /*
       1.容器的自定义view除了决定自身的测量模式和大小外 2.还需要考虑子控件的
     */
    @Override
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        //获取子控件的view作循环处理
        for (int i = 0; i < getChildCount(); i++) {
            //在循环中获取子控件
            View childAt = getChildAt(i);
            //控件完全不可见
            if (childAt.getVisibility() == GONE) {
                continue;
            }
            //如果子控件可见，让子View开始测量，不会考虑margin
            //只有调用该方法，子控件才会显现，因为在measureChild中才会调用onMeasure(),才有子控件的宽高
            measureChild(childAt, widthMeasureSpec, heightMeasureSpec);//模式、大小由父布局决定（widthMeasureSpec，heightMeasureSpec）
            width += childAt.getWidth();
            height += childAt.getHeight();
        }
        //决定当前viewGroup的模式宽高
        //根据实际的宽高尺寸与测量模式，传入宽高
        //使用resolveSize（）是因为该方法基本就是之前view 中定义模式宽高的那套逻辑的封装
        setMeasuredDimension(resolveSize(width, widthMeasureSpec), resolveSize(height, heightMeasureSpec));
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent ev) {
        return super.dispatchTouchEvent(ev);
    }
}
