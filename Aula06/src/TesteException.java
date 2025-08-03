public class TesteException {
    public static void main(String[] args) {
        try{
            System.out.println("resultado "+ divisao(10,0));
        }catch (ArithmeticException e){
            System.out.println("ta de saganagem pai");
        }
        finally {
            System.out.println("acabou paizao rala");
        }


    }

    public static int divisao(int a, int b) {
        //if (b == 0 ) {
          ;//  throw new ArithmeticException("calcula direito paizao");
        //}
        return a / b;
    }
}
