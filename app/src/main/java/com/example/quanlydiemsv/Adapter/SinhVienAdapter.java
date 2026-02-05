package com.example.quanlydiemsv.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.bumptech.glide.Glide;
import com.example.quanlydiemsv.Model.SinhVien;
import com.example.quanlydiemsv.R;

import java.text.DecimalFormat;
import java.util.List;

public class SinhVienAdapter extends ArrayAdapter {
    private Context context;
    private int layout;
    private List<SinhVien> sinhVienList;

    public SinhVienAdapter(@NonNull Context context, int resource, @NonNull List<SinhVien> objects) {
        super(context, resource, objects);
        this.context = context;
        this.layout = resource;
        this.sinhVienList = objects;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        // 1. Kiểm tra và khởi tạo View nếu chưa có
        if (convertView == null) {
            LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            convertView = inflater.inflate(layout, null);
        }

        // 2. Ánh xạ ID (Phải khớp với file item_sanpham.xml)
        TextView tvTenSV = convertView.findViewById(R.id.tvTenSinhVien);
        TextView tvTenMonHoc = convertView.findViewById(R.id.tvTenMonHoc);
        TextView tvDiemCK = convertView.findViewById(R.id.tvDiemCuoiKy);
        ImageView avatar = convertView.findViewById(R.id.imgAnhSV);

        // 3. Lấy dữ liệu
        SinhVien sinhVien = sinhVienList.get(position);

        if (sinhVien != null) {
            // Hiển thị tên
            tvTenSV.setText(sinhVien.getTenSV());

            // Hiển thị đơn vị
            tvTenMonHoc.setText("Môn học: " + sinhVien.getTenMonHoc());

            float tongDiem = (sinhVien.getDiemChuyenCan() + 3*sinhVien.getDiemKT() + 6*sinhVien.getDiemThi())/10;
            tvDiemCK.setText(String.valueOf(tongDiem));



            // Xử lý hình ảnh
            String path = sinhVien.getAvatar();
            // Phải check null trước khi check empty
            if (path != null && !path.isEmpty()) {
                Glide.with(context)
                        .load(path)
                        .placeholder(R.drawable.ic_camera_add) // Ảnh chờ
                        .error(R.drawable.ic_camera_add)       // Ảnh lỗi
                        .circleCrop()
                        .into(avatar);
            } else {
                // Nếu không có ảnh thì hiện ảnh mặc định
                avatar.setImageResource(R.drawable.ic_camera_add);
            }
        }

        return convertView;
    }
}
