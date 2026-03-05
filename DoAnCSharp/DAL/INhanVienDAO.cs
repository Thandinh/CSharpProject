using System.Collections.Generic;
using DoAnCSharp.Models;

namespace DoAnCSharp.DAL
{
    public interface INhanVienDAO
    {
        List<NhanVien> GetList();
        bool InsertOrUpdate(NhanVien nv);
        bool Delete(string maNhanVien);
        NhanVien FindById(string maNhanVien);
        NhanVien Login(string username, string password);
        int CountEmployees();
    }
}
