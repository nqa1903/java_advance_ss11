public static String sanitizeInput(String input) {
    if (input == null) return null;

    // Loại bỏ các ký tự nguy hiểm
    input = input.replace("'", "");
    input = input.replace("--", "");
    input = input.replace(";", "");

    return input;
}

Connection conn = null;
Statement st = null;
ResultSet rs = null;

try {
conn = DBContext.getConnection();

String input = "' OR '1'='1' --"; // ví dụ input từ người dùng
input = sanitizeInput(input);

String sql = "SELECT * FROM patients WHERE name = '" + input + "'";
st = conn.createStatement();

rs = st.executeQuery(sql);

    while (rs.next()) {
        System.out.println(rs.getString("name"));
        }

        } catch (Exception e) {
        e.printStackTrace();

} finally {
        try { if (rs != null) rs.close(); } catch (Exception e) {}
        try { if (st != null) st.close(); } catch (Exception e) {}
        try { if (conn != null) conn.close(); } catch (Exception e) {}
        }