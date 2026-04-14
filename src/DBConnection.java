import java.sql.*;




public class DBConnection {

	private static Connection connection;
	private static Statement statement;
	private static ResultSet rs;
	   
	   
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String databaseURL = "jdbc:mysql://localhost:3340/vtigercrm4_2";
        String user = "root";
        String password = "";
        connection = null;
       
        
        try {
            Class.forName("com.mysql.jdbc.Driver");
            System.out.println("Connecting to Database...");            
            connection = DriverManager.getConnection(databaseURL, user, password);
            if (connection != null) {
                System.out.println("Connected to the Database...");
            }
        } catch (SQLException ex) {
           ex.printStackTrace();
        }
        catch (ClassNotFoundException ex) {
           ex.printStackTrace();
        }
        
       
        
        //String updatequery="update leaddetails set lastname='Sing is king' where lastname='Modi1'";
        //DMLQuery(updatequery);
        
        String updatequery="delete from leaddetails where lastname like '%Sing is king%'";
        DMLQuery(updatequery);
        
      //String updatequery="insert into leaddetails(lastname,company) values('XXXX','YYYY')";
      // DMLQuery(updatequery);
        
        String selquery="select * from leaddetails";
        selectQuery(selquery);

	}
	
	
	public static void selectQuery(String query)
	{		
		try {            
            statement = connection.createStatement();
            rs = statement.executeQuery(query);

            while(rs.next()){
               
                String firstname= rs.getString("firstname");               
                String lastname=rs.getString("lastname");
               
                System.out.println(firstname+"  "+lastname);
            }
        } catch (SQLException ex) {
           ex.printStackTrace();
        }
	}
	
	public static void DMLQuery(String query)
	{		
		try {            
            statement = connection.createStatement();
            statement.executeUpdate(query);           
        } catch (SQLException ex) {
           ex.printStackTrace();
        }
	}

}
