Connection conn = null;
PreparedStatement ps = null;
ResultSet rs = null;

try {
conn = DBContext.getConnection();

String sql = "SELECT name, quantity FROM drugs";
ps = conn.prepareStatement(sql);
rs = ps.executeQuery();

// Kiểm tra bảng rỗng
    if (!rs.isBeforeFirst()) {
        System.out.println("Kho không có thuốc nào.");
    } else {
            System.out.println("Danh sách thuốc:");
        
        while (rs.next()) {
String name = rs.getString("name");
int quantity = rs.getInt("quantity");

            System.out.println("Tên: " + name + " | Số lượng: " + quantity);
        }
                }

                } catch (Exception e) {
        e.printStackTrace();

} finally {
        try { if (rs != null) rs.close(); } catch (Exception e) {}
        try { if (ps != null) ps.close(); } catch (Exception e) {}
        try { if (conn != null) conn.close(); } catch (Exception e) {}
        }