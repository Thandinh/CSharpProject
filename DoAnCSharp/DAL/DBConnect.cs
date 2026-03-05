using System;
using System.Configuration;
using MySql.Data.MySqlClient;

namespace DoAnCSharp.DAL
{
    public static class DBConnect
    {
        private static string connectionString = ConfigurationManager.ConnectionStrings["CinemaDB"].ConnectionString;

        public static MySqlConnection GetConnection()
        {
            MySqlConnection connection = null;
            try
            {
                connection = new MySqlConnection(connectionString);
                connection.Open();
            }
            catch (Exception ex)
            {
                Console.WriteLine("Lỗi kết nối database: " + ex.Message);
            }
            return connection;
        }

        public static bool TestConnection()
        {
            try
            {
                using (var conn = GetConnection())
                {
                    if (conn != null && conn.State == System.Data.ConnectionState.Open)
                    {
                        Console.WriteLine("Kết nối MySQL thành công!");
                        return true;
                    }
                }
            }
            catch (Exception ex)
            {
                Console.WriteLine("Lỗi: " + ex.Message);
            }
            return false;
        }
    }
}
