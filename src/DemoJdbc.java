import java.sql.*;

public class DemoJdbc {
    public static void main(String[] a)throws Exception
    {
        /*
        import package
        load and resister
        create connection
        create statement
        execute statement
        process the result
        close

         */

        int sid=102;
        String sname="vishesh";
        int marks=34;


        String url="jdbc:postgresql://localhost:5432/demo";
        String uname="postgres";
        String pass="vishu$2006";
        String sql="insert into student values(?,?,?)";
       // String sql="insert into student values (" +sid +",'"+sname+"'," +marks+ ")";
       // String sql="update student set sname='max' where sid=5";      update query
       // String sql="delete from student where sid=5";                 delete query

        Class.forName("org.postgresql.Driver");

        Connection con =DriverManager.getConnection(url,uname,pass);
        System.out.println("connection establised");
        PreparedStatement st=con.prepareStatement(sql);
      //boolean status=st.execute(sql);

        st.setInt(1,sid);
        st.setString(2,sname);
        st.setInt(3,marks);
        st.execute();
        //System.out.println(status);








//        ResultSet rs=st.executeQuery(sql);
//        rs.next();
//       String name=rs.getString("sname");
//        System.out.println("name of a student is "+ name);
//
//        while(rs.next())    //count the number of rows
//        {
//            System.out.print(rs.getInt(1)+"-");
//            System.out.print(rs.getString(2)+"-");
//            System.out.println(rs.getInt(3));
//        }



        con.close();
        System.out.println("connection closed");

    }

}
