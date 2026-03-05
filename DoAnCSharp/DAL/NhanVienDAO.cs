using System;
using System.Collections.Generic;
using DoAnCSharp.Models;
using MySql.Data.MySqlClient;

namespace DoAnCSharp.DAL
{
    public class NhanVienDAO : INhanVienDAO
    {
        public List<NhanVien> GetList()
        {
            List<NhanVien> list = new List<NhanVien>();
            string sql = "SELECT * FROM nhanvien";

            try
            {
                using (var conn = DBConnect.GetConnection())
                using (var cmd = new MySqlCommand(sql, conn))
                using (var reader = cmd.ExecuteReader())
                {
                    while (reader.Read())
                    {
                        NhanVien nv = new NhanVien
                        {
                            MaNhanVien = reader["ma_nhan_vien"].ToString(),
                            HoTen = reader["ho_ten"].ToString(),
                            Sdt = reader["sdt"].ToString(),
                            GioiTinh = Convert.ToBoolean(reader["gioi_tinh"]),
                            DiaChi = reader["dia_chi"].ToString(),
                            ChucVu = reader["chuc_vu"].ToString(),
                            TenTaiKhoan = reader["ten_tai_khoan"].ToString(),
                            MatKhau = reader["mat_khau"].ToString(),
                            TinhTrang = Convert.ToBoolean(reader["tinh_trang"]),
                            NgaySinh = Convert.ToDateTime(reader["ngay_sinh"])
                        };
                        list.Add(nv);
                    }
                }
            }
            catch (Exception ex)
            {
                Console.WriteLine("Error in GetList: " + ex.Message);
            }
            return list;
        }

        public bool InsertOrUpdate(NhanVien nv)
        {
            string sql = @"INSERT INTO nhanvien (ma_nhan_vien, ho_ten, sdt, gioi_tinh, dia_chi, 
                          chuc_vu, ten_tai_khoan, mat_khau, tinh_trang, ngay_sinh) 
                          VALUES (@maNhanVien, @hoTen, @sdt, @gioiTinh, @diaChi, 
                          @chucVu, @tenTaiKhoan, @matKhau, @tinhTrang, @ngaySinh) 
                          ON DUPLICATE KEY UPDATE 
                          ho_ten = VALUES(ho_ten), sdt = VALUES(sdt), gioi_tinh = VALUES(gioi_tinh), 
                          dia_chi = VALUES(dia_chi), chuc_vu = VALUES(chuc_vu), 
                          ten_tai_khoan = VALUES(ten_tai_khoan), mat_khau = VALUES(mat_khau), 
                          tinh_trang = VALUES(tinh_trang), ngay_sinh = VALUES(ngay_sinh)";

            try
            {
                using (var conn = DBConnect.GetConnection())
                using (var cmd = new MySqlCommand(sql, conn))
                {
                    cmd.Parameters.AddWithValue("@maNhanVien", nv.MaNhanVien);
                    cmd.Parameters.AddWithValue("@hoTen", nv.HoTen);
                    cmd.Parameters.AddWithValue("@sdt", nv.Sdt);
                    cmd.Parameters.AddWithValue("@gioiTinh", nv.GioiTinh);
                    cmd.Parameters.AddWithValue("@diaChi", nv.DiaChi);
                    cmd.Parameters.AddWithValue("@chucVu", nv.ChucVu);
                    cmd.Parameters.AddWithValue("@tenTaiKhoan", nv.TenTaiKhoan);
                    cmd.Parameters.AddWithValue("@matKhau", nv.MatKhau);
                    cmd.Parameters.AddWithValue("@tinhTrang", nv.TinhTrang);
                    cmd.Parameters.AddWithValue("@ngaySinh", nv.NgaySinh);

                    return cmd.ExecuteNonQuery() > 0;
                }
            }
            catch (Exception ex)
            {
                Console.WriteLine("Error in InsertOrUpdate: " + ex.Message);
                return false;
            }
        }

        public bool Delete(string maNhanVien)
        {
            string sql = "DELETE FROM nhanvien WHERE ma_nhan_vien = @maNhanVien";

            try
            {
                using (var conn = DBConnect.GetConnection())
                using (var cmd = new MySqlCommand(sql, conn))
                {
                    cmd.Parameters.AddWithValue("@maNhanVien", maNhanVien);
                    return cmd.ExecuteNonQuery() > 0;
                }
            }
            catch (Exception ex)
            {
                Console.WriteLine("Error in Delete: " + ex.Message);
                return false;
            }
        }

        public NhanVien FindById(string maNhanVien)
        {
            string sql = "SELECT * FROM nhanvien WHERE ma_nhan_vien = @maNhanVien";
            NhanVien nv = null;

            try
            {
                using (var conn = DBConnect.GetConnection())
                using (var cmd = new MySqlCommand(sql, conn))
                {
                    cmd.Parameters.AddWithValue("@maNhanVien", maNhanVien);
                    using (var reader = cmd.ExecuteReader())
                    {
                        if (reader.Read())
                        {
                            nv = new NhanVien
                            {
                                MaNhanVien = reader["ma_nhan_vien"].ToString(),
                                HoTen = reader["ho_ten"].ToString(),
                                Sdt = reader["sdt"].ToString(),
                                GioiTinh = Convert.ToBoolean(reader["gioi_tinh"]),
                                DiaChi = reader["dia_chi"].ToString(),
                                ChucVu = reader["chuc_vu"].ToString(),
                                TenTaiKhoan = reader["ten_tai_khoan"].ToString(),
                                MatKhau = reader["mat_khau"].ToString(),
                                TinhTrang = Convert.ToBoolean(reader["tinh_trang"]),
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
            return nv;
        }

        public NhanVien Login(string username, string password)
        {
            string sql = "SELECT * FROM nhanvien WHERE ten_tai_khoan = @username AND mat_khau = @password AND tinh_trang = 1";
            NhanVien nv = null;

            try
            {
                using (var conn = DBConnect.GetConnection())
                using (var cmd = new MySqlCommand(sql, conn))
                {
                    cmd.Parameters.AddWithValue("@username", username);
                    cmd.Parameters.AddWithValue("@password", password);
                    using (var reader = cmd.ExecuteReader())
                    {
                        if (reader.Read())
                        {
                            nv = new NhanVien
                            {
                                MaNhanVien = reader["ma_nhan_vien"].ToString(),
                                HoTen = reader["ho_ten"].ToString(),
                                Sdt = reader["sdt"].ToString(),
                                GioiTinh = Convert.ToBoolean(reader["gioi_tinh"]),
                                DiaChi = reader["dia_chi"].ToString(),
                                ChucVu = reader["chuc_vu"].ToString(),
                                TenTaiKhoan = reader["ten_tai_khoan"].ToString(),
                                MatKhau = reader["mat_khau"].ToString(),
                                TinhTrang = Convert.ToBoolean(reader["tinh_trang"]),
                                NgaySinh = Convert.ToDateTime(reader["ngay_sinh"])
                            };
                        }
                    }
                }
            }
            catch (Exception ex)
            {
                Console.WriteLine("Error in Login: " + ex.Message);
            }
            return nv;
        }

        public int CountEmployees()
        {
            string sql = "SELECT COUNT(*) FROM nhanvien WHERE tinh_trang = 1";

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
                Console.WriteLine("Error in CountEmployees: " + ex.Message);
                return 0;
            }
        }
    }
}
