package au.com.lodgerio.sbecommerceh2jpa.payload;


import lombok.Data;

@Data
public class StripePaymentDTO {
    private Long amount;
    private String currency;
}