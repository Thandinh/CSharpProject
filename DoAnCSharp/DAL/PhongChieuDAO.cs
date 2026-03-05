using System;
using System.Collections.Generic;
using DoAnCSharp.Models;
using MySql.Data.MySqlClient;

namespace DoAnCSharp.DAL
{
    public class PhongChieuDAO : IPhongChieuDAO
    {
        public List<PhongChieu> GetList()
        {
            List<PhongChieu> list = new List<PhongChieu>();
            string sql = "SELECT * FROM phongchieu";

            try
            {
                using (var conn = DBConnect.GetConnection())
                using (var cmd = new MySqlCommand(sql, conn))
                using (var reader = cmd.ExecuteReader())
                {
                    while (reader.Read())
                    {
                        PhongChieu phong = new PhongChieu
                        {
                            MaPhong = reader["ma_phong"].ToString(),
                            TenPhong = reader["ten_phong"].ToString()
                        };
                        list.Add(phong);
                    }
                }
            }
            catch (Exception ex)
            {
                Console.WriteLine("Error in GetList: " + ex.Message);
            }
            return list;
        }

        public bool InsertOrUpdate(PhongChieu phong)
        {
            string sql = @"INSERT INTO phongchieu (ma_phong, ten_phong) 
                          VALUES (@maPhong, @tenPhong) 
                          ON DUPLICATE KEY UPDATE ten_phong = VALUES(ten_phong)";

            try
            {
                using (var conn = DBConnect.GetConnection())
                using (var cmd = new MySqlCommand(sql, conn))
                {
                    cmd.Parameters.AddWithValue("@maPhong", phong.MaPhong);
                    cmd.Parameters.AddWithValue("@tenPhong", phong.TenPhong);

                    return cmd.ExecuteNonQuery() > 0;
                }
            }
            catch (Exception ex)
            {
                Console.WriteLine("Error in InsertOrUpdate: " + ex.Message);
                return false;
            }
        }

        public bool Delete(string maPhong)
        {
            string sql = "DELETE FROM phongchieu WHERE ma_phong = @maPhong";

            try
            {
                using (var conn = DBConnect.GetConnection())
                using (var cmd = new MySqlCommand(sql, conn))
                {
                    cmd.Parameters.AddWithValue("@maPhong", maPhong);
                    return cmd.ExecuteNonQuery() > 0;
                }
            }
            catch (Exception ex)
            {
                Console.WriteLine("Error in Delete: " + ex.Message);
                return false;
            }
        }

        public PhongChieu FindById(string maPhong)
        {
            string sql = "SELECT * FROM phongchieu WHERE ma_phong = @maPhong";
            PhongChieu phong = null;

            try
            {
                using (var conn = DBConnect.GetConnection())
                using (var cmd = new MySqlCommand(sql, conn))
                {
                    cmd.Parameters.AddWithValue("@maPhong", maPhong);
                    using (var reader = cmd.ExecuteReader())
                    {
                        if (reader.Read())
                        {
                            phong = new PhongChieu
                            {
                                MaPhong = reader["ma_phong"].ToString(),
                                TenPhong = reader["ten_phong"].ToString()
                            };
                        }
                    }
                }
            }
            catch (Exception ex)
            {
                Console.WriteLine("Error in FindById: " + ex.Message);
            }
            return phong;
        }
    }
}
