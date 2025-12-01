package in.kalinga.banking.controller;

import in.kalinga.banking.dto.AccountDto;
import in.kalinga.banking.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    @Autowired
    private AccountService accountService;


    // add account REST Api

    @PostMapping
    public ResponseEntity<AccountDto> addAccount(@RequestBody AccountDto accountDto){

        return new ResponseEntity<>(accountService.createAccount(accountDto), HttpStatus.CREATED);

    }

    // Get Account REST Api

    @GetMapping("/{id}")
    public ResponseEntity<AccountDto> getAccountById(@PathVariable Long id){

     AccountDto accountDto =  accountService.getAccountById(id);

     return ResponseEntity.ok(accountDto);
    }


    // deposit REST Api

    @PutMapping("/{id}/deposit")
    public ResponseEntity<AccountDto> deposit(@PathVariable Long id,
                                              @RequestBody Map<String, Double> request){

     Double amount =  request.get("amount");

      AccountDto accountDto = accountService.deposit(id,amount);

      return ResponseEntity.ok(accountDto);
    }


    // withDraw REST Api

    @PutMapping("/{id}/withdraw")
    public ResponseEntity<AccountDto> withdraw(@PathVariable Long id,
                                              @RequestBody Map<String, Double> request) {

        Double amount = request.get("amount");

        AccountDto accountDto  = accountService.withdraw(id,amount);

        return ResponseEntity.ok(accountDto);
    }


    // Get All Accounts REST Api

    @GetMapping
    public ResponseEntity<List<AccountDto>> getAllAccounts(){

     List<AccountDto> accounts =  accountService.getAllAccounts();

     return ResponseEntity.ok(accounts);


    }


    // Delete Account REST Api

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteAccount(@PathVariable Long id){

        accountService.deleteAccount(id);

        return ResponseEntity.ok("successfully delete Account");
    }

}
