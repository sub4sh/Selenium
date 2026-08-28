package test;

import org.testng.annotations.Test;
import page.basepage;
import page.loginpage;
import page.adminpage;

public class admintest extends basepage {

    @Test
    public void adminTest() {
        // Step 1: Login first
        loginpage login = new loginpage(driver);
        login.enterUsername("Admin");
        login.enterPassword("admin123");
        login.clickLogin();

        // Step 2: Admin actions
        adminpage admin = new adminpage(driver);
        admin.clickadmin();
        admin.clickaddbtn();
        admin.userrolebox("Admin");
        admin.employeeename("James Butler");
        admin.statusbox("Enabled");
        admin.username("sub4sh");
        admin.passpord("Hello@subash1");
        admin.Cpasspord("Hello@subash1");
        admin.savebtn();
        
    }
}
