using System.Collections.Generic;
using DoAnCSharp.DAL;
using DoAnCSharp.Models;

namespace DoAnCSharp.BLL
{
    public class KhachHangService
    {
        private readonly IKhachHangDAO khachHangDAO;

        public KhachHangService()
        {
            khachHangDAO = new KhachHangDAO();
        }

        public List<KhachHang> GetAllKhachHang()
        {
            return khachHangDAO.GetList();
        }

        public bool SaveKhachHang(KhachHang kh)
        {
            return khachHangDAO.InsertOrUpdate(kh);
        }

        public bool DeleteKhachHang(string sdt)
        {
            return khachHangDAO.Delete(sdt);
        }

        public KhachHang GetKhachHangBySdt(string sdt)
        {
            return khachHangDAO.FindById(sdt);
        }

        public int GetTotalCustomers()
        {
            return khachHangDAO.CountCustomers();
        }
        
        // Alias method for compatibility
        public KhachHang GetKhachHangById(string id)
        {
            return GetKhachHangBySdt(id);
        }
    }
}
