public class Main {
    public static void main(String[] args) {
        // --------------------- Question 1 (Account)

        Account acc1 = new Account("123456", "Basem", 1000);
        Account acc2 = new Account("213421", "Mohammed", 2000);
        Account acc3 = new Account("1254215", "Ahmad");

        System.out.println("================== Balance check ==========");
        System.out.println(acc1.getName() + "'s current balance: " + acc1.getBalance());
        System.out.println(acc2.getName() + "'s current balance: " + acc2.getBalance());
        System.out.println(acc3.getName() + "'s current balance: " + acc3.getBalance());
        System.out.println("====================================");

        System.out.println("======= Depositing 2500 to " + acc1.getName() + " =======");

        System.out.println("Before: " + acc1.getBalance());

        acc1.credit(2500);

        System.out.println("After: " + acc1.getBalance());

        System.out.println("====================================");

        System.out.println("======= Depositing 1000 to " + acc2.getName() + " =======");

        System.out.println("Before: " + acc2.getBalance());

        acc2.credit(1000);

        System.out.println("After: " + acc2.getBalance());

        System.out.println("====================================");

        System.out.println("======= Depositing 5000 to " + acc3.getName() + " =======");

        System.out.println("Before: " + acc3.getBalance());

        acc3.credit(5000);

        System.out.println("After: " + acc3.getBalance());

        System.out.println("====================================");

        System.out.println("======= Withdrawing 500 from " + acc1.getName() + " =======");

        System.out.println("Before: " + acc1.getBalance());

        acc1.debit(500);

        System.out.println("After: " + acc1.getBalance());

        System.out.println("====================================");

        System.out.println("======= Withdrawing 1000 from " + acc2.getName() + " =======");

        System.out.println("Before: " + acc2.getBalance());

        acc2.debit(1000);

        System.out.println("After: " + acc2.getBalance());

        System.out.println("====================================");

        System.out.println("======= Withdrawing 2500 from " + acc3.getName() + " =======");

        System.out.println("Before: " + acc3.getBalance());

        acc3.debit(2500);

        System.out.println("After: " + acc3.getBalance());

        System.out.println("====================================");

        System.out.println("======= Transferring 2500 from " + acc1.getName() + " to " + acc2.getName() + " =======");

        System.out.println("Before: " + acc1.getBalance() + " - " + acc2.getBalance());

        acc1.transferTo(acc2, 2500);

        System.out.println("After: " + acc1.getBalance() + " - " + acc2.getBalance());

        System.out.println("====================================");

        System.out.println("======= Transferring 1000 from " + acc2.getName() + " to " + acc3.getName() + " =======");

        System.out.println("Before: " + acc2.getBalance() + " - " + acc3.getBalance());

        acc2.transferTo(acc3, 1000);

        System.out.println("After: " + acc2.getBalance() + " - " + acc3.getBalance());

        System.out.println("====================================");

        System.out.println("======= Transferring -1000 from " + acc3.getName() + " to " + acc1.getName() + " =======");

        System.out.println("Before: " + acc3.getBalance() + " - " + acc1.getBalance());

        acc3.transferTo(acc1, -1000);

        System.out.println("After: " + acc3.getBalance() + " - " + acc1.getBalance());

        System.out.println("====================================");

        System.out.println("======= Printing info =======");
        System.out.println(acc1);
        System.out.println(acc2);
        System.out.println(acc3);
        System.out.println("==========================");

        // --------------------- Question 2 (Employee)

        Employee emp1 = new Employee("1233", "Basem", 10000);
        Employee emp2 = new Employee("421421", "Osama", 15000);
        Employee emp3 = new Employee("21452154", "Abdulaziz", 20500);

        System.out.println(emp1.getName() + "'s salary: " + emp1.getSalary() + " SAR");
        System.out.println(emp2.getName() + "'s salary: " + emp2.getSalary() + " SAR");
        System.out.println(emp3.getName() + "'s salary: " + emp3.getSalary() + " SAR");

        System.out.println(emp1.getName() + "'s annual salary: " + emp1.getAnnualSalary() + " SAR");
        System.out.println(emp2.getName() + "'s annual salary: " + emp2.getAnnualSalary() + " SAR");
        System.out.println(emp3.getName() + "'s annual salary: " + emp3.getAnnualSalary() + " SAR");

        System.out.println(emp1.getName() + "'s salary after raised by 5%: " + emp1.raisedSalary(5));
        System.out.println(emp2.getName() + "'s salary after raised by 15%: " + emp2.raisedSalary(15));
        System.out.println(emp3.getName() + "'s salary after raised by 25%: " + emp3.raisedSalary(25));

        System.out.println(emp1);
        System.out.println(emp2);
        System.out.println(emp3);
    }
}