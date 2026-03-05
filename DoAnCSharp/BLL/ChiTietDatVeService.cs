using System.Collections.Generic;
using DoAnCSharp.DAL;
using DoAnCSharp.Models;

namespace DoAnCSharp.BLL
{
    public class ChiTietDatVeService
    {
        private readonly IChiTietDatVeDAO chiTietDatVeDAO;

        public ChiTietDatVeService()
        {
            chiTietDatVeDAO = new ChiTietDatVeDAO();
        }

        public List<ChiTietDatVe> GetAllChiTietDatVe()
        {
            return chiTietDatVeDAO.GetList();
        }

        public bool AddChiTietDatVe(ChiTietDatVe chiTiet)
        {
            return chiTietDatVeDAO.Insert(chiTiet);
        }

        public bool DeleteChiTietDatVe(int id)
        {
            return chiTietDatVeDAO.Delete(id);
        }

        public List<ChiTietDatVe> GetChiTietByDatVe(int maDatVe)
        {
            return chiTietDatVeDAO.FindByDatVe(maDatVe);
        }
        
        // Alias method for compatibility
        public List<ChiTietDatVe> GetChiTietByMaDatVe(int maDatVe)
        {
            return GetChiTietByDatVe(maDatVe);
        }

        public List<ChiTietDatVe> GetBySuatChieu(int maSuatChieu)
        {
            return chiTietDatVeDAO.FindBySuatChieu(maSuatChieu);
        }
    }
}
