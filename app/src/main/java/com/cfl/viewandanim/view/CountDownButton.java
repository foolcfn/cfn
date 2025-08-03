package com.cfl.viewandanim.view;

import android.content.Context;
import android.graphics.Color;
import android.os.CountDownTimer;
import android.util.AttributeSet;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatTextView;

//只要继承了View就可以在xml声明，会出现对应的组件
public class CountDownButton extends AppCompatTextView {

    private long total_time = 60 *1000l;
    private long time_interval = 1000l;
    private String countdownText = "%d秒后重试";
    private CountDownTimer countDownTimer;

    public void setTime(long total_time,long time_interval){
        this.total_time = total_time;
        this.time_interval = time_interval;
    }


    //在java中new CountDownButton时会调用此
    public CountDownButton(@NonNull Context context) {
        super(context);
        init();
    }

    //标准的findviewById()时得到的CountDownButton由它创建
    public CountDownButton(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    //style时创建，一般用不上
    public CountDownButton(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init();
    }

    //重置，初始化
    public void init(){
        setEnabled(true);//可点击，重新启用按钮点击
        setTextColor(Color.BLUE);
        setText("获取验证码");
    }

    //点击后开始倒计时
    public void startCountDown(){

        setEnabled(false);//禁用点击按钮
        setTextColor(Color.GRAY);

        //TODO:安卓中提供倒计时服务的类，本质是android系统提供的时钟服务
        countDownTimer = new CountDownTimer(total_time,time_interval){
            //每过一秒执行一次该方法
            @Override
            public void onTick(long millisUntilFinished) {
                setText(String.format(countdownText,millisUntilFinished/1000));
            }

            //结束时执行
            @Override
            public void onFinish() {
                //初始化
               reset();
            }
        };
        //开启时钟倒计时
        countDownTimer.start();
    }

    public void reset(){
        if (countDownTimer!=null){
            countDownTimer.cancel();
        }
        setEnabled(true);//可点击，重新启用按钮点击
        setTextColor(Color.BLUE);
        setText("获取验证码");
    }
}
