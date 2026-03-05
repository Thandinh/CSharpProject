# HƯỚNG DẪN CHẠY DỰ ÁN NHANH

## Bước 1: Cài đặt MySQL Connector (QUAN TRỌNG!)

### Cách 1: Sử dụng NuGet (Khuyến nghị)
1. Trong Visual Studio, mở Solution
2. Click chuột phải vào Project → **Manage NuGet Packages**
3. Click tab **Browse**
4. Tìm kiếm: **MySql.Data**
5. Click **Install** phiên bản mới nhất
6. Click **OK** để đồng ý cài đặt

### Cách 2: Package Manager Console
```powershell
Install-Package MySql.Data
```

## Bước 2: Cấu hình Database

### 2.1. Đảm bảo MySQL đang chạy
- Mở MySQL Workbench hoặc phpMyAdmin
- Kiểm tra database: `db_rapchieuphimswing` đã tồn tại

### 2.2. Cập nhật Connection String
Mở file **App.config** và sửa:
```xml
<connectionStrings>
  <add name="CinemaDB" 
       connectionString="Server=localhost;Database=db_rapchieuphimswing;Uid=root;Pwd=;" 
       providerName="MySql.Data.MySqlClient"/>
</connectionStrings>
```

**Lưu ý:** 
- Thay `Pwd=;` thành `Pwd=your_password;` nếu MySQL của bạn có mật khẩu
- Thay `localhost` nếu MySQL ở máy khác

### 2.3. Script tạo dữ liệu mẫu (nếu chưa có)

```sql
-- Tạo database
CREATE DATABASE IF NOT EXISTS db_rapchieuphimswing;
USE db_rapchieuphimswing;

-- Bảng nhân viên
CREATE TABLE IF NOT EXISTS nhanvien (
    ma_nhan_vien VARCHAR(20) PRIMARY KEY,
    ho_ten VARCHAR(100) NOT NULL,
    sdt VARCHAR(15),
    gioi_tinh BOOLEAN,
    dia_chi VARCHAR(200),
    chuc_vu VARCHAR(50),
    ten_tai_khoan VARCHAR(50) UNIQUE,
    mat_khau VARCHAR(100),
    tinh_trang BOOLEAN,
    ngay_sinh DATE
);

-- Thêm tài khoản admin mẫu
INSERT INTO nhanvien VALUES 
('NV001', 'Nguyễn Văn Admin', '0123456789', 1, 'Hà Nội', 'Quản lý', 'admin', '123456', 1, '1990-01-01');

-- Bảng khách hàng
CREATE TABLE IF NOT EXISTS khachhang (
    sdt VARCHAR(15) PRIMARY KEY,
    ho_ten VARCHAR(100) NOT NULL,
    gioi_tinh BOOLEAN,
    dia_chi VARCHAR(200),
    ngay_sinh DATE
);

-- Bảng phim
CREATE TABLE IF NOT EXISTS phim (
    ma_phim VARCHAR(20) PRIMARY KEY,
    ten_phim VARCHAR(200) NOT NULL,
    the_loai VARCHAR(100),
    dao_dien VARCHAR(100),
    quoc_gia VARCHAR(50),
    nam_phat_hanh INT,
    mo_ta TEXT,
    thoi_luong INT
);

-- Bảng phòng chiếu
CREATE TABLE IF NOT EXISTS phongchieu (
    ma_phong VARCHAR(20) PRIMARY KEY,
    ten_phong VARCHAR(100) NOT NULL
);

-- Bảng suất chiếu
CREATE TABLE IF NOT EXISTS suatchieu (
    ma_suat_chieu INT AUTO_INCREMENT PRIMARY KEY,
    ngay_chieu DATE NOT NULL,
    gio_bat_dau TIME NOT NULL,
    ma_phong VARCHAR(20),
    ma_phim VARCHAR(20),
    FOREIGN KEY (ma_phong) REFERENCES phongchieu(ma_phong),
    FOREIGN KEY (ma_phim) REFERENCES phim(ma_phim)
);

-- Bảng đặt vé
CREATE TABLE IF NOT EXISTS datve (
    ma_dat_ve INT AUTO_INCREMENT PRIMARY KEY,
    ma_nhan_vien VARCHAR(20),
    ma_khach_hang VARCHAR(15),
    ma_suat_chieu INT,
    ngay_dat DATE NOT NULL,
    gio_dat TIME NOT NULL,
    tong_tien DECIMAL(10,2),
    FOREIGN KEY (ma_nhan_vien) REFERENCES nhanvien(ma_nhan_vien),
    FOREIGN KEY (ma_khach_hang) REFERENCES khachhang(sdt),
    FOREIGN KEY (ma_suat_chieu) REFERENCES suatchieu(ma_suat_chieu)
);

-- Bảng chi tiết đặt vé
CREATE TABLE IF NOT EXISTS chitietdatve (
    id INT AUTO_INCREMENT PRIMARY KEY,
    ma_dat_ve INT,
    ma_ghe VARCHAR(10),
    ma_phong VARCHAR(20),
    gia_ve DECIMAL(10,2),
    FOREIGN KEY (ma_dat_ve) REFERENCES datve(ma_dat_ve),
    FOREIGN KEY (ma_phong) REFERENCES phongchieu(ma_phong)
);
```

