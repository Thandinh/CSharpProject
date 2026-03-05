using System;
using System.Collections.Generic;
using DoAnCSharp.Models;
using MySql.Data.MySqlClient;

namespace DoAnCSharp.DAL
{
    public class DatVeDAO : IDatVeDAO
    {
        public List<DatVe> GetList()
        {
            List<DatVe> list = new List<DatVe>();
            string sql = "SELECT * FROM datve";

            try
            {
                using (var conn = DBConnect.GetConnection())
                using (var cmd = new MySqlCommand(sql, conn))
                using (var reader = cmd.ExecuteReader())
                {
                    while (reader.Read())
                    {
                        DatVe dv = new DatVe
                        {
                            MaDatVe = Convert.ToInt32(reader["ma_dat_ve"]),
                            MaNhanVien = reader["ma_nhan_vien"].ToString(),
                            MaKhachHang = reader["ma_khach_hang"].ToString(),
                            MaSuatChieu = Convert.ToInt32(reader["ma_suat_chieu"]),
                            NgayDat = Convert.ToDateTime(reader["ngay_dat"]),
                            GioDat = (TimeSpan)reader["gio_dat"],
                            TongTien = Convert.ToDecimal(reader["tong_tien"])
                        };
                        list.Add(dv);
                    }
                }
            }
            catch (Exception ex)
            {
                Console.WriteLine("Error in GetList: " + ex.Message);
            }
            return list;
        }

        public int Insert(DatVe datVe)
        {
            string sql = @"INSERT INTO datve (ma_nhan_vien, ma_khach_hang, ma_suat_chieu, 
                          ngay_dat, gio_dat, tong_tien) 
                          VALUES (@maNhanVien, @maKhachHang, @maSuatChieu, @ngayDat, @gioDat, @tongTien);
                          SELECT LAST_INSERT_ID();";

            try
            {
                using (var conn = DBConnect.GetConnection())
                using (var cmd = new MySqlCommand(sql, conn))
                {
                    cmd.Parameters.AddWithValue("@maNhanVien", datVe.MaNhanVien);
                    cmd.Parameters.AddWithValue("@maKhachHang", datVe.MaKhachHang);
                    cmd.Parameters.AddWithValue("@maSuatChieu", datVe.MaSuatChieu);
                    cmd.Parameters.AddWithValue("@ngayDat", datVe.NgayDat);
                    cmd.Parameters.AddWithValue("@gioDat", datVe.GioDat);
                    cmd.Parameters.AddWithValue("@tongTien", datVe.TongTien);

                    return Convert.ToInt32(cmd.ExecuteScalar());
                }
            }
            catch (Exception ex)
            {
                Console.WriteLine("Error in Insert: " + ex.Message);
                return -1;
            }
        }

        public bool Update(DatVe datVe)
        {
            string sql = @"UPDATE datve SET ma_nhan_vien = @maNhanVien, ma_khach_hang = @maKhachHang, 
                          ma_suat_chieu = @maSuatChieu, ngay_dat = @ngayDat, gio_dat = @gioDat, 
                          tong_tien = @tongTien WHERE ma_dat_ve = @maDatVe";

            try
            {
                using (var conn = DBConnect.GetConnection())
                using (var cmd = new MySqlCommand(sql, conn))
                {
                    cmd.Parameters.AddWithValue("@maDatVe", datVe.MaDatVe);
                    cmd.Parameters.AddWithValue("@maNhanVien", datVe.MaNhanVien);
                    cmd.Parameters.AddWithValue("@maKhachHang", datVe.MaKhachHang);
                    cmd.Parameters.AddWithValue("@maSuatChieu", datVe.MaSuatChieu);
                    cmd.Parameters.AddWithValue("@ngayDat", datVe.NgayDat);
                    cmd.Parameters.AddWithValue("@gioDat", datVe.GioDat);
                    cmd.Parameters.AddWithValue("@tongTien", datVe.TongTien);

                    return cmd.ExecuteNonQuery() > 0;
                }
            }
            catch (Exception ex)
            {
                Console.WriteLine("Error in Update: " + ex.Message);
                return false;
            }
        }

