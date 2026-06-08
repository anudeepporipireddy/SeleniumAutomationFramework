package tests;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import base.BaseTest;
import factory.Driverfactory;
import pages.LoginPage;
import utils.ExcelUtils;
@Listeners(listeners.TestListner.class)
public class Logintest extends BaseTest {	
@DataProvider(name = "logindata")
public Object[][] data() throws IOException{
	return ExcelUtils.getExcelData();	
}
	@Test(dataProvider = "logindata")
	public void logintest(String username, String password) {
		LoginPage lp = new LoginPage(Driverfactory.getDriver());
		lp.enterUsername(username);
		lp.enterPassword(password);
		lp.clickLogin();
		
	}
}
	
