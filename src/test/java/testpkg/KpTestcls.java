package testpkg;

import org.testng.annotations.Test;

import basepkg.KpBase;
import pagepkg.KpPageCls;
import utilitiespkg.ExcelUtils;

public class KpTestcls extends KpBase {
	
			@Test
			public void verifyLogin()
			{
				KpPageCls ob = new KpPageCls(driver);
				
				String xl = "C:\\Users\\harig\\OneDrive\\Documents\\exceltestng.xlsx";
				String Sheet="Sheet1";
				int rowCount = ExcelUtils.getRowCount(xl, Sheet);
				for(int i=1;i<=rowCount;i++)
				{
					String UserName = ExcelUtils.getCellValue(xl, Sheet, i, 0);
					System.out.println("User name-----------"+UserName);
					String pwd=ExcelUtils.getCellValue(xl, Sheet, i, 1);
					System.out.println("Password-----------"+pwd);
					
					ob.logMainclk();
					ob.enterText(UserName, pwd);
					ob.loginclk();
					
				}
			}

}

