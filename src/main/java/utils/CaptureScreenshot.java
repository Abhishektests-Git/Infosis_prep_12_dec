package utils;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.devtools.latest.page.model.Screenshot;

public class CaptureScreenshot {
	public static String capture(WebDriver driver, String fileName) {
		String timeStamp=LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
		File sourceFile=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		Path filePath=Paths.get(System.getProperty("user.dir"),"screenshots",fileName+"_"+timeStamp+".png");
		try {Files.createDirectories(filePath.getParent());
			Files.copy(sourceFile.toPath(),filePath );
				}
		catch (IOException e) {
			throw new RuntimeException("Screenshot not captured",e);
		}
		return filePath.toString();
	}
}