## Bước 3: Chạy ứng dụng

1. Mở Visual Studio
2. Load solution (**DoAnCSharp.sln**)
3. Build solution: **Ctrl + Shift + B**
4. Chạy: **F5**

## Bước 4: Đăng nhập
- **Username:** admin
- **Password:** 123456

## Lỗi thường gặp và cách khắc phục

### Lỗi 1: "Could not load file or assembly 'MySql.Data'"
**Giải pháp:**
- Cài đặt lại MySql.Data qua NuGet
- Hoặc download MySQL Connector/NET từ: https://dev.mysql.com/downloads/connector/net/

### Lỗi 2: "Unable to connect to any of the specified MySQL hosts"
**Giải pháp:**
- Kiểm tra MySQL service đã chạy chưa
- Kiểm tra connection string trong App.config
- Kiểm tra tường lửa có chặn port 3306 không

### Lỗi 3: "Unknown database 'db_rapchieuphimswing'"
**Giải pháp:**
- Tạo database bằng script ở Bước 2.3
- Hoặc import database từ file backup của bạn

### Lỗi 4: Build failed
**Giải pháp:**
- Clean solution: Build → Clean Solution
- Rebuild: Build → Rebuild Solution
- Kiểm tra .NET Framework 4.7.2 đã cài đặt

## Cấu trúc thư mục sau khi build thành công

```
DoAnCSharp/
├── bin/
│   └── Debug/
│       ├── DoAnCSharp.exe          ← File chạy ứng dụng
│       ├── DoAnCSharp.exe.config
│       └── MySql.Data.dll
├── Models/                         ← 7 model classes
├── DAL/                           ← 14 DAO classes
├── BLL/                           ← 7 service classes  
├── Views/                         ← Forms và UserControls
│   ├── LoginForm.cs
│   ├── MainForm.cs
│   └── UserControls/
│       └── KhachHangControl.cs   ← Ví dụ hoàn chỉnh
└── README.md                      ← Tài liệu chi tiết
```

## Các chức năng đã hoàn thành

✅ **Đăng nhập/Đăng xuất**
✅ **Quản lý Khách hàng** (CRUD đầy đủ)
- Thêm khách hàng mới
- Sửa thông tin khách hàng
- Xóa khách hàng
- Tìm kiếm và hiển thị danh sách

⚠️ **Các module còn lại** - Bạn có thể tham khảo KhachHangControl để phát triển:
- Quản lý Phim
- Quản lý Nhân viên
- Quản lý Suất chiếu
- Đặt vé
- Quản lý Hóa đơn
- Thống kê doanh thu

## Phát triển thêm các module

Để tạo module mới (ví dụ: Quản lý Phim), làm theo các bước:

1. **Tạo UserControl mới** (tương tự KhachHangControl):
   - PhimControl.cs
   - PhimControl.Designer.cs

2. **Copy code từ KhachHangControl** và chỉnh sửa:
   - Đổi KhachHang → Phim
   - Đổi KhachHangService → PhimService
   - Điều chỉnh các trường input phù hợp với Phim

3. **Thêm vào MainForm**:
```csharp
private void menuQLPhim_Click(object sender, EventArgs e)
{
    LoadUserControl(new PhimControl());
}
```

4. **Cập nhật DoAnCSharp.csproj**:
```xml
<Compile Include="Views\UserControls\PhimControl.cs">
  <SubType>UserControl</SubType>
</Compile>
<Compile Include="Views\UserControls\PhimControl.Designer.cs">
  <DependentUpon>PhimControl.cs</DependentUpon>
</Compile>
```

## Tối ưu hóa đề xuất

1. **Async/Await** cho các thao tác database
2. **Caching** dữ liệu thường dùng
3. **Logging** để debug dễ dàng
4. **Validation** nâng cao với Regex
5. **Export PDF** cho hóa đơn
6. **Backup/Restore** database

## Liên hệ hỗ trợ

Nếu gặp vấn đề:
1. Kiểm tra README.md
2. Kiểm tra database đã import đúng chưa
3. Kiểm tra connection string
4. Rebuild solution

---
**Chúc bạn thành công! 🎉**
