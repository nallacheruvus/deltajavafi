package co.sa.dbut;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import co.sa.mods.RegAddView;

public class DbUtilsCls implements DbConsts {
		static Connection conn=null;
		static {
			try {
				conn=DriverManager.getConnection(connStr, uname, pass);
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		
		public List<RegAddView> retRegAd(){
			List<RegAddView> li=new ArrayList<RegAddView>();
			try (Statement st = conn.createStatement();
					ResultSet rs = st.executeQuery(queryFirst)) 
			{
				while(rs.next()) {
					var r=new RegAddView(rs.getString(1), rs.getString(2), rs.getString(3));
					li.add(r);
				}
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			return li;
		}
		
		
}
