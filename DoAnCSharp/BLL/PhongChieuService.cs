using System.Collections.Generic;
using DoAnCSharp.DAL;
using DoAnCSharp.Models;

namespace DoAnCSharp.BLL
{
    public class PhongChieuService
    {
        private readonly IPhongChieuDAO phongChieuDAO;

        public PhongChieuService()
        {
            phongChieuDAO = new PhongChieuDAO();
        }

        public List<PhongChieu> GetAllPhongChieu()
        {
            return phongChieuDAO.GetList();
        }

        public bool SavePhongChieu(PhongChieu phong)
        {
            return phongChieuDAO.InsertOrUpdate(phong);
        }

        public bool DeletePhongChieu(string maPhong)
        {
            return phongChieuDAO.Delete(maPhong);
        }

        public PhongChieu GetPhongChieuById(string maPhong)
        {
            return phongChieuDAO.FindById(maPhong);
        }
    }
}
