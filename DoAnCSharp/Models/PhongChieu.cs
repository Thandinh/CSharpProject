namespace DoAnCSharp.Models
{
    public class PhongChieu
    {
        public string MaPhong { get; set; }
        public string TenPhong { get; set; }

        public PhongChieu()
        {
        }

        public PhongChieu(string maPhong, string tenPhong)
        {
            MaPhong = maPhong;
            TenPhong = tenPhong;
        }

        public override string ToString()
        {
            return TenPhong;
        }
    }
}
