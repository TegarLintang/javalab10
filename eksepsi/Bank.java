package eksepsi;

public class Bank {
    public static void main(String[] args) {
        CheckingAccount akun = new CheckingAccount(101);
        
        System.out.println("Menyimpan Rp 500000");
        akun.simpanUang(500000); 
        
        try {
            System.out.println("Tarik Uang Rp 100000");
            akun.tarikUang(100000); 
            
            System.out.println("Tarik Uang Rp 600000");
            akun.tarikUang(600000); 
            
        } catch (InsufficientFundsException e) {
            System.out.println("Maaf saldo Anda tidak mencukupi Rp " + e.getAmount());
            e.printStackTrace();
        }
    }
}