        public bool Delete(int maDatVe)
        {
            string sql = "DELETE FROM datve WHERE ma_dat_ve = @maDatVe";

            try
            {
                using (var conn = DBConnect.GetConnection())
                using (var cmd = new MySqlCommand(sql, conn))
                {
                    cmd.Parameters.AddWithValue("@maDatVe", maDatVe);
                    return cmd.ExecuteNonQuery() > 0;
                }
            }
            catch (Exception ex)
            {
                Console.WriteLine("Error in Delete: " + ex.Message);
                return false;
            }
        }

        public DatVe FindById(int maDatVe)
        {
            string sql = "SELECT * FROM datve WHERE ma_dat_ve = @maDatVe";
            DatVe dv = null;

            try
            {
                using (var conn = DBConnect.GetConnection())
                using (var cmd = new MySqlCommand(sql, conn))
                {
                    cmd.Parameters.AddWithValue("@maDatVe", maDatVe);
                    using (var reader = cmd.ExecuteReader())
                    {
                        if (reader.Read())
                        {
                            dv = new DatVe
                            {
                                MaDatVe = Convert.ToInt32(reader["ma_dat_ve"]),
                                MaNhanVien = reader["ma_nhan_vien"].ToString(),
                                MaKhachHang = reader["ma_khach_hang"].ToString(),
                                MaSuatChieu = Convert.ToInt32(reader["ma_suat_chieu"]),
                                NgayDat = Convert.ToDateTime(reader["ngay_dat"]),
                                GioDat = (TimeSpan)reader["gio_dat"],
                                TongTien = Convert.ToDecimal(reader["tong_tien"])
                            };
                        }
                    }
                }
            }
            catch (Exception ex)
            {
                Console.WriteLine("Error in FindById: " + ex.Message);
            }
            return dv;
        }

        public List<DatVe> FindByDate(DateTime ngayDat)
        {
            List<DatVe> list = new List<DatVe>();
            string sql = "SELECT * FROM datve WHERE DATE(ngay_dat) = DATE(@ngayDat)";

            try
            {
                using (var conn = DBConnect.GetConnection())
                using (var cmd = new MySqlCommand(sql, conn))
                {
                    cmd.Parameters.AddWithValue("@ngayDat", ngayDat);
                    using (var reader = cmd.ExecuteReader())
                    {
                        while (reader.Read())
                        {
                            DatVe dv = new DatVe
                            {
                                MaDatVe = Convert.ToInt32(reader["ma_dat_ve"]),
                                MaNhanVien = reader["ma_nhan_vien"].ToString(),
                                MaKhachHang = reader["ma_khach_hang"].ToString(),
                                MaSuatChieu = Convert.ToInt32(reader["ma_suat_chieu"]),
                                NgayDat = Convert.ToDateTime(reader["ngay_dat"]),
                                GioDat = (TimeSpan)reader["gio_dat"],
                                TongTien = Convert.ToDecimal(reader["tong_tien"])
                            };
                            list.Add(dv);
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

        public decimal GetTotalRevenue(DateTime fromDate, DateTime toDate)
        {
            string sql = @"SELECT COALESCE(SUM(tong_tien), 0) FROM datve 
                          WHERE ngay_dat BETWEEN @fromDate AND @toDate";

            try
            {
                using (var conn = DBConnect.GetConnection())
                using (var cmd = new MySqlCommand(sql, conn))
                {
                    cmd.Parameters.AddWithValue("@fromDate", fromDate);
                    cmd.Parameters.AddWithValue("@toDate", toDate);
                    return Convert.ToDecimal(cmd.ExecuteScalar());
                }
            }
            catch (Exception ex)
            {
                Console.WriteLine("Error in GetTotalRevenue: " + ex.Message);
                return 0;
            }
        }
    }
}
