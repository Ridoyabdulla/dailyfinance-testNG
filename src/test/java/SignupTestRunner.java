import pages.SignUpPage;
import com.github.javafaker.Faker;
import org.openqa.selenium.By;
import org.testng.annotations.Test;
import utils.Utils;

public class SignupTestRunner extends Setup {
    @Test(priority = 1, description = "User can signup with valid data")
    public void doSignup(){
        driver.findElement(By.partialLinkText("Register")).click();
        SignUpPage signupPage=new SignUpPage(driver);
        Faker faker=new Faker();
        String firstName=faker.name().firstName();
        String lastName=faker.name().lastName();
        String email="salmansrabon+"+ Utils.generateRandomNumber(1000,9999)+"@gmail.com";
        String password="1234";
        String phoneNumber="0130"+ Utils.generateRandomNumber(10000000,99999999);
        String address=faker.address().fullAddress();
        signupPage.signup(firstName,lastName,email,password,phoneNumber,address);
    }

}
