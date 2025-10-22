package Services;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Services {
	private static Scanner sc=new Scanner(System.in);
	 private static String url = "jdbc:postgresql://localhost:5432/school";
	    private static String user = "postgres";
	    private static String pswd = "1234";
	    private static Connection connection;
	    

	static {
		try {
			Class.forName("org.postgresql.Driver");
			connection =DriverManager.getConnection("jdbc:postgresql://localhost:5432/school",
					"postgres",
					"1234");
		} catch (ClassNotFoundException e1) {
			System.out.println("not connected");
			e1.printStackTrace();
		} catch (SQLException e) {
			System.out.println("connection failed");
			e.printStackTrace();
		}
	}
		
		public int save() {
			int res=0;
			System.out.println("enter student id");
			int id=sc.nextInt();
			System.out.println("enter name");
			String name=sc.nextLine();
			System.out.println("enter age");
			int age=sc.nextInt();
			
			String sql="INSERT INTO student(id,name,age) values(?,?,?)";
			
			try {
				PreparedStatement pstm=connection.prepareStatement(sql);
				pstm.setInt(1, id);
				pstm.setString(2, name);
				pstm.setInt(3, age);
				
				res=pstm.executeUpdate();
				pstm.close();
			} catch (SQLException e) {
				
				e.printStackTrace();
			}
			return res;
			
			
		}
		public void fetch() {
			String query="select*from student order by id";
			try {
			PreparedStatement ps=connection.prepareStatement(query);
			ResultSet rs=ps.executeQuery();
			System.out.println("\nid\tname\tage");
			while(rs.next()) {
				System.out.println(rs.getInt("id")+"\t"+rs.getString("name")+"\t"+rs.getInt("age"));
			}
			System.out.println("---------------------");
			rs.close();
			ps.close();
			}catch (Exception e) {
				e.printStackTrace();
				}
			
		}
		
		public int update() {
			int res=0;
			System.out.println("enter id to be updated ");
			int id=sc.nextInt();
			System.out.println("enter age to be updated");
			int age=sc.nextInt();
			String sql="update student set id=? where age=?";
			try {
				PreparedStatement pstm=connection.prepareStatement(sql);
				pstm.setInt(1, id);
				pstm.setInt(2, age);
				res=pstm.executeUpdate();
				pstm.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			return res;
		}
		public int delete() {
			int res=0;
			System.out.println("enter id to be deleted");
			int id=sc.nextInt();
			String sql="delete from student where id=?";
			try {
				PreparedStatement pstm=connection.prepareStatement(sql);
				pstm.setInt(1, id);
				res=pstm.executeUpdate();
				pstm.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			return res;
			
		}
		
		public void close() {
			try {
			if(connection !=null && !connection.isClosed()) {
				connection.close();
				}
				sc.close();
				System.out.println("exiting......");
			}catch(SQLException e){
				e.printStackTrace();
				
			}
				
			}
			
		}
		
		

	


