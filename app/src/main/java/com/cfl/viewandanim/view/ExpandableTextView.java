package com.cfl.viewandanim.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.Nullable;

import com.cfl.viewandanim.R;

/**
 * TODO:组合控件 实现折叠textView
 */
public class ExpandableTextView extends LinearLayout {

    private Boolean textState = false;//折叠状态
    private TextView textView;
    private TextView toggleButton;


    public ExpandableTextView(Context context) {
        this(context, null);
    }

    public ExpandableTextView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
//        init();
        init(context,attrs);
    }

    public void setmText(String text) {
        textView.setText(text);

    }

    private void init() {
        //设置排布方向
        setOrientation(VERTICAL);
        textView = new TextView(getContext());//没有Activity无法创建环境，getContext()得到父类的环境
        LayoutParams layoutParams = new LayoutParams(LayoutParams.WRAP_CONTENT, LayoutParams.WRAP_CONTENT);
        textView.setLayoutParams(layoutParams);
        textView.setMaxLines(2);
        textView.setEllipsize(TextUtils.TruncateAt.END);//省略号表示多余的行
        addView(textView);//向LinearLayout中添加View

        //添加按钮
        toggleButton = new TextView(getContext());
        LayoutParams layoutParams1 = new LayoutParams(LayoutParams.WRAP_CONTENT, LayoutParams.WRAP_CONTENT);
        toggleButton.setLayoutParams(layoutParams1);
        toggleButton.setTextColor(Color.BLUE);
        toggleButton.setGravity(Gravity.RIGHT);
        toggleButton.setPadding(0, 0, 10, 0);
        toggleButton.setText("展开");
        addView(toggleButton);

        toggleButton.setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(View v) {
                textState = !textState;
                textView.setMaxLines(textState ? Integer.MAX_VALUE : 2);
                toggleButton.setText(textState ? "收起" : "展开");
            }
        });
    }

    /**
     *
     * @param context 环境
     * @param attr  属性
     * 注意这里必须传入context，因为想要获取attr中的属性必须通过context中的obtainStyledAttributes()获取样式属性
     */
    private void init(Context context, AttributeSet attr) {
        //设置排布方向
        setOrientation(VERTICAL);
        textView = new TextView(getContext());//没有Activity无法创建环境，getContext()得到父类的环境
        LayoutParams layoutParams = new LayoutParams(LayoutParams.WRAP_CONTENT, LayoutParams.WRAP_CONTENT);
        textView.setLayoutParams(layoutParams);
        textView.setMaxLines(2);
        textView.setEllipsize(TextUtils.TruncateAt.END);//省略号表示多余的行

        addView(textView);//向LinearLayout中添加View

        //添加按钮
        toggleButton = new TextView(getContext());
        LayoutParams layoutParams1 = new LayoutParams(LayoutParams.WRAP_CONTENT, LayoutParams.WRAP_CONTENT);
        toggleButton.setLayoutParams(layoutParams1);
        toggleButton.setTextColor(Color.BLUE);
        toggleButton.setGravity(Gravity.RIGHT);
        toggleButton.setPadding(0, 0, 10, 0);
        toggleButton.setText("展开");
        addView(toggleButton);

        toggleButton.setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(View v) {
                textState = !textState;
                textView.setMaxLines(textState ? Integer.MAX_VALUE : 2);
                toggleButton.setText(textState ? "收起" : "展开");
            }
        });

        if (attr != null) {
            //类型列表承接从context中获取的Attributes的样式
            TypedArray typedArray = context.obtainStyledAttributes(attr, R.styleable.ExpandableTextView);
            String text = typedArray.getString(R.styleable.ExpandableTextView_my_text);
            int color = typedArray.getColor(R.styleable.ExpandableTextView_my_color,Color.BLACK);
            float dimension = typedArray.getDimension(R.styleable.ExpandableTextView_my_textSize,16);

            textView.setText(text);
            textView.setTextColor(color);
            textView.setTextSize(dimension);

            typedArray.recycle();//类型列表要用完回收
        }

    }
}
