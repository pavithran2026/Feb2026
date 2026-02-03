package org.frameWork;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BaseClass {
	public static WebDriver driver;
	public static Actions a;
	public static Select s;

	public static void browserLaunch() {
		driver = new ChromeDriver();

	}

	public static void maximize() {
		driver.manage().window().maximize();

	}
	
	public static void closeTheBrwoser() {
		driver.close();

	}

	public static void loadURL(String url) {
		driver.get(url);

	}

	public static void takeScreenshot(WebDriver driver, String fileName) throws IOException {

		TakesScreenshot ts = (TakesScreenshot) driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File dest = new File("C:\\Users\\Pavithran Selvam\\eclipse-workspace\\BrowserLaunch\\Screenshots\\" + fileName + ".png");
		FileUtils.copyFile(src, dest);
	}

	public static void acceptAlert() {
		driver.switchTo().alert().accept();
	}

	public static void dismissAlert() {
		driver.switchTo().alert().dismiss();
	}

	public static String getAlertText() {
		return driver.switchTo().alert().getText();
	}

	public static void dragAndDrop(WebElement from, WebElement to) {
		a = new Actions(driver);
		a.dragAndDrop(from, to).perform();
	}


	public static void mouseHover(WebElement element) {

		a.moveToElement(element).perform();
	}

	public static void doubleClick(WebElement element) {
		a = new Actions(driver);
		a.doubleClick(element).perform();
	}

	public static String getCurrentWindowId() {
		return driver.getWindowHandle();
	}

	public static Set<String> getAllWindowIds() {
		return driver.getWindowHandles();
	}

	public static void switchToChildWindow() {
		String parent = driver.getWindowHandle();
		Set<String> allWindows = driver.getWindowHandles();

		for (String window : allWindows) {
			if (!window.equals(parent)) {
				driver.switchTo().window(window);
				break;
			}
		}
	}


	public static void clickElement(WebElement element) {
		element.click();
	}

	public static void sendKeysvalues(WebElement element, String value) {
		element.sendKeys(value);
	}

	public static void waitForElement(WebElement element) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(element));
	}

	//	public static String readExcel(String sheetName, int rowNum, int cellNum) throws IOException {
	//
	//		File f = new File("C:\\Users\\Pavithran Selvam\\eclipse-workspace\\FrameWorkSetup\\Excel\\Book1.xlsx");
	//		FileInputStream fis = new FileInputStream(f);
	//		Workbook wb = new XSSFWorkbook(fis);
	//
	//		Sheet s = wb.getSheet(sheetName);
	//		Row r = s.getRow(rowNum);
	//
	//		Cell c = r.getCell(cellNum);
	//
	//		// each cell type
	//		int cellType = c.getCellType();
	//
	//		// by default whether cell type ==1------>string cell
	//		// cell type otherthan 1---->numeric cell or date cell
	//
	//		String value = "";
	//		if (cellType == 1) {
	//
	//			value = c.getStringCellValue();
	//
	//		} else if (DateUtil.isCellDateFormatted(c)) {
	//
	//			Date dd = c.getDateCellValue();
	//			SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
	//			value = sdf.format(dd);
	//
	//		} else {
	//			double d = c.getNumericCellValue();
	//			long l = (long) d;
	//			value = String.valueOf(l);
	//
	//		}
	//
	//		return value;






}
