using System;
using System.Collections.Generic;
using DoAnCSharp.Models;
using MySql.Data.MySqlClient;

namespace DoAnCSharp.DAL
{
    public class ChiTietDatVeDAO : IChiTietDatVeDAO
    {
        public List<ChiTietDatVe> GetList()
        {
            List<ChiTietDatVe> list = new List<ChiTietDatVe>();
            string sql = "SELECT * FROM chitietdatve";

            try
            {
                using (var conn = DBConnect.GetConnection())
                using (var cmd = new MySqlCommand(sql, conn))
                using (var reader = cmd.ExecuteReader())
                {
                    while (reader.Read())
                    {
                        ChiTietDatVe ct = new ChiTietDatVe
                        {
                            Id = Convert.ToInt32(reader["id"]),
                            MaDatVe = Convert.ToInt32(reader["ma_dat_ve"]),
                            MaGhe = reader["ma_ghe"].ToString(),
                            MaPhong = reader["ma_phong"].ToString(),
                            GiaVe = Convert.ToDecimal(reader["gia_ve"])
                        };
                        list.Add(ct);
                    }
                }
            }
            catch (Exception ex)
            {
                Console.WriteLine("Error in GetList: " + ex.Message);
            }
            return list;
        }

        public bool Insert(ChiTietDatVe chiTiet)
        {
            string sql = @"INSERT INTO chitietdatve (ma_dat_ve, ma_ghe, ma_phong, gia_ve) 
                          VALUES (@maDatVe, @maGhe, @maPhong, @giaVe)";

            try
            {
                using (var conn = DBConnect.GetConnection())
                using (var cmd = new MySqlCommand(sql, conn))
                {
                    cmd.Parameters.AddWithValue("@maDatVe", chiTiet.MaDatVe);
                    cmd.Parameters.AddWithValue("@maGhe", chiTiet.MaGhe);
                    cmd.Parameters.AddWithValue("@maPhong", chiTiet.MaPhong);
                    cmd.Parameters.AddWithValue("@giaVe", chiTiet.GiaVe);

                    return cmd.ExecuteNonQuery() > 0;
                }
            }
            catch (Exception ex)
            {
                Console.WriteLine("Error in Insert: " + ex.Message);
                return false;
            }
        }

        public bool Delete(int id)
        {
            string sql = "DELETE FROM chitietdatve WHERE id = @id";

            try
            {
                using (var conn = DBConnect.GetConnection())
                using (var cmd = new MySqlCommand(sql, conn))
                {
                    cmd.Parameters.AddWithValue("@id", id);
                    return cmd.ExecuteNonQuery() > 0;
                }
            }
            catch (Exception ex)
            {
                Console.WriteLine("Error in Delete: " + ex.Message);
                return false;
            }
        }

        public List<ChiTietDatVe> FindByDatVe(int maDatVe)
        {
            List<ChiTietDatVe> list = new List<ChiTietDatVe>();
            string sql = "SELECT * FROM chitietdatve WHERE ma_dat_ve = @maDatVe";

            try
            {
                using (var conn = DBConnect.GetConnection())
                using (var cmd = new MySqlCommand(sql, conn))
                {
                    cmd.Parameters.AddWithValue("@maDatVe", maDatVe);
                    using (var reader = cmd.ExecuteReader())
                    {
                        while (reader.Read())
                        {
                            ChiTietDatVe ct = new ChiTietDatVe
                            {
                                Id = Convert.ToInt32(reader["id"]),
                                MaDatVe = Convert.ToInt32(reader["ma_dat_ve"]),
                                MaGhe = reader["ma_ghe"].ToString(),
                                MaPhong = reader["ma_phong"].ToString(),
                                GiaVe = Convert.ToDecimal(reader["gia_ve"])
                            };
                            list.Add(ct);
                        }
                    }
                }
            }
            catch (Exception ex)
            {
                Console.WriteLine("Error in FindByDatVe: " + ex.Message);
            }
            return list;
        }

        public List<ChiTietDatVe> FindBySuatChieu(int maSuatChieu)
        {
            List<ChiTietDatVe> list = new List<ChiTietDatVe>();
            string sql = @"SELECT ct.* FROM chitietdatve ct
                          INNER JOIN datve dv ON ct.ma_dat_ve = dv.ma_dat_ve
                          WHERE dv.ma_suat_chieu = @maSuatChieu";

            try
            {
                using (var conn = DBConnect.GetConnection())
                using (var cmd = new MySqlCommand(sql, conn))
                {
                    cmd.Parameters.AddWithValue("@maSuatChieu", maSuatChieu);
                    using (var reader = cmd.ExecuteReader())
                    {
                        while (reader.Read())
                        {
                            ChiTietDatVe ct = new ChiTietDatVe
                            {
                                Id = Convert.ToInt32(reader["id"]),
                                MaDatVe = Convert.ToInt32(reader["ma_dat_ve"]),
                                MaGhe = reader["ma_ghe"].ToString(),
                                MaPhong = reader["ma_phong"].ToString(),
                                GiaVe = Convert.ToDecimal(reader["gia_ve"])
                            };
                            list.Add(ct);
                        }
                    }
                }
            }
            catch (Exception ex)
            {
                Console.WriteLine("Error in FindBySuatChieu: " + ex.Message);
            }
            return list;
        }
    }
}
