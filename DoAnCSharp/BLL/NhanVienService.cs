using System.Collections.Generic;
using DoAnCSharp.DAL;
using DoAnCSharp.Models;

namespace DoAnCSharp.BLL
{
    public class NhanVienService
    {
        private readonly INhanVienDAO nhanVienDAO;

        public NhanVienService()
        {
            nhanVienDAO = new NhanVienDAO();
        }

        public List<NhanVien> GetAllNhanVien()
        {
            return nhanVienDAO.GetList();
        }

        public bool SaveNhanVien(NhanVien nv)
        {
            return nhanVienDAO.InsertOrUpdate(nv);
        }

        public bool DeleteNhanVien(string maNhanVien)
        {
            return nhanVienDAO.Delete(maNhanVien);
        }

        public NhanVien GetNhanVienById(string maNhanVien)
        {
            return nhanVienDAO.FindById(maNhanVien);
        }

        public NhanVien Login(string username, string password)
        {
            return nhanVienDAO.Login(username, password);
        }

        public int GetTotalEmployees()
        {
            return nhanVienDAO.CountEmployees();
        }
    }
}
