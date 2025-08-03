package com.cfl.viewandanim;

import static android.icu.text.Transliterator.REVERSE;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
/*
        ObjectAnimtor只是ProperAnimator的一层封装
 */
public class ObjectAnimationActivity extends AppCompatActivity {
    private ImageView imageView1;
    private ImageView imageView2;
    private ImageView imageView3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_object_animation);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        imageView1 = findViewById(R.id.obj_image1);
        imageView2 = findViewById(R.id.obj_image2);
        imageView3 = findViewById(R.id.obj_image3);

        imageView1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ObjectAnimator alpha = ObjectAnimator.ofFloat(imageView1, "alpha", 0f, 1f);
                alpha.setDuration(1000);
                ObjectAnimator rotation = ObjectAnimator.ofFloat(imageView1, "rotation", 0f, 360f);
                rotation.setDuration(1000);
                rotation.setRepeatCount(3);
                rotation.setRepeatMode(ValueAnimator.RESTART);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(alpha,rotation);
                animatorSet.setDuration(1000);
            }
        });


        //对于非view类型的ValueAnimtor也可以进行操作
        imageView2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

            }
        });

        imageView3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

            }
        });

    }
}