Connection conn = null;
PreparedStatement ps = null;

try {
conn = DBContext.getConnection();

String sql = "UPDATE beds SET bed_status = ? WHERE bed_id = ?";
ps = conn.prepareStatement(sql);

    ps.setString(1, "Đang sử dụng");
    ps.setString(2, "Bed_999"); // ví dụ

int rowsAffected = ps.executeUpdate();

    if (rowsAffected == 0) {
        System.out.println("Lỗi: Mã giường không tồn tại!");
    } else {
            System.out.println("Cập nhật trạng thái giường thành công.");
    }

            } catch (Exception e) {
        e.printStackTrace();

} finally {
        try { if (ps != null) ps.close(); } catch (Exception e) {}
        try { if (conn != null) conn.close(); } catch (Exception e) {}
        }