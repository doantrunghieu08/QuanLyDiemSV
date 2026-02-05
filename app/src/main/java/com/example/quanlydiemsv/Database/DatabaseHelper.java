package com.example.quanlydiemsv.Database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

import com.example.quanlydiemsv.Model.SinhVien;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {
    public static final String DATABASE_NAME = "QuanLySinhVien.db";
    public static final int DATABASE_VERSION = 1;

    public DatabaseHelper(@Nullable Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

//    private int id;
//    private String tenSV;
//
//    private String tenMonHoc;
//
//    private float diemChuyenCan;
//
//    private float diemKT;
//
//    private float diemThi;
//    private String avatar;

    private String sql  = "CREATE TABLE SinhVien(" +
            "id INTEGER PRIMARY KEY AUTOINCREMENT," +
            "TenSinhVien Text," +
            "TenMonHoc Text," +
            "DiemChuyenCan FLOAT," +
            "DiemKiemTra FLOAT," +
            "DiemThi FLOAT," +
            "ImageURL TEXT )";
    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(sql);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS SinhVien");
        onCreate(db);
    }

    public long themSinhVien(SinhVien ob){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("TenSinhVien", ob.getTenSV());
        values.put("TenMonHoc", ob.getTenMonHoc());
        values.put("DiemChuyenCan", ob.getDiemChuyenCan());
        values.put("DiemKiemTra", ob.getDiemKT());
        values.put("DiemThi", ob.getDiemThi());
        values.put("ImageURL", ob.getAvatar());
        try{
            long ketQua = db.insert("SinhVien", null, values);
            db.close();
            return ketQua;
        } catch (Exception e) {
            e.printStackTrace();
            db.close();
            return -1;
        }
    }

    public List<SinhVien> getAll(){
        SQLiteDatabase db = this.getReadableDatabase();
        ArrayList<SinhVien> sinhViens = new ArrayList<>();

        Cursor cursor = db.rawQuery("SELECT * FROM SinhVien", null);

        if (cursor != null && cursor.moveToFirst()){
            do {
                int maSV = cursor.getInt(0);
                String tenSV = cursor.getString(1);
                String tenMon = cursor.getString(2);
                float diemCC = cursor.getFloat(3);
                float diemKT = cursor.getFloat(4);
                float diemThi = cursor.getFloat(5);
                String ImagePath = cursor.getString(6);

                sinhViens.add(new SinhVien(maSV, tenSV,tenMon , diemCC, diemKT, diemThi, ImagePath));
            }
            while (cursor.moveToNext());
            cursor.close();
        }
        db.close();
        return sinhViens;
    }

    public long suaThongTin(SinhVien ob){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("TenSinhVien", ob.getTenSV());
        values.put("TenMonHoc", ob.getTenMonHoc());
        values.put("DiemChuyenCan", ob.getDiemChuyenCan());
        values.put("DiemKiemTra", ob.getDiemKT());
        values.put("DiemThi", ob.getDiemThi());
        values.put("ImageURL", ob.getAvatar());
        try{
            long ketQua = db.update("SinhVien", values,"id = ?", new String[]{String.valueOf(ob.getId())});
            db.close();
            return ketQua;
        } catch (Exception e) {
            e.printStackTrace();
            db.close();
            return -1;
        }
    }

    public long xoaSinhVien(int id){
        SQLiteDatabase db = this.getWritableDatabase();
        long ketQua = db.delete("Sinhvien", "id = ?", new String[]{String.valueOf(id)});
        db.close();
        return ketQua;
    }
}
