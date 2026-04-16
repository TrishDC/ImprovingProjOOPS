package Service;

import model.Employee;
import Service.auth.AccountService;

public class AuthenticationService {

    private final AccountService accountService;

    public AuthenticationService(AccountService accountService) {
        this.accountService = accountService;
    }

    public Employee login(String username, String password) {

        if (username == null || username.trim().isEmpty() || password == null) {
            return null;
        }

        boolean valid = accountService.validate(username.trim(), password.toCharArray());

        if (!valid) {
            return null;
        }

        return accountService.findEmployeeByUsername(username.trim());
    }
}