package com.cfl.viewandanim.view;

import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.cfl.viewandanim.R;

import java.util.ArrayList;

public class View3Activity extends AppCompatActivity {
    private ArrayList<PieView.PieData> mData;
    private PieView pieView;
    private static final String TAG = "View3Activity";



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_view3);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        mData = new ArrayList<>();
        mData.add(new PieView.PieData(30, Color.RED));
        mData.add(new PieView.PieData(40, Color.GREEN));
        mData.add(new PieView.PieData(20, Color.GRAY));
        mData.add(new PieView.PieData(10, Color.BLUE));

        pieView = findViewById(R.id.my_pieview);
        pieView.setMdatas(mData);
        CheckBox checkBox =  findViewById(R.id.pie_checkbox);
        checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                isChecked = !isChecked;
                //根据勾选状态决定是否展示文本标签
                    pieView.setCheck(isChecked);
                    Log.i(TAG, "onCheckedChanged: "+isChecked);

            }
        });
    }
}