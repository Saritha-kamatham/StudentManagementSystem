import java.sql.*;

public class StudentDAO {

    public void addStudent(Student s) {

        String query =
        "INSERT INTO Student VALUES(?,?,?,?,?,?)";

        try(Connection con =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(query)) {

            ps.setInt(1,s.getStudentId());
            ps.setString(2,s.getName());
            ps.setString(3,s.getBranch());
            ps.setInt(4,s.getYear());
            ps.setString(5,s.getEmail());
            ps.setDouble(6,s.getCgpa());

            int rows = ps.executeUpdate();

            System.out.println(rows+
                    " Student Inserted");

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
    public void viewStudents() {

        String query =
        "SELECT * FROM Student";

        try(Connection con =
                    DBConnection.getConnection();

            Statement st =
                    con.createStatement();

            ResultSet rs =
                    st.executeQuery(query)) {

            while(rs.next()) {

                System.out.println(
                        rs.getInt("student_id")
                        +" "+
                        rs.getString("name")
                        +" "+
                        rs.getString("branch")
                        +" "+
                        rs.getInt("year")
                        +" "+
                        rs.getString("email")
                        +" "+
                        rs.getDouble("cgpa")
                );
            }

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
    public void searchById(int id) {

        String query =
        "SELECT * FROM Student WHERE student_id=?";

        try(Connection con =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(query)) {

            ps.setInt(1,id);

            ResultSet rs = ps.executeQuery();

            while(rs.next()) {

                System.out.println(
                        rs.getInt("student_id")
                        +" "+
                        rs.getString("name")
                );
            }

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
    public void searchByName(String name) {

        String query =
        "SELECT * FROM Student WHERE name=?";

        try(Connection con =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(query)) {

            ps.setString(1,name);

            ResultSet rs = ps.executeQuery();

            while(rs.next()) {

                System.out.println(
                        rs.getInt("student_id")
                        +" "+
                        rs.getString("name")
                );
            }

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
    public void updateStudent(int id,
            double cgpa) {

		String query =
		"UPDATE Student SET cgpa=? WHERE student_id=?";
		
		try(Connection con =
		  DBConnection.getConnection();
		
		PreparedStatement ps =
		  con.prepareStatement(query)) {
		
		ps.setDouble(1,cgpa);
		ps.setInt(2,id);
		
		int rows = ps.executeUpdate();
		
		System.out.println(rows+
		  " Student Updated");
		
		} catch(Exception e) {
		e.printStackTrace();
		}
    }
    public void deleteStudent(int id) {

        String query =
        "DELETE FROM Student WHERE student_id=?";

        try(Connection con =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(query)) {

            ps.setInt(1,id);

            int rows = ps.executeUpdate();

            System.out.println(rows+
                    " Student Deleted");

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
    public void topFiveStudents() {

        String query =
        "SELECT * FROM Student ORDER BY cgpa DESC LIMIT 5";

        try(Connection con =
                    DBConnection.getConnection();

            Statement st =
                    con.createStatement();

            ResultSet rs =
                    st.executeQuery(query)) {

            while(rs.next()) {

                System.out.println(
                        rs.getString("name")
                        +" "+
                        rs.getDouble("cgpa")
                );
            }

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
    public void branchWiseReport(String branch) {

        String query =
        "SELECT * FROM Student WHERE branch=?";

        try(Connection con =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(query)) {

            ps.setString(1,branch);

            ResultSet rs = ps.executeQuery();

            while(rs.next()) {

                System.out.println(
                        rs.getInt("student_id")
                        +" "+
                        rs.getString("name")
                        +" "+
                        rs.getDouble("cgpa")
                );
            }

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}
    