namespace DoAnCSharp.Views
{
    partial class MainForm
    {
        /// <summary>
        /// Required designer variable.
        /// </summary>
        private System.ComponentModel.IContainer components = null;

        /// <summary>
        /// Clean up any resources being used.
        /// </summary>
        /// <param name="disposing">true if managed resources should be disposed; otherwise, false.</param>
        protected override void Dispose(bool disposing)
        {
            if (disposing && (components != null))
            {
                components.Dispose();
            }
            base.Dispose(disposing);
        }

        #region Windows Form Designer generated code

        /// <summary>
        /// Required method for Designer support - do not modify
        /// the contents of this method with the code editor.
        /// </summary>
        private void InitializeComponent()
        {
            this.menuStrip = new System.Windows.Forms.MenuStrip();
            this.menuHeThong = new System.Windows.Forms.ToolStripMenuItem();
            this.menuDangXuat = new System.Windows.Forms.ToolStripMenuItem();
            this.menuThoat = new System.Windows.Forms.ToolStripMenuItem();
            this.menuQuanLy = new System.Windows.Forms.ToolStripMenuItem();
            this.menuQLPhim = new System.Windows.Forms.ToolStripMenuItem();
            this.menuQLSuatChieu = new System.Windows.Forms.ToolStripMenuItem();
            this.menuQLNhanVien = new System.Windows.Forms.ToolStripMenuItem();
            this.menuQLKhachHang = new System.Windows.Forms.ToolStripMenuItem();
            this.menuBanVe = new System.Windows.Forms.ToolStripMenuItem();
            this.menuDatVe = new System.Windows.Forms.ToolStripMenuItem();
            this.menuQLHoaDon = new System.Windows.Forms.ToolStripMenuItem();
            this.menuThongKe = new System.Windows.Forms.ToolStripMenuItem();
            this.menuThongKeDoanhThu = new System.Windows.Forms.ToolStripMenuItem();
            this.statusStrip = new System.Windows.Forms.StatusStrip();
            this.lblStatusUser = new System.Windows.Forms.ToolStripStatusLabel();
            this.lblStatusTime = new System.Windows.Forms.ToolStripStatusLabel();
            this.panelContent = new System.Windows.Forms.Panel();
            this.lblWelcome = new System.Windows.Forms.Label();
            this.menuStrip.SuspendLayout();
            this.statusStrip.SuspendLayout();
            this.panelContent.SuspendLayout();
            this.SuspendLayout();
            // 
            // menuStrip
            // 
            this.menuStrip.Items.AddRange(new System.Windows.Forms.ToolStripItem[] {
            this.menuHeThong,
            this.menuQuanLy,
            this.menuBanVe,
            this.menuThongKe});
            this.menuStrip.Location = new System.Drawing.Point(0, 0);
            this.menuStrip.Name = "menuStrip";
            this.menuStrip.Size = new System.Drawing.Size(1200, 24);
            this.menuStrip.TabIndex = 0;
            this.menuStrip.Text = "menuStrip1";
            // 
            // menuHeThong
            // 
            this.menuHeThong.DropDownItems.AddRange(new System.Windows.Forms.ToolStripItem[] {
            this.menuDangXuat,
            this.menuThoat});
            this.menuHeThong.Name = "menuHeThong";
            this.menuHeThong.Size = new System.Drawing.Size(69, 20);
            this.menuHeThong.Text = "Hệ thống";
            // 
            // menuDangXuat
            // 
            this.menuDangXuat.Name = "menuDangXuat";
            this.menuDangXuat.Size = new System.Drawing.Size(180, 22);
            this.menuDangXuat.Text = "Đăng xuất";
            this.menuDangXuat.Click += new System.EventHandler(this.menuDangXuat_Click);
            // 
            // menuThoat
            // 
            this.menuThoat.Name = "menuThoat";
            this.menuThoat.Size = new System.Drawing.Size(180, 22);
            this.menuThoat.Text = "Thoát";
            this.menuThoat.Click += new System.EventHandler(this.menuThoat_Click);
            // 
            // menuQuanLy
            // 
            this.menuQuanLy.DropDownItems.AddRange(new System.Windows.Forms.ToolStripItem[] {
            this.menuQLPhim,
            this.menuQLSuatChieu,
            this.menuQLNhanVien,
            this.menuQLKhachHang});
            this.menuQuanLy.Name = "menuQuanLy";
            this.menuQuanLy.Size = new System.Drawing.Size(60, 20);
            this.menuQuanLy.Text = "Quản lý";
            // 
            // menuQLPhim
            // 
            this.menuQLPhim.Name = "menuQLPhim";
            this.menuQLPhim.Size = new System.Drawing.Size(180, 22);
            this.menuQLPhim.Text = "Quản lý phim";
            this.menuQLPhim.Click += new System.EventHandler(this.menuQLPhim_Click);
            // 
            // menuQLSuatChieu
            // 
            this.menuQLSuatChieu.Name = "menuQLSuatChieu";
            this.menuQLSuatChieu.Size = new System.Drawing.Size(180, 22);
            this.menuQLSuatChieu.Text = "Quản lý suất chiếu";
            this.menuQLSuatChieu.Click += new System.EventHandler(this.menuQLSuatChieu_Click);
            // 
            // menuQLNhanVien
            // 
            this.menuQLNhanVien.Name = "menuQLNhanVien";
            this.menuQLNhanVien.Size = new System.Drawing.Size(180, 22);
            this.menuQLNhanVien.Text = "Quản lý nhân viên";
            this.menuQLNhanVien.Click += new System.EventHandler(this.menuQLNhanVien_Click);
            // 
            // menuQLKhachHang
            // 
            this.menuQLKhachHang.Name = "menuQLKhachHang";
            this.menuQLKhachHang.Size = new System.Drawing.Size(180, 22);
            this.menuQLKhachHang.Text = "Quản lý khách hàng";
            this.menuQLKhachHang.Click += new System.EventHandler(this.menuQLKhachHang_Click);
            // 
            // menuBanVe
            // 
            this.menuBanVe.DropDownItems.AddRange(new System.Windows.Forms.ToolStripItem[] {
            this.menuDatVe,
            this.menuQLHoaDon});
            this.menuBanVe.Name = "menuBanVe";
            this.menuBanVe.Size = new System.Drawing.Size(54, 20);
            this.menuBanVe.Text = "Bán vé";
            // 
            // menuDatVe
            // 
            this.menuDatVe.Name = "menuDatVe";
            this.menuDatVe.Size = new System.Drawing.Size(180, 22);
            this.menuDatVe.Text = "Đặt vé";
            this.menuDatVe.Click += new System.EventHandler(this.menuDatVe_Click);
            // 
            // menuQLHoaDon
            // 
            this.menuQLHoaDon.Name = "menuQLHoaDon";
            this.menuQLHoaDon.Size = new System.Drawing.Size(180, 22);
            this.menuQLHoaDon.Text = "Quản lý hóa đơn";
            this.menuQLHoaDon.Click += new System.EventHandler(this.menuQLHoaDon_Click);
            // 
            // menuThongKe
            // 
            this.menuThongKe.DropDownItems.AddRange(new System.Windows.Forms.ToolStripItem[] {
            this.menuThongKeDoanhThu});
            this.menuThongKe.Name = "menuThongKe";
            this.menuThongKe.Size = new System.Drawing.Size(68, 20);
            this.menuThongKe.Text = "Thống kê";
            // 
            // menuThongKeDoanhThu
            // 
            this.menuThongKeDoanhThu.Name = "menuThongKeDoanhThu";
            this.menuThongKeDoanhThu.Size = new System.Drawing.Size(180, 22);
            this.menuThongKeDoanhThu.Text = "Thống kê doanh thu";
            this.menuThongKeDoanhThu.Click += new System.EventHandler(this.menuThongKeDoanhThu_Click);
            // 
            // statusStrip
            // 
            this.statusStrip.Items.AddRange(new System.Windows.Forms.ToolStripItem[] {
            this.lblStatusUser,
            this.lblStatusTime});
            this.statusStrip.Location = new System.Drawing.Point(0, 678);
            this.statusStrip.Name = "statusStrip";
            this.statusStrip.Size = new System.Drawing.Size(1200, 22);
            this.statusStrip.TabIndex = 1;
            this.statusStrip.Text = "statusStrip1";
            // 
            // lblStatusUser
            // 
            this.lblStatusUser.Name = "lblStatusUser";
            this.lblStatusUser.Size = new System.Drawing.Size(118, 17);
            this.lblStatusUser.Text = "Người dùng: ";
            // 
            // lblStatusTime
            // 
            this.lblStatusTime.Name = "lblStatusTime";
            this.lblStatusTime.Size = new System.Drawing.Size(1067, 17);
            this.lblStatusTime.Spring = true;
            this.lblStatusTime.Text = "Thời gian: ";
            this.lblStatusTime.TextAlign = System.Drawing.ContentAlignment.MiddleRight;
            // 
            // panelContent
            // 
            this.panelContent.BackColor = System.Drawing.Color.White;
            this.panelContent.Controls.Add(this.lblWelcome);
            this.panelContent.Dock = System.Windows.Forms.DockStyle.Fill;
            this.panelContent.Location = new System.Drawing.Point(0, 24);
            this.panelContent.Name = "panelContent";
            this.panelContent.Size = new System.Drawing.Size(1200, 654);
            this.panelContent.TabIndex = 2;
            // 
            // lblWelcome
            // 
            this.lblWelcome.Dock = System.Windows.Forms.DockStyle.Fill;
            this.lblWelcome.Font = new System.Drawing.Font("Segoe UI", 24F, System.Drawing.FontStyle.Bold);
            this.lblWelcome.ForeColor = System.Drawing.Color.FromArgb(((int)(((byte)(0)))), ((int)(((byte)(122)))), ((int)(((byte)(204)))));
            this.lblWelcome.Location = new System.Drawing.Point(0, 0);
            this.lblWelcome.Name = "lblWelcome";
            this.lblWelcome.Size = new System.Drawing.Size(1200, 654);
            this.lblWelcome.TabIndex = 0;
            this.lblWelcome.Text = "CHÀO MỪNG ĐẾN VỚI HỆ THỐNG QUẢN LÝ RẠP CHIẾU PHIM";
            this.lblWelcome.TextAlign = System.Drawing.ContentAlignment.MiddleCenter;
            // 
            // MainForm
            // 
            this.AutoScaleDimensions = new System.Drawing.SizeF(6F, 13F);
            this.AutoScaleMode = System.Windows.Forms.AutoScaleMode.Font;
            this.ClientSize = new System.Drawing.Size(1200, 700);
            this.Controls.Add(this.panelContent);
            this.Controls.Add(this.statusStrip);
            this.Controls.Add(this.menuStrip);
            this.MainMenuStrip = this.menuStrip;
            this.Name = "MainForm";
            this.StartPosition = System.Windows.Forms.FormStartPosition.CenterScreen;
            this.Text = "Hệ thống quản lý rạp chiếu phim";
            this.WindowState = System.Windows.Forms.FormWindowState.Maximized;
            this.Load += new System.EventHandler(this.MainForm_Load);
            this.menuStrip.ResumeLayout(false);
            this.menuStrip.PerformLayout();
            this.statusStrip.ResumeLayout(false);
            this.statusStrip.PerformLayout();
            this.panelContent.ResumeLayout(false);
            this.ResumeLayout(false);
            this.PerformLayout();

        }

