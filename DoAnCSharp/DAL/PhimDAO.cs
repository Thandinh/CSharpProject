using System;
using System.Collections.Generic;
using DoAnCSharp.Models;
using MySql.Data.MySqlClient;

namespace DoAnCSharp.DAL
{
    public class PhimDAO : IPhimDAO
    {
        public List<Phim> GetList()
        {
            List<Phim> list = new List<Phim>();
            string sql = "SELECT * FROM phim";

            try
            {
                using (var conn = DBConnect.GetConnection())
                using (var cmd = new MySqlCommand(sql, conn))
                using (var reader = cmd.ExecuteReader())
                {
                    while (reader.Read())
                    {
                        Phim phim = new Phim
                        {
                            MaPhim = reader["ma_phim"].ToString(),
                            TenPhim = reader["ten_phim"].ToString(),
                            TheLoai = reader["the_loai"].ToString(),
                            DaoDien = reader["dao_dien"].ToString(),
                            QuocGia = reader["quoc_gia"].ToString(),
                            NamPhatHanh = Convert.ToInt32(reader["nam_phat_hanh"]),
                            MoTa = reader["mo_ta"].ToString(),
                            ThoiLuong = Convert.ToInt32(reader["thoi_luong"])
                        };
                        list.Add(phim);
                    }
                }
            }
            catch (Exception ex)
            {
                Console.WriteLine("Error in GetList: " + ex.Message);
            }
            return list;
        }

        public bool InsertOrUpdate(Phim phim)
        {
            string sql = @"INSERT INTO phim (ma_phim, ten_phim, the_loai, dao_dien, quoc_gia, 
                          nam_phat_hanh, mo_ta, thoi_luong) 
                          VALUES (@maPhim, @tenPhim, @theLoai, @daoDien, @quocGia, 
                          @namPhatHanh, @moTa, @thoiLuong) 
                          ON DUPLICATE KEY UPDATE 
                          ten_phim = VALUES(ten_phim), the_loai = VALUES(the_loai), 
                          dao_dien = VALUES(dao_dien), quoc_gia = VALUES(quoc_gia), 
                          nam_phat_hanh = VALUES(nam_phat_hanh), mo_ta = VALUES(mo_ta), 
                          thoi_luong = VALUES(thoi_luong)";

            try
            {
                using (var conn = DBConnect.GetConnection())
                using (var cmd = new MySqlCommand(sql, conn))
                {
                    cmd.Parameters.AddWithValue("@maPhim", phim.MaPhim);
                    cmd.Parameters.AddWithValue("@tenPhim", phim.TenPhim);
                    cmd.Parameters.AddWithValue("@theLoai", phim.TheLoai);
                    cmd.Parameters.AddWithValue("@daoDien", phim.DaoDien);
                    cmd.Parameters.AddWithValue("@quocGia", phim.QuocGia);
                    cmd.Parameters.AddWithValue("@namPhatHanh", phim.NamPhatHanh);
                    cmd.Parameters.AddWithValue("@moTa", phim.MoTa);
                    cmd.Parameters.AddWithValue("@thoiLuong", phim.ThoiLuong);

                    return cmd.ExecuteNonQuery() > 0;
                }
            }
            catch (Exception ex)
            {
                Console.WriteLine("Error in InsertOrUpdate: " + ex.Message);
                return false;
            }
        }

        public bool Delete(string maPhim)
        {
            string sql = "DELETE FROM phim WHERE ma_phim = @maPhim";

            try
            {
                using (var conn = DBConnect.GetConnection())
                using (var cmd = new MySqlCommand(sql, conn))
                {
                    cmd.Parameters.AddWithValue("@maPhim", maPhim);
                    return cmd.ExecuteNonQuery() > 0;
                }
            }
            catch (Exception ex)
            {
                Console.WriteLine("Error in Delete: " + ex.Message);
                return false;
            }
        }

        public Phim FindById(string maPhim)
        {
            string sql = "SELECT * FROM phim WHERE ma_phim = @maPhim";
            Phim phim = null;

            try
            {
                using (var conn = DBConnect.GetConnection())
                using (var cmd = new MySqlCommand(sql, conn))
                {
                    cmd.Parameters.AddWithValue("@maPhim", maPhim);
                    using (var reader = cmd.ExecuteReader())
                    {
                        if (reader.Read())
                        {
                            phim = new Phim
                            {
                                MaPhim = reader["ma_phim"].ToString(),
                                TenPhim = reader["ten_phim"].ToString(),
                                TheLoai = reader["the_loai"].ToString(),
                                DaoDien = reader["dao_dien"].ToString(),
                                QuocGia = reader["quoc_gia"].ToString(),
                                NamPhatHanh = Convert.ToInt32(reader["nam_phat_hanh"]),
                                MoTa = reader["mo_ta"].ToString(),
                                ThoiLuong = Convert.ToInt32(reader["thoi_luong"])
                            };
                        }
                    }
                }
            }
            catch (Exception ex)
            {
                Console.WriteLine("Error in FindById: " + ex.Message);
            }
            return phim;
        }

        public int CountMovies()
        {
            string sql = "SELECT COUNT(*) FROM phim";

            try
            {
                using (var conn = DBConnect.GetConnection())
                using (var cmd = new MySqlCommand(sql, conn))
                {
                    return Convert.ToInt32(cmd.ExecuteScalar());
                }
            }
            catch (Exception ex)
            {
                Console.WriteLine("Error in CountMovies: " + ex.Message);
                return 0;
            }
        }
    }
}
