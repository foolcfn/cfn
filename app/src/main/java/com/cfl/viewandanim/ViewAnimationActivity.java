package com.cfl.viewandanim;

import android.graphics.drawable.AnimationDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.view.animation.RotateAnimation;
import android.view.animation.ScaleAnimation;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ViewAnimationActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_view_animation);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        ImageView imageView = findViewById(R.id.view_anim);
        ImageView imageView2 = findViewById(R.id.view_anim2);

        //补间动画,动作被加载
        Animation animation = AnimationUtils.loadAnimation(this, R.anim.anim_view_tween);
        //启动一个动画，注意这里的动画不再是图片帧的流动，而是图片的动作,所以是在原图片的基础上加的

        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                imageView.startAnimation(animation);
            }
        });

        //java代码创建动画
        AnimationSet animationSet = new AnimationSet(true);

        //透明度
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f,0.5f);
        alphaAnimation.setDuration(1000);

        //缩放
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f,2.0f,1.0f,2.0f,Animation.RELATIVE_TO_SELF,0.5f,Animation.RELATIVE_TO_SELF,0.5f);//相对于自身的50%位置
        scaleAnimation.setDuration(1000);
        scaleAnimation.setStartOffset(1000);//延迟

        //位移
        TranslateAnimation translateAnimation = new TranslateAnimation(30f,-80f,30f,300f);
        translateAnimation.setDuration(1000);

        //旋转
        RotateAnimation rotateAnimation = new RotateAnimation(0f,350f,Animation.RELATIVE_TO_SELF,0.5f,Animation.RELATIVE_TO_SELF,0.5f);
        rotateAnimation.setDuration(1000);
        rotateAnimation.setStartOffset(1000);
        rotateAnimation.setRepeatCount(3);//重复次数
        rotateAnimation.setRepeatMode(Animation.REVERSE);//重复模式

        animationSet.addAnimation(alphaAnimation);
        animationSet.addAnimation(rotateAnimation);
        animationSet.addAnimation(translateAnimation);
        animationSet.addAnimation(scaleAnimation);
        //图片关联动画
        imageView2.startAnimation(animationSet);


        animationSet.setAnimationListener(new Animation.AnimationListener() {
            @Override
            public void onAnimationStart(Animation animation) {
                //开始执行
            }

            @Override
            public void onAnimationEnd(Animation animation) {
                //结束执行
            }

            @Override
            public void onAnimationRepeat(Animation animation) {
                //重复执行
            }
        });

    }


}