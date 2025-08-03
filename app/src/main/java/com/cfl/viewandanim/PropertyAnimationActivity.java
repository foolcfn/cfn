package com.cfl.viewandanim;

import android.animation.ValueAnimator;
import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.animation.BounceInterpolator;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class PropertyAnimationActivity extends AppCompatActivity {
    private static final String TAG = "PropertyAnimationActivi";
    private ImageView imageView1;
    private ImageView imageView2;
    private ImageView imageView3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_property_animation);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        imageView1 = findViewById(R.id.pro_image1);
        imageView2 = findViewById(R.id.pro_image2);
        imageView3 = findViewById(R.id.pro_image3);

        imageView1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //TODO:这里是属性动画指定浮点数的变化
                //设置动画，ValueAnimator是属性动画的一种
                ValueAnimator valueAnimator = ValueAnimator.ofFloat(0f, 1f);
                valueAnimator.setDuration(1000);
                //添加属性动画的监听
                //该方法监听属性的变化,即属性变化时调用该方法
                valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                    @Override
                    public void onAnimationUpdate(@NonNull ValueAnimator animation) {
                        float animatedValue = (float) animation.getAnimatedValue();//这个方法得到数值调用
                        imageView1.setAlpha(animatedValue);
                        Log.i(TAG, "onAnimationUpdate: ");
                    }
                });
                //动画的标准步骤 -- 启动
                valueAnimator.start();
            }
        });
        //Animation表示补间动画，Animitor表示属性动画
        imageView2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ValueAnimator valueAnimator = ValueAnimator.ofArgb(Color.RED,Color.BLUE);
                valueAnimator.setDuration(2*1000);

                valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                    @Override
                    public void onAnimationUpdate(@NonNull ValueAnimator animation) {
                        int value = (int)animation.getAnimatedValue();
                        imageView2.setBackgroundColor(value);
                    }
                });
                valueAnimator.start();
            }
        });

        imageView3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ValueAnimator valueAnimator = ValueAnimator.ofFloat(0,1000);
                valueAnimator.setDuration(2000);
                valueAnimator.setInterpolator(new BounceInterpolator());//配置插值器,弹跳效果
                valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                    @Override
                    public void onAnimationUpdate(@NonNull ValueAnimator animation) {
                        float y = (float)animation.getAnimatedValue();
                        imageView3.setTranslationY(y);
                    }
                });
                valueAnimator.start();
            }
        });




    }
}