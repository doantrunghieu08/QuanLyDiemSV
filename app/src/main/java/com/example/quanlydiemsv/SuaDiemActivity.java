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

public class SuaDiemActivity  extends AppCompatActivity {
    private EditText edtTenSinhVien;
    private EditText edtTenMonHoc;
    private EditText edtDiemCC;
    private  EditText edtDiemKT;

    private  EditText edtDiemThi;

    private Button btnSuaDiem;

    private ImageView imgSV;
    private Button btnThoat;

    private String  selectedImagePath = "";

    int pos = -1;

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
        setContentView(R.layout.suadiem_activity);
        loadControl();
        btnThoat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
        Intent intent = getIntent();
        if(intent.hasExtra("DL_SinhVien")){
            SinhVien sinhVien = (SinhVien) intent.getSerializableExtra("DL_SinhVien");
            if(sinhVien != null){
                edtTenSinhVien.setText(sinhVien.getTenSV());
                edtTenMonHoc.setText(sinhVien.getTenMonHoc());
                edtDiemCC.setText(String.valueOf(sinhVien.getDiemChuyenCan()));
                edtDiemKT.setText(String.valueOf(sinhVien.getDiemKT()));
                edtDiemThi.setText(String.valueOf(sinhVien.getDiemThi()));
                selectedImagePath = sinhVien.getAvatar();
                if (selectedImagePath != null && !selectedImagePath.isEmpty()) {
                    Glide.with(this).load(selectedImagePath).circleCrop().into(imgSV);
                }

            }
        }

        if (intent.hasExtra("POS")){
            pos = intent.getIntExtra("POS", -1);
        }
        imgSV.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
                intent.addCategory(Intent.CATEGORY_OPENABLE);
                intent.setType("image/*");
                pickImageLauncher.launch(intent);
            }
        });
        btnSuaDiem.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SinhVien sinhVien = MainActivity.sinhViens.get(pos);
                int id = sinhVien.getId();

                SinhVien sinhVienDaSua = new SinhVien(id,
                        edtTenSinhVien.getText().toString(),
                        edtTenMonHoc.getText().toString(),
                        Float.parseFloat(edtDiemCC.getText().toString()),
                        Float.parseFloat(edtDiemKT.getText().toString()),
                        Float.parseFloat(edtDiemThi.getText().toString()),
                        selectedImagePath);
                db.suaThongTin(sinhVienDaSua);
                Toast.makeText(SuaDiemActivity.this, "Sửa sản phẩm thành công", Toast.LENGTH_SHORT).show();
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
        btnSuaDiem = findViewById(R.id.btnLuu);
        btnThoat = findViewById(R.id.btnHuy);
        imgSV = findViewById(R.id.imgAvatar);
    }
}
