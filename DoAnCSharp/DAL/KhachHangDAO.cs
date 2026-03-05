using System;
using System.Collections.Generic;
using DoAnCSharp.Models;
using MySql.Data.MySqlClient;

namespace DoAnCSharp.DAL
{
    public class KhachHangDAO : IKhachHangDAO
    {
        public List<KhachHang> GetList()
        {
            List<KhachHang> list = new List<KhachHang>();
            string sql = "SELECT * FROM khachhang";

            try
            {
                using (var conn = DBConnect.GetConnection())
                using (var cmd = new MySqlCommand(sql, conn))
                using (var reader = cmd.ExecuteReader())
                {
                    while (reader.Read())
                    {
                        KhachHang kh = new KhachHang
                        {
                            Sdt = reader["sdt"].ToString(),
                            HoTen = reader["ho_ten"].ToString(),
                            GioiTinh = Convert.ToBoolean(reader["gioi_tinh"]),
                            DiaChi = reader["dia_chi"].ToString(),
                            NgaySinh = Convert.ToDateTime(reader["ngay_sinh"])
                        };
                        list.Add(kh);
                    }
                }
            }
            catch (Exception ex)
            {
                Console.WriteLine("Error in GetList: " + ex.Message);
            }
            return list;
        }

        public bool InsertOrUpdate(KhachHang kh)
        {
            string sql = @"INSERT INTO khachhang (sdt, ho_ten, gioi_tinh, dia_chi, ngay_sinh) 
                          VALUES (@sdt, @hoTen, @gioiTinh, @diaChi, @ngaySinh) 
                          ON DUPLICATE KEY UPDATE 
                          ho_ten = VALUES(ho_ten), 
                          gioi_tinh = VALUES(gioi_tinh), 
                          dia_chi = VALUES(dia_chi), 
                          ngay_sinh = VALUES(ngay_sinh)";

            try
            {
                using (var conn = DBConnect.GetConnection())
                using (var cmd = new MySqlCommand(sql, conn))
                {
                    cmd.Parameters.AddWithValue("@sdt", kh.Sdt);
                    cmd.Parameters.AddWithValue("@hoTen", kh.HoTen);
                    cmd.Parameters.AddWithValue("@gioiTinh", kh.GioiTinh);
                    cmd.Parameters.AddWithValue("@diaChi", kh.DiaChi);
                    cmd.Parameters.AddWithValue("@ngaySinh", kh.NgaySinh);

                    return cmd.ExecuteNonQuery() > 0;
                }
            }
            catch (Exception ex)
            {
                Console.WriteLine("Error in InsertOrUpdate: " + ex.Message);
                return false;
            }
        }

        public bool Delete(string sdt)
        {
            string sql = "DELETE FROM khachhang WHERE sdt = @sdt";

            try
            {
                using (var conn = DBConnect.GetConnection())
                using (var cmd = new MySqlCommand(sql, conn))
                {
                    cmd.Parameters.AddWithValue("@sdt", sdt);
                    return cmd.ExecuteNonQuery() > 0;
                }
            }
            catch (Exception ex)
            {
                Console.WriteLine("Error in Delete: " + ex.Message);
                return false;
            }
        }

        public KhachHang FindById(string sdt)
        {
            string sql = "SELECT * FROM khachhang WHERE sdt = @sdt";
            KhachHang kh = null;

            try
            {
                using (var conn = DBConnect.GetConnection())
                using (var cmd = new MySqlCommand(sql, conn))
                {
                    cmd.Parameters.AddWithValue("@sdt", sdt);
                    using (var reader = cmd.ExecuteReader())
                    {
                        if (reader.Read())
                        {
                            kh = new KhachHang
                            {
                                Sdt = reader["sdt"].ToString(),
                                HoTen = reader["ho_ten"].ToString(),
                                GioiTinh = Convert.ToBoolean(reader["gioi_tinh"]),
                                DiaChi = reader["dia_chi"].ToString(),
                                NgaySinh = Convert.ToDateTime(reader["ngay_sinh"])
                            };
                        }
                    }
                }
            }
            catch (Exception ex)
            {
                Console.WriteLine("Error in FindById: " + ex.Message);
            }
            return kh;
        }

        public int CountCustomers()
        {
            string sql = "SELECT COUNT(*) FROM khachhang";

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
                Console.WriteLine("Error in CountCustomers: " + ex.Message);
                return 0;
            }
        }
    }
}
