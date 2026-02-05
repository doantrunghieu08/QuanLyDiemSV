package com.example.quanlydiemsv;

import android.content.Intent;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.quanlydiemsv.Adapter.SinhVienAdapter;
import com.example.quanlydiemsv.Database.DatabaseHelper;
import com.example.quanlydiemsv.Model.SinhVien;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private FloatingActionButton btnChuyenTrang;
    private ListView lvDiem;


    SinhVienAdapter adapter;

    public  static ArrayList<SinhVien> sinhViens = new ArrayList<>();

    DatabaseHelper db = new DatabaseHelper(this);
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        loadControl();
        adapter = new SinhVienAdapter(this, R.layout.sinhvien_item, sinhViens);
        lvDiem.setAdapter(adapter);
        adapter.notifyDataSetChanged();
        registerForContextMenu(lvDiem);
        btnChuyenTrang.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, ThemDiemActivity.class);
                startActivity(intent);
            }
        });


    }

    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);


        menu.setHeaderTitle("Chọn tác vụ");


        menu.add(0, 1, 0, "Xóa điểm");
        menu.add(0, 2, 0, "Sửa thông tin");
    }

    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {
        AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) item.getMenuInfo();
        int position = info.position;
        switch (item.getItemId()){
            case 1:
                xoaSinhVien(position);
                loadData();
                return true;
            case 2:
                suaDiem(position);
                loadData();
                return true;
            default:
                return super.onContextItemSelected(item);
        }

    }

    public void xoaSinhVien(int position){
        SinhVien sinhVien = sinhViens.get(position);
        db.xoaSinhVien(sinhVien.getId());
        adapter.notifyDataSetChanged();
    }

    public void suaDiem(int position){
        SinhVien sinhVien = sinhViens.get(position);
        Intent intent = new Intent(MainActivity.this, SuaDiemActivity.class);
        intent.putExtra("DL_SinhVien", sinhVien);
        intent.putExtra("POS", position);
        startActivity(intent);
    }


    public void loadControl(){
        btnChuyenTrang = findViewById(R.id.btnChuyenTrang);
        lvDiem = findViewById(R.id.lvDiem);

    }

    @Override
    protected void onResume() {
        super.onResume();
        loadData();
    }

    public void loadData(){
        sinhViens.clear();
        sinhViens.addAll(db.getAll());
        if(adapter != null){
            adapter.notifyDataSetChanged();
        }
    }

}