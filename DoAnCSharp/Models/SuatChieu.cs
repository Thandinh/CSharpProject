using System;

namespace DoAnCSharp.Models
{
    public class SuatChieu
    {
        public int MaSuatChieu { get; set; }
        public DateTime NgayChieu { get; set; }
        public TimeSpan GioBatDau { get; set; }
        public string MaPhong { get; set; }
        public string MaPhim { get; set; }
        
        // Aliases for compatibility
        public string MaPhongChieu { get => MaPhong; set => MaPhong = value; }
        public TimeSpan GioChieu { get => GioBatDau; set => GioBatDau = value; }

        public SuatChieu()
        {
        }

        public SuatChieu(int maSuatChieu, DateTime ngayChieu, TimeSpan gioBatDau, 
            string maPhong, string maPhim)
        {
            MaSuatChieu = maSuatChieu;
            NgayChieu = ngayChieu;
            GioBatDau = gioBatDau;
            MaPhong = maPhong;
            MaPhim = maPhim;
        }
    }
}
