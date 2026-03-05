using System;

namespace DoAnCSharp.Models
{
    public class DatVe
    {
        public int MaDatVe { get; set; }
        public string MaNhanVien { get; set; }
        public string MaKhachHang { get; set; }
        public int MaSuatChieu { get; set; }
        public DateTime NgayDat { get; set; }
        public TimeSpan GioDat { get; set; }
        public decimal TongTien { get; set; }
        
        // Alias for compatibility
        public string MaKH { get => MaKhachHang; set => MaKhachHang = value; }

        public DatVe()
        {
        }

        public DatVe(int maDatVe, string maNhanVien, string maKhachHang, int maSuatChieu, 
            DateTime ngayDat, TimeSpan gioDat, decimal tongTien)
        {
            MaDatVe = maDatVe;
            MaNhanVien = maNhanVien;
            MaKhachHang = maKhachHang;
            MaSuatChieu = maSuatChieu;
            NgayDat = ngayDat;
            GioDat = gioDat;
            TongTien = tongTien;
        }
    }
}
