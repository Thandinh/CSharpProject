-- Script kiểm tra dữ liệu cho chức năng Suất chiếu

-- 1. Kiểm tra có phim không
SELECT COUNT(*) as 'Số phim', 'phim' as 'Bảng' FROM phim
UNION ALL
-- 2. Kiểm tra có phòng chiếu không
SELECT COUNT(*), 'phongchieu' FROM phongchieu
UNION ALL
-- 3. Kiểm tra có suất chiếu không
SELECT COUNT(*), 'suatchieu' FROM suatchieu;

-- 4. Xem chi tiết suất chiếu (nếu có)
SELECT 
    sc.ma_suat_chieu, 
    sc.ngay_chieu, 
    sc.gio_bat_dau,
    sc.ma_phim,
    p.ten_phim, 
    p.dao_dien, 
    p.thoi_luong,
    sc.ma_phong,
    pc.ten_phong 
FROM suatchieu sc 
LEFT JOIN phim p ON sc.ma_phim = p.ma_phim 
LEFT JOIN phongchieu pc ON sc.ma_phong = pc.ma_phong 
ORDER BY sc.ngay_chieu ASC, sc.gio_bat_dau ASC
LIMIT 10;

-- 5. Kiểm tra dữ liệu mẫu
SELECT 'Phim mẫu:' as Info;
SELECT ma_phim, ten_phim, dao_dien FROM phim LIMIT 3;

SELECT 'Phòng chiếu mẫu:' as Info;
SELECT ma_phong, ten_phong FROM phongchieu LIMIT 3;

-- 6. Nếu chưa có dữ liệu, chạy script này để insert mẫu:
/*
-- Insert phim mẫu
INSERT INTO phim (ma_phim, ten_phim, the_loai, dao_dien, quoc_gia, nam_phat_hanh, mo_ta, thoi_luong)
VALUES 
('P001', 'Avengers: Endgame', 'Hành động', 'Anthony Russo', 'Mỹ', 2019, 'Cuộc chiến chống lại Thanos', 181),
('P002', 'Parasite', 'Kịch', 'Bong Joon-ho', 'Hàn Quốc', 2019, 'Câu chuyện về hai gia đình', 132),
('P003', 'The Batman', 'Hành động', 'Matt Reeves', 'Mỹ', 2022, 'Người Dơi săn tội phạm', 176);

-- Insert phòng chiếu mẫu
INSERT INTO phongchieu (ma_phong, ten_phong, so_ghe)
VALUES 
('PC01', 'Phòng 1', 36),
('PC02', 'Phòng 2', 36),
('PC03', 'Phòng VIP', 36);

-- Insert suất chiếu mẫu
INSERT INTO suatchieu (ma_suat_chieu, ma_phim, ma_phong, ngay_chieu, gio_bat_dau)
VALUES 
(1, 'P001', 'PC01', '2026-03-10', '14:00:00'),
(2, 'P001', 'PC01', '2026-03-10', '18:00:00'),
(3, 'P002', 'PC02', '2026-03-11', '15:30:00'),
(4, 'P003', 'PC03', '2026-03-12', '20:00:00');
*/
