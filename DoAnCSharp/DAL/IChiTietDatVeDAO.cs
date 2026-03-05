using System.Collections.Generic;
using DoAnCSharp.Models;

namespace DoAnCSharp.DAL
{
    public interface IChiTietDatVeDAO
    {
        List<ChiTietDatVe> GetList();
        bool Insert(ChiTietDatVe chiTiet);
        bool Delete(int id);
        List<ChiTietDatVe> FindByDatVe(int maDatVe);
        List<ChiTietDatVe> FindBySuatChieu(int maSuatChieu);
    }
}
