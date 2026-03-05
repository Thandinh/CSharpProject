using System.Collections.Generic;
using DoAnCSharp.Models;

namespace DoAnCSharp.DAL
{
    public interface IPhongChieuDAO
    {
        List<PhongChieu> GetList();
        bool InsertOrUpdate(PhongChieu phong);
        bool Delete(string maPhong);
        PhongChieu FindById(string maPhong);
    }
}