        #endregion

        private System.Windows.Forms.MenuStrip menuStrip;
        private System.Windows.Forms.ToolStripMenuItem menuHeThong;
        private System.Windows.Forms.ToolStripMenuItem menuDangXuat;
        private System.Windows.Forms.ToolStripMenuItem menuThoat;
        private System.Windows.Forms.ToolStripMenuItem menuQuanLy;
        private System.Windows.Forms.ToolStripMenuItem menuQLPhim;
        private System.Windows.Forms.ToolStripMenuItem menuQLSuatChieu;
        private System.Windows.Forms.ToolStripMenuItem menuQLNhanVien;
        private System.Windows.Forms.ToolStripMenuItem menuQLKhachHang;
        private System.Windows.Forms.ToolStripMenuItem menuBanVe;
        private System.Windows.Forms.ToolStripMenuItem menuDatVe;
        private System.Windows.Forms.ToolStripMenuItem menuQLHoaDon;
        private System.Windows.Forms.ToolStripMenuItem menuThongKe;
        private System.Windows.Forms.ToolStripMenuItem menuThongKeDoanhThu;
        private System.Windows.Forms.StatusStrip statusStrip;
        private System.Windows.Forms.ToolStripStatusLabel lblStatusUser;
        private System.Windows.Forms.ToolStripStatusLabel lblStatusTime;
        private System.Windows.Forms.Panel panelContent;
        private System.Windows.Forms.Label lblWelcome;
    }
}
