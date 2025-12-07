
package proxy;

import javax.xml.namespace.QName;
import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlElementDecl;
import jakarta.xml.bind.annotation.XmlRegistry;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the proxy package. 
 * <p>An ObjectFactory allows you to programmatically 
 * construct new instances of the Java representation 
 * for XML content. The Java representation of XML 
 * content can consist of schema derived interfaces 
 * and classes representing the binding of schema 
 * type definitions, element declarations and model 
 * groups.  Factory methods for each of these are 
 * provided in this class.
 * 
 */
@XmlRegistry
public class ObjectFactory {

    private static final QName _ListOfAllAccounts_QNAME = new QName("http://ws/", "ListOfAllAccounts");
    private static final QName _ListOfAllAccountsResponse_QNAME = new QName("http://ws/", "ListOfAllAccountsResponse");
    private static final QName _ConvertFromEuroToMad_QNAME = new QName("http://ws/", "convertFromEuroToMad");
    private static final QName _ConvertFromEuroToMadResponse_QNAME = new QName("http://ws/", "convertFromEuroToMadResponse");
    private static final QName _GetAccount_QNAME = new QName("http://ws/", "getAccount");
    private static final QName _GetAccountResponse_QNAME = new QName("http://ws/", "getAccountResponse");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: proxy
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link ListOfAllAccounts }
     * 
     * @return
     *     the new instance of {@link ListOfAllAccounts }
     */
    public ListOfAllAccounts createListOfAllAccounts() {
        return new ListOfAllAccounts();
    }

    /**
     * Create an instance of {@link ListOfAllAccountsResponse }
     * 
     * @return
     *     the new instance of {@link ListOfAllAccountsResponse }
     */
    public ListOfAllAccountsResponse createListOfAllAccountsResponse() {
        return new ListOfAllAccountsResponse();
    }

    /**
     * Create an instance of {@link ConvertFromEuroToMad }
     * 
     * @return
     *     the new instance of {@link ConvertFromEuroToMad }
     */
    public ConvertFromEuroToMad createConvertFromEuroToMad() {
        return new ConvertFromEuroToMad();
    }

    /**
     * Create an instance of {@link ConvertFromEuroToMadResponse }
     * 
     * @return
     *     the new instance of {@link ConvertFromEuroToMadResponse }
     */
    public ConvertFromEuroToMadResponse createConvertFromEuroToMadResponse() {
        return new ConvertFromEuroToMadResponse();
    }

    /**
     * Create an instance of {@link GetAccount }
     * 
     * @return
     *     the new instance of {@link GetAccount }
     */
    public GetAccount createGetAccount() {
        return new GetAccount();
    }

    /**
     * Create an instance of {@link GetAccountResponse }
     * 
     * @return
     *     the new instance of {@link GetAccountResponse }
     */
    public GetAccountResponse createGetAccountResponse() {
        return new GetAccountResponse();
    }

    /**
     * Create an instance of {@link Account }
     * 
     * @return
     *     the new instance of {@link Account }
     */
    public Account createAccount() {
        return new Account();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ListOfAllAccounts }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ListOfAllAccounts }{@code >}
     */
    @XmlElementDecl(namespace = "http://ws/", name = "ListOfAllAccounts")
    public JAXBElement<ListOfAllAccounts> createListOfAllAccounts(ListOfAllAccounts value) {
        return new JAXBElement<>(_ListOfAllAccounts_QNAME, ListOfAllAccounts.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ListOfAllAccountsResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ListOfAllAccountsResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://ws/", name = "ListOfAllAccountsResponse")
    public JAXBElement<ListOfAllAccountsResponse> createListOfAllAccountsResponse(ListOfAllAccountsResponse value) {
        return new JAXBElement<>(_ListOfAllAccountsResponse_QNAME, ListOfAllAccountsResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ConvertFromEuroToMad }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ConvertFromEuroToMad }{@code >}
     */
    @XmlElementDecl(namespace = "http://ws/", name = "convertFromEuroToMad")
    public JAXBElement<ConvertFromEuroToMad> createConvertFromEuroToMad(ConvertFromEuroToMad value) {
        return new JAXBElement<>(_ConvertFromEuroToMad_QNAME, ConvertFromEuroToMad.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ConvertFromEuroToMadResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ConvertFromEuroToMadResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://ws/", name = "convertFromEuroToMadResponse")
    public JAXBElement<ConvertFromEuroToMadResponse> createConvertFromEuroToMadResponse(ConvertFromEuroToMadResponse value) {
        return new JAXBElement<>(_ConvertFromEuroToMadResponse_QNAME, ConvertFromEuroToMadResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GetAccount }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link GetAccount }{@code >}
     */
    @XmlElementDecl(namespace = "http://ws/", name = "getAccount")
    public JAXBElement<GetAccount> createGetAccount(GetAccount value) {
        return new JAXBElement<>(_GetAccount_QNAME, GetAccount.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GetAccountResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link GetAccountResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://ws/", name = "getAccountResponse")
    public JAXBElement<GetAccountResponse> createGetAccountResponse(GetAccountResponse value) {
        return new JAXBElement<>(_GetAccountResponse_QNAME, GetAccountResponse.class, null, value);
    }

}
