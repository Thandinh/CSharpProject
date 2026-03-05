using System.Collections.Generic;
using DoAnCSharp.DAL;
using DoAnCSharp.Models;

namespace DoAnCSharp.BLL
{
    public class PhimService
    {
        private readonly IPhimDAO phimDAO;

        public PhimService()
        {
            phimDAO = new PhimDAO();
        }

        public List<Phim> GetAllPhim()
        {
            return phimDAO.GetList();
        }

        public bool SavePhim(Phim phim)
        {
            return phimDAO.InsertOrUpdate(phim);
        }

        public bool DeletePhim(string maPhim)
        {
            return phimDAO.Delete(maPhim);
        }

        public Phim GetPhimById(string maPhim)
        {
            return phimDAO.FindById(maPhim);
        }

        public int GetTotalMovies()
        {
            return phimDAO.CountMovies();
        }
    }
}
