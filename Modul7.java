import java.util.Scanner;

class Customer {

    private final String customerNumber;
    private final String name;
    private final String pin;
    private long balance;
    private int failedAttempts;
    private boolean blocked;

    public Customer(String customerNumber, String name, String pin, long balance) {
        if (customerNumber == null || !customerNumber.matches("\\d{10}")) {
            throw new IllegalArgumentException("Nomor pelanggan harus 10 digit");
        }

        String type = customerNumber.substring(0, 2);
        if (!type.equals("38") && !type.equals("56") && !type.equals("74")) {
            throw new IllegalArgumentException("Jenis rekening tidak valid");
        }

        this.customerNumber = customerNumber;
        this.name = name;
        this.pin = pin;
        this.balance = balance;
        this.failedAttempts = 0;
        this.blocked = false;
    }

    public String getCustomerNumber() {
        return customerNumber;
    }

    public String getName() {
        return name;
    }

    public long getBalance() {
        return balance;
    }

    public boolean isBlocked() {
        return blocked;
    }

    public boolean authenticate(String number, String inputPin) {
        if (blocked) {
            System.out.println("Akun telah diblokir!");
            return false;
        }

        if (customerNumber.equals(number) &&
            pin.equals(inputPin)) {
            failedAttempts = 0;
            System.out.println("Autentikasi berhasil.");
            return true;
        }

        failedAttempts++;
        System.out.println("Nomor pelanggan atau PIN salah.");
        System.out.println("Percobaan gagal: " + failedAttempts);

        if (failedAttempts >= 3) {
            blocked = true;
            System.out.println("Akun diblokir karena 3 kali kesalahan.");
        }

        return false;
    }

    public void topUp(long amount) {
        if (amount <= 0) {
            System.out.println("Jumlah top up harus lebih dari 0.");
            return;
        }

        balance += amount;
        System.out.println("Top up berhasil.");
        System.out.println("Saldo sekarang: Rp" + balance);
    }

    private int getCashbackRate(long amount) {
        String type = customerNumber.substring(0, 2);

        if (amount > 1000000) {
            if (type.equals("38")) {
                return 5;
            } else if (type.equals("56")) {
                return 7;
            } else {
                return 10;
            }
        } else {
            if (type.equals("56")) {
                return 2;
            } else if (type.equals("74")) {
                return 5;
            } else {
                return 0;
            }
        }
    }

    public void purchase(long amount) {
        if (amount <= 0) {
            System.out.println("Jumlah pembelian tidak valid.");
            return;
        }

        if (balance < amount) {
            System.out.println("Saldo tidak mencukupi.");
            return;
        }

        int rate = getCashbackRate(amount);
        long cashback = amount * rate / 100;
        long finalBalance = balance - amount + cashback;

        if (finalBalance < 10000) {
            System.out.println("Transaksi gagal!");
            System.out.println("Saldo setelah transaksi tidak boleh");
            System.out.println("kurang dari Rp10.000.");
            return;
        }

        balance = finalBalance;

        System.out.println("Pembelian berhasil.");
        System.out.println("Jumlah pembelian : Rp" + amount);
        System.out.println("Cashback         : Rp" + cashback);
        System.out.println("Saldo akhir      : Rp" + balance);
    }
}


public class Modul7 {

    public static Customer findCustomer(
        Customer[] customers, String number) {

        for (Customer customer : customers) {
            if (customer.getCustomerNumber().equals(number)) {
                return customer;
            }
        }

        return null;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Customer customerSilver = new Customer(
            "3812345678",
            "Andi",
            "1234",
            5000000
        );

        Customer customerGold = new Customer(
            "5612345678",
            "Budi",
            "5678",
            5000000
        );

        Customer customerPlatinum = new Customer(
            "7412345678",
            "Citra",
            "9876",
            5000000
        );

        Customer[] customers = {
            customerSilver,
            customerGold,
            customerPlatinum
        };

        int choice;

        do {
            System.out.println("\n===== SWALAYAN TINY =====");
            System.out.println("1. Pembelian");
            System.out.println("2. Top Up");
            System.out.println("3. Informasi Pelanggan");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu: ");

            choice = input.nextInt();
            input.nextLine();

            if (choice == 1 || choice == 2) {

                System.out.print("Nomor pelanggan: ");
                String number = input.nextLine();

                // Mencari object pelanggan
                Customer customer = findCustomer(customers, number);

                if (customer == null) {
                    System.out.println(
                        "Nomor pelanggan tidak ditemukan.");
                    continue;
                }

                if (customer.isBlocked()) {
                    System.out.println("Akun telah diblokir.");
                    continue;
                }

                System.out.print("Masukkan PIN: ");
                String pin = input.nextLine();

                if (!customer.authenticate(number, pin)) {
                    continue;
                }

                System.out.print(
                    "Masukkan jumlah transaksi: Rp");

                long amount = input.nextLong();
                input.nextLine();

                if (choice == 1) {
                    customer.purchase(amount);
                } else {
                    customer.topUp(amount);
                }

            } else if (choice == 3) {

                System.out.println(
                    "\n=== INFORMASI PELANGGAN ===");

                for (Customer customer : customers) {

                    System.out.println("-------------------------");
                    System.out.println("Nama           : " +
                        customer.getName());

                    System.out.println("Nomor Pelanggan: " +
                        customer.getCustomerNumber());

                    System.out.println("Saldo          : Rp" +
                        customer.getBalance());

                    System.out.println("Status Akun    : " +
                        (customer.isBlocked()
                            ? "Diblokir" : "Aktif"));
                }

            } else if (choice == 4) {

                System.out.println(
                    "Terima kasih telah menggunakan");
                System.out.println("layanan Swalayan Tiny.");

            } else {

                System.out.println("Pilihan tidak tersedia.");
            }

        } while (choice != 4);

        input.close();
    }
}
