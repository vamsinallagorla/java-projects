import java.sql.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/bankdb";
        Scanner sc = new Scanner(System.in);

        try (Connection con = DriverManager.getConnection(url, "root", "DB-Password")) {
            while (true) {
                System.out.println("1.Balance 2.Deposit 3.Withdraw 4.Exit 5.Create 6.Delete 7.Transfer");
                try {
                    int choice = sc.nextInt();
                    if (choice == 4) break;
                    if (choice < 1 || choice > 7) {
                        System.out.println("Invalid choice");
                        continue;
                    }
                    if (choice == 5) {
                        System.out.print("New Account NUmber:");
                        int newAccNo = sc.nextInt();

                        System.out.print("Name(One word): ");
                        String name = sc.next();

                        System.out.print("Initial Balance: ");
                        double initialBalance = sc.nextDouble();
                        if (initialBalance < 0) {
                            System.out.print("Invalid Amount");
                            continue;
                        }

                        String insert = "INSERT INTO account values(?,?,?)";
                        try (PreparedStatement ps = con.prepareStatement(insert)) {
                            ps.setInt(1, newAccNo);
                            ps.setString(2, name);
                            ps.setDouble(3, initialBalance);
                            ps.executeUpdate();
                            System.out.println("Account Created");
                        } catch (SQLIntegrityConstraintViolationException e) {
                            System.out.println("Account already exists");
                        }
                        continue;
                    }
                    System.out.print("Account number: ");
                    int accNo = sc.nextInt();
                    if(choice==6){
                        String delete="DELETE FROM account where acc_no=?";
                        try(PreparedStatement ps=con.prepareStatement(delete)){
                            ps.setInt(1, accNo);
                            if(ps.executeUpdate()==0){
                                System.out.println("Account not found");
                            }
                            else{
                                System.out.println("Account deleted");
                            }
                        }
                        continue;

                    }
                    if(choice==7){
                        System.out.print("Account Number to Transfer: ");
                        int toAccNo=sc.nextInt();
                        System.out.print("Amount to Transfer: ");
                        double amount=sc.nextDouble();
                        if(amount<=0 ||toAccNo==accNo){
                            System.out.println("Invalid Amount");
                            continue;                        
                        }
                        transfer(con,accNo,toAccNo,amount);
                        continue;
                    }

                    if (choice == 2 || choice == 3) {
                        System.out.print("Amount: ");
                        double amount = sc.nextDouble();
                        if (amount <= 0) {
                            System.out.println("Invalid Amount");
                            continue;
                        }
                        String sql = choice == 2
                            ? "UPDATE account SET balance = balance + ? WHERE acc_no = ?"
                            : "UPDATE account SET balance = balance - ? WHERE acc_no = ? AND balance >= ?";

                        try (PreparedStatement ps = con.prepareStatement(sql)) {
                            ps.setDouble(1, amount);
                            ps.setInt(2, accNo);
                            if (choice == 3) ps.setDouble(3, amount);
                            if (ps.executeUpdate() == 0) {
                                System.out.println("Failed: check account number or balance");
                            }
                        }
                    }
                    showBalance(con, accNo);
                } catch (InputMismatchException e) {
                    System.out.println("Enter numbers only");
                    sc.next();
                }
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        sc.close();
    }

    static void showBalance(Connection con, int accNo) throws SQLException {
        String sql = "SELECT owner, balance FROM account WHERE acc_no = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, accNo);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    System.out.println(rs.getString("owner") + " : " + rs.getDouble("balance"));
                } else {
                    System.out.println("Account not found");
                }
            }
        }
    }
    static void transfer(Connection con,int from, int to,double amount) throws SQLException {
        String debit="update account set balance=balance-?whereacc_no=? AND balance>=?";
        String credit="update account set balance=balance+? where acc_no=?";
        con.setAutoCommit(false);
        try(PreparedStatement d=con.prepareStatement(debit); PreparedStatement c=con.prepareStatement(credit)){
            d.setDouble(1,amount);
            d.setInt(2,from);
            d.setDouble(3,amount);
            c.setDouble(1,amount);
            c.setInt(2,to);

            if(d.executeUpdate()==1 && c.executeUpdate()==1){
                con.commit();
                System.out.println("Transfer Successful");
            }
            else{
                con.rollback();
                System.out.println("Trasaction Failed");
            }
        }
        catch(SQLException e){
            con.rollback();
            System.out.println("Trasafer Failed: "+e.getMessage());
        }
        finally{
            con.setAutoCommit(true);
        }
        

    }
}