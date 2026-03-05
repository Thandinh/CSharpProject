using System;

namespace DoAnCSharp.Models
{
    public class KhachHang
    {
        public string Sdt { get; set; }
        public string HoTen { get; set; }
        public bool GioiTinh { get; set; }
        public string DiaChi { get; set; }
        public DateTime NgaySinh { get; set; }
        
        // Alias for compatibility
        public string SoDT { get => Sdt; set => Sdt = value; }

        public KhachHang()
        {
        }

        public KhachHang(string sdt, string hoTen, bool gioiTinh, string diaChi, DateTime ngaySinh)
        {
            Sdt = sdt;
            HoTen = hoTen;
            GioiTinh = gioiTinh;
            DiaChi = diaChi;
            NgaySinh = ngaySinh;
        }

        public string GioiTinhText => GioiTinh ? "Nam" : "Nữ";
    }
}
