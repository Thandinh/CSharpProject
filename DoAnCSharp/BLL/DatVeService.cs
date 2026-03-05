using System;
using System.Collections.Generic;
using DoAnCSharp.DAL;
using DoAnCSharp.Models;

namespace DoAnCSharp.BLL
{
    public class DatVeService
    {
        private readonly IDatVeDAO datVeDAO;

        public DatVeService()
        {
            datVeDAO = new DatVeDAO();
        }

        public List<DatVe> GetAllDatVe()
        {
            return datVeDAO.GetList();
        }

        public int CreateDatVe(DatVe datVe)
        {
            return datVeDAO.Insert(datVe);
        }

        public bool UpdateDatVe(DatVe datVe)
        {
            return datVeDAO.Update(datVe);
        }

        public bool DeleteDatVe(int maDatVe)
        {
            return datVeDAO.Delete(maDatVe);
        }

        public DatVe GetDatVeById(int maDatVe)
        {
            return datVeDAO.FindById(maDatVe);
        }

        public List<DatVe> GetDatVeByDate(DateTime ngayDat)
        {
            return datVeDAO.FindByDate(ngayDat);
        }

        public decimal GetTotalRevenue(DateTime fromDate, DateTime toDate)
        {
            return datVeDAO.GetTotalRevenue(fromDate, toDate);
        }
    }
}
