package Design12_Behavioural_Adapter_Design_Pattern;


//Pradeep LLD code

interface IPayment{
    void pay();
}

class GrowwPayment implements IPayment{

    @Override
    public void pay() {
        System.out.println("Payment by Groww");
    }
}


class Stridepayment{
    public void stridepayment(){
        System.out.println("Stride has its own payment method");
    }
}

class PaymentAdapterStride implements IPayment{


    Stridepayment payment;

    PaymentAdapterStride(){

      //  this.payment=stridepayment;
        payment = new Stridepayment();
    }
    @Override
    public void pay() {
        payment.stridepayment();

    }
}


public class AdapterDesignPattern {
    public static void main(String[] args) {

        IPayment payment = new PaymentAdapterStride();
        payment.pay();

    }

}
