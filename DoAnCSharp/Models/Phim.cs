namespace DoAnCSharp.Models
{
    public class Phim
    {
        public string MaPhim { get; set; }
        public string TenPhim { get; set; }
        public string TheLoai { get; set; }
        public string DaoDien { get; set; }
        public string QuocGia { get; set; }
        public int NamPhatHanh { get; set; }
        public string MoTa { get; set; }
        public int ThoiLuong { get; set; }

        public Phim()
        {
        }

        public Phim(string maPhim, string tenPhim, string theLoai, string daoDien, 
            string quocGia, int namPhatHanh, string moTa, int thoiLuong)
        {
            MaPhim = maPhim;
            TenPhim = tenPhim;
            TheLoai = theLoai;
            DaoDien = daoDien;
            QuocGia = quocGia;
            NamPhatHanh = namPhatHanh;
            MoTa = moTa;
            ThoiLuong = thoiLuong;
        }

        public override string ToString()
        {
            return TenPhim;
        }
    }
}
