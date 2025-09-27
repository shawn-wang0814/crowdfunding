package com.atguigu.crowd.test;

import java.sql.Connection;
import java.sql.SQLException;

import javax.sql.DataSource;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

import com.atguigu.crowd.entity.Admin;
import com.atguigu.crowd.mapper.AdminMapper;
import com.atguigu.crowd.service.api.AdminService;
import com.atguigu.crowd.util.CrowdUtil;

// 鍦ㄧ被涓婃爣璁板繀瑕佺殑娉ㄨВ锛孲pring鏁村悎Junit
@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(locations = {"classpath:spring-persist-mybatis.xml", "classpath:spring-persist-tx.xml"})
public class CrowdTest {
	
	@Autowired
	private DataSource dataSource;
	
	@Autowired
	private AdminMapper adminMapper;
	
	@Autowired
	private AdminService adminService;
	
//	@Test
//	public void testInsert() {
//		for(int i=0;i<238;i++) {
//			adminMapper.insert(new Admin(null,"loginAcct"+i,"userPswd"+1,"userName"+1,"eamil"+1,null));
//		}
//	}
//	
//	
//	
//	@Test
//	public void testTx() {
//		String pwdString = "123456";
//		String pwdmd5 = CrowdUtil.md5(pwdString);
//		Admin admin = new Admin(null, "tom",pwdmd5 , "鏉扮憺", "jerry@qq.com", null);
//		adminService.saveAdmin(admin);
//	}
//	
	@Test
	public void testLog() {
		
		// 1.鑾峰彇Logger瀵硅薄锛岃繖閲屼紶鍏ョ殑Class瀵硅薄灏辨槸褰撳墠鎵撳嵃鏃ュ織鐨勭被
		Logger logger = LoggerFactory.getLogger(CrowdTest.class);
		
		// 2.鏍规嵁涓嶅悓鏃ュ織绾у埆鎵撳嵃鏃ュ織
		logger.debug("Hello I am Debug level!!!");
		logger.debug("Hello I am Debug level!!!");
		logger.debug("Hello I am Debug level!!!");
		
		logger.info("Info level!!!");
		logger.info("Info level!!!");
		logger.info("Info level!!!");
		
		logger.warn("Warn level!!!");
		logger.warn("Warn level!!!");
		logger.warn("Warn level!!!");
		
		logger.error("Error level!!!");
		logger.error("Error level!!!");
		logger.error("Error level!!!");
	}
	
//	@Test
//	public void testInsertAdmin() {
//		Admin admin = new Admin(null, "tom", "123123", "姹ゅ", "tom@qq.com", null);
//		int count = adminMapper.insert(admin);
//		
//		// 濡傛灉鍦ㄥ疄闄呭紑鍙戜腑锛屾墍鏈夋兂鏌ョ湅鏁板�肩殑鍦版柟閮戒娇鐢╯ysout鏂瑰紡鎵撳嵃锛屼細缁欓」鐩笂绾胯繍琛屽甫鏉ラ棶棰橈紒
//		// sysout鏈川涓婃槸涓�涓狪O鎿嶄綔锛岄�氬父IO鐨勬搷浣滄槸姣旇緝娑堣�楁�ц兘鐨勩�傚鏋滈」鐩腑sysout寰堝锛岄偅涔堝鎬ц兘鐨勫奖鍝嶅氨姣旇緝澶т簡銆�
//		// 鍗充娇涓婄嚎鍓嶄笓闂ㄨ姳鏃堕棿鍒犻櫎浠ｇ爜涓殑sysout锛屼篃寰堝彲鑳芥湁閬楁紡锛岃�屼笖闈炲父楹荤儲銆�
//		// 鑰屽鏋滀娇鐢ㄦ棩蹇楃郴缁燂紝閭ｄ箞閫氳繃鏃ュ織绾у埆灏卞彲浠ユ壒閲忕殑鎺у埗淇℃伅鐨勬墦鍗般��
//		System.out.println("鍙楀奖鍝嶇殑琛屾暟="+count);
//	}
//	
//	@Test
//	public void testConnection() throws SQLException {
//		Connection connection = dataSource.getConnection();
//		System.out.println(connection);
//	}

}
