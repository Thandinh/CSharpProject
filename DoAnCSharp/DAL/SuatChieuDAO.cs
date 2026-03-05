using System;
using System.Collections.Generic;
using DoAnCSharp.Models;
using MySql.Data.MySqlClient;

namespace DoAnCSharp.DAL
{
    public class SuatChieuDAO : ISuatChieuDAO
    {
        public List<SuatChieu> GetList()
        {
            List<SuatChieu> list = new List<SuatChieu>();
            string sql = "SELECT * FROM suatchieu";

            try
            {
                using (var conn = DBConnect.GetConnection())
                using (var cmd = new MySqlCommand(sql, conn))
                using (var reader = cmd.ExecuteReader())
                {
                    while (reader.Read())
                    {
                        SuatChieu sc = new SuatChieu
                        {
                            MaSuatChieu = Convert.ToInt32(reader["ma_suat_chieu"]),
                            NgayChieu = Convert.ToDateTime(reader["ngay"]),
                            GioBatDau = (TimeSpan)reader["gio_bat_dau"],
                            MaPhong = reader["ma_phong"].ToString(),
                            MaPhim = reader["ma_phim"].ToString()
                        };
                        list.Add(sc);
                    }
                }
            }
            catch (Exception ex)
            {
                Console.WriteLine("Error in GetList: " + ex.Message);
            }
            return list;
        }

        public bool Insert(SuatChieu suatChieu)
        {
            string sql = @"INSERT INTO suatchieu (ngay, gio_bat_dau, ma_phong, ma_phim) 
                          VALUES (@ngayChieu, @gioBatDau, @maPhong, @maPhim)";

            try
            {
                using (var conn = DBConnect.GetConnection())
                using (var cmd = new MySqlCommand(sql, conn))
                {
                    cmd.Parameters.AddWithValue("@ngayChieu", suatChieu.NgayChieu);
                    cmd.Parameters.AddWithValue("@gioBatDau", suatChieu.GioBatDau);
                    cmd.Parameters.AddWithValue("@maPhong", suatChieu.MaPhong);
                    cmd.Parameters.AddWithValue("@maPhim", suatChieu.MaPhim);

                    return cmd.ExecuteNonQuery() > 0;
                }
            }
            catch (Exception ex)
            {
                Console.WriteLine("Error in Insert: " + ex.Message);
                return false;
            }
        }

        public bool Update(SuatChieu suatChieu)
        {
            string sql = @"UPDATE suatchieu SET ngay = @ngayChieu, gio_bat_dau = @gioBatDau, 
                          ma_phong = @maPhong, ma_phim = @maPhim 
                          WHERE ma_suat_chieu = @maSuatChieu";

            try
            {
                using (var conn = DBConnect.GetConnection())
                using (var cmd = new MySqlCommand(sql, conn))
                {
                    cmd.Parameters.AddWithValue("@maSuatChieu", suatChieu.MaSuatChieu);
                    cmd.Parameters.AddWithValue("@ngayChieu", suatChieu.NgayChieu);
                    cmd.Parameters.AddWithValue("@gioBatDau", suatChieu.GioBatDau);
                    cmd.Parameters.AddWithValue("@maPhong", suatChieu.MaPhong);
                    cmd.Parameters.AddWithValue("@maPhim", suatChieu.MaPhim);

                    return cmd.ExecuteNonQuery() > 0;
                }
            }
            catch (Exception ex)
            {
                Console.WriteLine("Error in Update: " + ex.Message);
                return false;
            }
        }

        public bool Delete(int maSuatChieu)
        {
            string sql = "DELETE FROM suatchieu WHERE ma_suat_chieu = @maSuatChieu";

            try
            {
                using (var conn = DBConnect.GetConnection())
                using (var cmd = new MySqlCommand(sql, conn))
                {
                    cmd.Parameters.AddWithValue("@maSuatChieu", maSuatChieu);
                    return cmd.ExecuteNonQuery() > 0;
                }
            }
            catch (Exception ex)
            {
                Console.WriteLine("Error in Delete: " + ex.Message);
                return false;
            }
        }

        public SuatChieu FindById(int maSuatChieu)
        {
            string sql = "SELECT * FROM suatchieu WHERE ma_suat_chieu = @maSuatChieu";
            SuatChieu sc = null;

            try
            {
                using (var conn = DBConnect.GetConnection())
                using (var cmd = new MySqlCommand(sql, conn))
                {
                    cmd.Parameters.AddWithValue("@maSuatChieu", maSuatChieu);
                    using (var reader = cmd.ExecuteReader())
                    {
                        if (reader.Read())
                        {
                            sc = new SuatChieu
                            {
                                MaSuatChieu = Convert.ToInt32(reader["ma_suat_chieu"]),
                                NgayChieu = Convert.ToDateTime(reader["ngay_chieu"]),
                                GioBatDau = (TimeSpan)reader["gio_bat_dau"],
                                MaPhong = reader["ma_phong"].ToString(),
                                MaPhim = reader["ma_phim"].ToString()
                            };
                        }
                    }
                }
            }
            catch (Exception ex)
            {
                Console.WriteLine("Error in FindById: " + ex.Message);
            }
            return sc;
        }

