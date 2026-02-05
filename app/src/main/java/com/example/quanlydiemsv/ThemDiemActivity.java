package com.example.quanlydiemsv;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.bumptech.glide.Glide;
import com.example.quanlydiemsv.Database.DatabaseHelper;
import com.example.quanlydiemsv.Model.SinhVien;

public class ThemDiemActivity extends AppCompatActivity {

    private EditText edtTenSinhVien;
    private EditText edtTenMonHoc;
    private EditText edtDiemCC;
    private  EditText edtDiemKT;

    private  EditText edtDiemThi;

    private Button btnThemDiem;

    private ImageView imgSV;
    private Button btnThoat;

    private String  selectedImagePath = "";

    private DatabaseHelper db = new DatabaseHelper(this);
    private final ActivityResultLauncher<Intent> pickImageLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == RESULT_OK && result.getData() != null){
                    Uri imageUri = result.getData().getData();
                    if (imageUri != null){
                        try{
                            getContentResolver().takePersistableUriPermission(
                                    imageUri,
                                    Intent.FLAG_GRANT_READ_URI_PERMISSION
                            );
                        }
                        catch (SecurityException e){
                            e.printStackTrace();
                        }

                        selectedImagePath = imageUri.toString();

                        Glide.with(this)
                                .load(imageUri)
                                .circleCrop()
                                .into(imgSV);
                    }
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.themdiem_activity);
        loadControl();
        imgSV.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
                intent.addCategory(Intent.CATEGORY_OPENABLE);
                intent.setType("image/*");
                pickImageLauncher.launch(intent);
            }
        });
        btnThemDiem.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String tenSV = edtTenSinhVien.getText().toString();
                String tenMH = edtTenMonHoc.getText().toString();
                float diemCC = Float.parseFloat(edtDiemCC.getText().toString());
                float diemKT = Float.parseFloat(edtDiemKT.getText().toString());
                float diemThi = Float.parseFloat(edtDiemThi.getText().toString());
                SinhVien sinhVien = new SinhVien(tenSV, tenMH, diemCC, diemKT, diemThi, selectedImagePath);
                db.themSinhVien(sinhVien);
                Toast.makeText(ThemDiemActivity.this, "Thêm điểm thành công", Toast.LENGTH_SHORT).show();
                finish();
            }
        });
        btnThoat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }

    public void loadControl(){
        edtTenSinhVien = findViewById(R.id.edtTenSinhVien);
        edtTenMonHoc = findViewById(R.id.edtTenMonHoc);
        edtDiemCC = findViewById(R.id.edtDiemCC);
        edtDiemKT = findViewById(R.id.edtDiemKT);
        edtDiemThi = findViewById(R.id.edtThi);
        btnThemDiem = findViewById(R.id.btnLuu);
        btnThoat = findViewById(R.id.btnHuy);
        imgSV = findViewById(R.id.imgAvatar);
    }
}
