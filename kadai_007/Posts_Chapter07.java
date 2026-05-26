package kadai_007;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Date;

public class Posts_Chapter07 {

	public static void main(String[] args) {
		// TODO 自動生成されたメソッド・スタブ

		Connection con 		= null;
		PreparedStatement statement1 = null;
		Statement statement2 = null;
		
		String[][] postList = {
			{"1003", "2023-02-08","昨日の夜は徹夜でした・・","13"},
			{"1002", "2023-02-08","お疲れ様です！","12"},	
			{"1003", "2023-02-09","今日も頑張ります！","18"}, 
			{"1001", "2023-02-09","無理は禁物ですよ！","17"},
			{"1002", "2023-02-10","明日から連休ですね！","20"}
		};
		
		try {
			//データベースに接続
			con = DriverManager.getConnection(
					"jdbc:mysql://localhost/challenge_java",
					"root",
					"root"
					);
			System.out.println("データベース接続成功");
			
			String sqlInsert = "INSERT INTO posts (user_id, posted_at, post_content, likes) VALUES(?,?,?,?);";
			statement1 = con.prepareStatement(sqlInsert);
			
			//レコードの追加
			System.out.println("レコード追加を実行します");
			
			int rowCnt = 0;
			for( int i= 0; i < postList.length; i++) {
				statement1.setString(1, postList[i][0]);
				statement1.setString(2, postList[i][1]);
				statement1.setString(3, postList[i][2]);
				statement1.setString(4, postList[i][3]);
				

				rowCnt = statement1.executeUpdate();
				System.out.println(rowCnt + "件のレコードが追加されました");
			}
			
			//レコードの検索
			String sqlSelect = "SELECT posted_at,post_content,likes FROM posts WHERE user_id = 1002;";
			statement2 = con.createStatement();
			
			ResultSet result = statement2.executeQuery(sqlSelect);
			
			while(result.next()) {
				Date postedAt 	= result.getDate("posted_at");
				String content 	= result.getString("post_content");
				int likes		= result.getInt("likes");
				System.out.println(result.getRow() + "件目：投稿日時=" + postedAt + "／投稿内容=" + content + "いいね数=" + likes);
				
			}
			
		}catch(SQLException e) {
			System.out.println("エラー発生：" + e.getMessage());
		}finally {
			if(statement1 != null) {
				try { statement1.close();}catch(SQLException ignore) {}
			}
			if(statement2 != null) {
				try { statement2.close();}catch(SQLException ignore) {}
			}
			if(con != null) {
				try {con.close();}catch(SQLException ignore) {}
			}
		}
		
	}

}
