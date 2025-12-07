
package proxy;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for convertFromEuroToMad complex type</p>.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.</p>
 * 
 * <pre>{@code
 * <complexType name="convertFromEuroToMad">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="ConversionAmount" type="{http://www.w3.org/2001/XMLSchema}double"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "convertFromEuroToMad", propOrder = {
    "conversionAmount"
})
public class ConvertFromEuroToMad {

    @XmlElement(name = "ConversionAmount")
    protected double conversionAmount;

    /**
     * Gets the value of the conversionAmount property.
     * 
     */
    public double getConversionAmount() {
        return conversionAmount;
    }

    /**
     * Sets the value of the conversionAmount property.
     * 
     */
    public void setConversionAmount(double value) {
        this.conversionAmount = value;
    }

}