        public List<SuatChieu> FindByPhim(string maPhim)
        {
            List<SuatChieu> list = new List<SuatChieu>();
            string sql = "SELECT * FROM suatchieu WHERE ma_phim = @maPhim";

            try
            {
                using (var conn = DBConnect.GetConnection())
                using (var cmd = new MySqlCommand(sql, conn))
                {
                    cmd.Parameters.AddWithValue("@maPhim", maPhim);
                    using (var reader = cmd.ExecuteReader())
                    {
                        while (reader.Read())
                        {
                            SuatChieu sc = new SuatChieu
                            {
                                MaSuatChieu = Convert.ToInt32(reader["ma_suat_chieu"]),
                                NgayChieu = Convert.ToDateTime(reader["ngay_chieu"]),
                                GioBatDau = (TimeSpan)reader["gio_bat_dau"],
                                MaPhong = reader["ma_phong"].ToString(),
                                MaPhim = reader["ma_phim"].ToString()
                            };
                            list.Add(sc);
                        }
                    }
                }
            }
            catch (Exception ex)
            {
                Console.WriteLine("Error in FindByPhim: " + ex.Message);
            }
            return list;
        }

        public List<SuatChieu> FindByDate(DateTime ngayChieu)
        {
            List<SuatChieu> list = new List<SuatChieu>();
            string sql = "SELECT * FROM suatchieu WHERE DATE(ngay_chieu) = DATE(@ngayChieu)";

            try
            {
                using (var conn = DBConnect.GetConnection())
                using (var cmd = new MySqlCommand(sql, conn))
                {
                    cmd.Parameters.AddWithValue("@ngayChieu", ngayChieu);
                    using (var reader = cmd.ExecuteReader())
                    {
                        while (reader.Read())
                        {
                            SuatChieu sc = new SuatChieu
                            {
                                MaSuatChieu = Convert.ToInt32(reader["ma_suat_chieu"]),
                                NgayChieu = Convert.ToDateTime(reader["ngay_chieu"]),
                                GioBatDau = (TimeSpan)reader["gio_bat_dau"],
                                MaPhong = reader["ma_phong"].ToString(),
                                MaPhim = reader["ma_phim"].ToString()
                            };
                            list.Add(sc);
                        }
                    }
                }
            }
            catch (Exception ex)
            {
                Console.WriteLine("Error in FindByDate: " + ex.Message);
            }
            return list;
        }
        
        public List<SuatChieuChiTiet> GetListChiTiet()
        {
            List<SuatChieuChiTiet> list = new List<SuatChieuChiTiet>();
            string sql = @"SELECT 
                            sc.ma_suat_chieu, 
                            sc.ngay, 
                            sc.gio_bat_dau, 
                            p.ma_phim, 
                            p.ten_phim, 
                            p.dao_dien, 
                            p.thoi_luong, 
                            p.mo_ta, 
                            pc.ma_phong, 
                            pc.ten_phong 
                          FROM suatchieu sc 
                          JOIN phim p ON sc.ma_phim = p.ma_phim 
                          JOIN phongchieu pc ON sc.ma_phong = pc.ma_phong 
                          ORDER BY sc.ngay ASC, sc.gio_bat_dau ASC";

            try
            {
                using (var conn = DBConnect.GetConnection())
                using (var cmd = new MySqlCommand(sql, conn))
                using (var reader = cmd.ExecuteReader())
                {
                    while (reader.Read())
                    {
                        SuatChieuChiTiet sc = new SuatChieuChiTiet
                        {
                            MaSuatChieu = Convert.ToInt32(reader["ma_suat_chieu"]),
                            NgayChieu = Convert.ToDateTime(reader["ngay"]),
                            GioBatDau = (TimeSpan)reader["gio_bat_dau"],
                            MaPhim = reader["ma_phim"].ToString(),
                            TenPhim = reader["ten_phim"].ToString(),
                            DaoDien = reader["dao_dien"].ToString(),
                            ThoiLuong = Convert.ToInt32(reader["thoi_luong"]),
                            MoTa = reader["mo_ta"] != DBNull.Value ? reader["mo_ta"].ToString() : "",
                            MaPhong = reader["ma_phong"].ToString(),
                            TenPhong = reader["ten_phong"].ToString()
                        };
                        list.Add(sc);
                    }
                }
                
                System.Diagnostics.Debug.WriteLine($"GetListChiTiet loaded {list.Count} records");
            }
            catch (Exception ex)
            {
                System.Diagnostics.Debug.WriteLine("Error in GetListChiTiet: " + ex.Message);
                throw new Exception("Lỗi tải danh sách suất chiếu: " + ex.Message, ex);
            }
            return list;
        }
    }
}
