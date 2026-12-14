package com.ferzinho.alyaicons;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        TextView tv = new TextView(this);
        tv.setText("Alya Icon Pack instalado. Selecciona este pack en Lawnchair.");
        tv.setPadding(48, 96, 48, 48);
        setContentView(tv);
    }
}
