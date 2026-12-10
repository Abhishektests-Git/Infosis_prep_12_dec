import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
public class BaseClass {
	public void setupClass() {
		WebDriver driver=new ChromeDriver();
	}
}
