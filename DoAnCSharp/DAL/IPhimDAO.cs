using System.Collections.Generic;
using DoAnCSharp.Models;

namespace DoAnCSharp.DAL
{
    public interface IPhimDAO
    {
        List<Phim> GetList();
        bool InsertOrUpdate(Phim phim);
        bool Delete(string maPhim);
        Phim FindById(string maPhim);
        int CountMovies();
    }
}
