using System;

namespace DoAnCSharp.Models
{
    public class NhanVien
    {
        public string MaNhanVien { get; set; }
        public string HoTen { get; set; }
        public string Sdt { get; set; }
        public bool GioiTinh { get; set; }
        public string DiaChi { get; set; }
        public string ChucVu { get; set; }
        public string TenTaiKhoan { get; set; }
        public string MatKhau { get; set; }
        public bool TinhTrang { get; set; }
        public DateTime NgaySinh { get; set; }
        
        // Aliases for compatibility
        public string MaNV { get => MaNhanVien; set => MaNhanVien = value; }
        public string SoDT { get => Sdt; set => Sdt = value; }
        public string TenTK { get => TenTaiKhoan; set => TenTaiKhoan = value; }

        public NhanVien()
        {
        }

        public NhanVien(string maNhanVien, string hoTen, string sdt, bool gioiTinh, 
            string diaChi, string chucVu, string tenTaiKhoan, string matKhau, 
            bool tinhTrang, DateTime ngaySinh)
        {
            MaNhanVien = maNhanVien;
            HoTen = hoTen;
            Sdt = sdt;
            GioiTinh = gioiTinh;
            DiaChi = diaChi;
            ChucVu = chucVu;
            TenTaiKhoan = tenTaiKhoan;
            MatKhau = matKhau;
            TinhTrang = tinhTrang;
            NgaySinh = ngaySinh;
        }

        public string GioiTinhText => GioiTinh ? "Nam" : "Nữ";
        public string TinhTrangText => TinhTrang ? "Đang làm" : "Nghỉ việc";
    }
}
