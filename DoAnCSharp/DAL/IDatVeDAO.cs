using System;
using System.Collections.Generic;
using DoAnCSharp.Models;

namespace DoAnCSharp.DAL
{
    public interface IDatVeDAO
    {
        List<DatVe> GetList();
        int Insert(DatVe datVe);
        bool Update(DatVe datVe);
        bool Delete(int maDatVe);
        DatVe FindById(int maDatVe);
        List<DatVe> FindByDate(DateTime ngayDat);
        decimal GetTotalRevenue(DateTime fromDate, DateTime toDate);
    }
}
