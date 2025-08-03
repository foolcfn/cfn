package com.cfl.viewandanim.view;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.MutableLiveData;

import com.cfl.viewandanim.R;
import com.ls.customviewbyjavaproject.BrokenLineView;

import java.util.ArrayList;

public class BrokenActivity extends AppCompatActivity {
    private BrokenLineView brokenLineView;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_broken);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        //未规定坐标轴之前 （700,1000）
        ArrayList data = new ArrayList();
        data.add(new BrokenLineView.Coordinate(359, 678, 5, false));
        data.add(new BrokenLineView.Coordinate(563, 348, 5, false));
        data.add(new BrokenLineView.Coordinate(139, 238, 5, false));
        data.add(new BrokenLineView.Coordinate(562, 478, 5, false));
        data.add(new BrokenLineView.Coordinate(649, 255, 5, false));
        brokenLineView = findViewById(R.id.broken);
        brokenLineView.setData(data);
    }

}