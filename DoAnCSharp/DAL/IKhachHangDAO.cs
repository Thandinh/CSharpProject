using System.Collections.Generic;
using DoAnCSharp.Models;

namespace DoAnCSharp.DAL
{
    public interface IKhachHangDAO
    {
        List<KhachHang> GetList();
        bool InsertOrUpdate(KhachHang kh);
        bool Delete(string sdt);
        KhachHang FindById(string sdt);
        int CountCustomers();
    }
}
