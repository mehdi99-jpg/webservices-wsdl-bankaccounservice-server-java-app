package ws;



import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;

import java.util.Date;
import java.util.List;
@WebService(serviceName = "BankWs")
public class BankAccountService {
    @WebMethod(operationName = "convertFromEuroToMad")
    public double conversion(@WebParam(name = "ConversionAmount" ) double amount){

        return amount*11;
    }
    @WebMethod(operationName = "getAccount")
    public Account getAccount(@WebParam(name = "accountCode") int code){

        return new Account(code,7500, new Date());
    }
    @WebMethod(operationName = "ListOfAllAccounts")
    public List<Account> ListAccounts(){
        return List.of(
                new Account(1,5800,new Date()),
                new Account(2,18750,new Date()),
                new Account(3,56500,new Date())
        );
    }
}

