using System;
using System.Collections.Generic;
using DoAnCSharp.Models;

namespace DoAnCSharp.DAL
{
    public interface ISuatChieuDAO
    {
        List<SuatChieu> GetList();
        List<SuatChieuChiTiet> GetListChiTiet();
        bool Insert(SuatChieu suatChieu);
        bool Update(SuatChieu suatChieu);
        bool Delete(int maSuatChieu);
        SuatChieu FindById(int maSuatChieu);
        List<SuatChieu> FindByPhim(string maPhim);
        List<SuatChieu> FindByDate(DateTime ngayChieu);
    }
}
