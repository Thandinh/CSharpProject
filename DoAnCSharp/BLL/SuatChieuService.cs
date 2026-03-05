using System;
using System.Collections.Generic;
using DoAnCSharp.DAL;
using DoAnCSharp.Models;

namespace DoAnCSharp.BLL
{
    public class SuatChieuService
    {
        private readonly ISuatChieuDAO suatChieuDAO;

        public SuatChieuService()
        {
            suatChieuDAO = new SuatChieuDAO();
        }

        public List<SuatChieu> GetAllSuatChieu()
        {
            return suatChieuDAO.GetList();
        }
        
        public List<SuatChieuChiTiet> GetAllSuatChieuChiTiet()
        {
            return suatChieuDAO.GetListChiTiet();
        }

        public bool AddSuatChieu(SuatChieu suatChieu)
        {
            return suatChieuDAO.Insert(suatChieu);
        }

        public bool UpdateSuatChieu(SuatChieu suatChieu)
        {
            return suatChieuDAO.Update(suatChieu);
        }

        public bool DeleteSuatChieu(int maSuatChieu)
        {
            return suatChieuDAO.Delete(maSuatChieu);
        }

        public SuatChieu GetSuatChieuById(int maSuatChieu)
        {
            return suatChieuDAO.FindById(maSuatChieu);
        }
        
        // Overload for string ID
        public SuatChieu GetSuatChieuById(string maSuatChieu)
        {
            if (int.TryParse(maSuatChieu, out int id))
                return GetSuatChieuById(id);
            return null;
        }
        
        // Combined Save method (Insert or Update)
        public bool SaveSuatChieu(SuatChieu suatChieu)
        {
            var existing = GetSuatChieuById(suatChieu.MaSuatChieu);
            if (existing != null)
                return UpdateSuatChieu(suatChieu);
            return AddSuatChieu(suatChieu);
        }

        public List<SuatChieu> GetSuatChieuByPhim(string maPhim)
        {
            return suatChieuDAO.FindByPhim(maPhim);
        }

        public List<SuatChieu> GetSuatChieuByDate(DateTime ngayChieu)
        {
            return suatChieuDAO.FindByDate(ngayChieu);
        }
    }
}
