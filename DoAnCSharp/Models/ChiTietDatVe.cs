namespace DoAnCSharp.Models
{
    public class ChiTietDatVe
    {
        public int Id { get; set; }
        public int MaDatVe { get; set; }
        public string MaGhe { get; set; }
        public string MaPhong { get; set; }
        public decimal GiaVe { get; set; }
        
        // Alias for compatibility
        public int MaChiTiet { get => Id; set => Id = value; }

        public ChiTietDatVe()
        {
        }

        public ChiTietDatVe(int id, int maDatVe, string maGhe, string maPhong, decimal giaVe)
        {
            Id = id;
            MaDatVe = maDatVe;
            MaGhe = maGhe;
            MaPhong = maPhong;
            GiaVe = giaVe;
        }
    }
}
