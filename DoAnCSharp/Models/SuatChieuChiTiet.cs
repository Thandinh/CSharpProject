using System;

namespace DoAnCSharp.Models
{
    public class SuatChieuChiTiet
    {
        public int MaSuatChieu { get; set; }
        public DateTime NgayChieu { get; set; }
        public TimeSpan GioBatDau { get; set; }
        public string MaPhim { get; set; }
        public string TenPhim { get; set; }
        public string DaoDien { get; set; }
        public int ThoiLuong { get; set; }
        public string MoTa { get; set; }
        public string MaPhong { get; set; }
        public string TenPhong { get; set; }

        public SuatChieuChiTiet()
        {
        }

        public SuatChieuChiTiet(int maSuatChieu, DateTime ngayChieu, TimeSpan gioBatDau,
            string maPhim, string tenPhim, string daoDien, int thoiLuong, string moTa,
            string maPhong, string tenPhong)
        {
            MaSuatChieu = maSuatChieu;
            NgayChieu = ngayChieu;
            GioBatDau = gioBatDau;
            MaPhim = maPhim;
            TenPhim = tenPhim;
            DaoDien = daoDien;
            ThoiLuong = thoiLuong;
            MoTa = moTa;
            MaPhong = maPhong;
            TenPhong = tenPhong;
        }
    }
}
