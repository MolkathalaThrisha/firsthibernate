package com.kodnest.secondhibernate;

import java.util.Objects;
import javax.persistence.*;

@Entity
@Table(name = "bankuser")
public class Bankuser {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int userid;

    private String customername;
    private String customermail;
    private long customerphone;   // Phone numbers can exceed int
    private long accountnumber;   // Account numbers can exceed int
    private String password;      // Password should be String
    private int amount;

    // ✅ Required no-argument constructor
    public Bankuser() {}

    // ✅ Constructor without userid (auto-generated)
    public Bankuser(String customername, String customermail, long customerphone,
                    long accountnumber, String password, int amount) {
        this.customername = customername;
        this.customermail = customermail;
        this.customerphone = customerphone;
        this.accountnumber = accountnumber;
        this.password = password;
        this.amount = amount;
    }

    // ===== GETTERS & SETTERS =====
    public int getUserid() {
        return userid;
    }

    public String getCustomername() {
        return customername;
    }

    public void setCustomername(String customername) {
        this.customername = customername;
    }

    public String getCustomermail() {
        return customermail;
    }

    public void setCustomermail(String customermail) {
        this.customermail = customermail;
    }

    public long getCustomerphone() {
        return customerphone;
    }

    public void setCustomerphone(long customerphone) {
        this.customerphone = customerphone;
    }

    public long getAccountnumber() {
        return accountnumber;
    }

    public void setAccountnumber(long accountnumber) {
        this.accountnumber = accountnumber;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    // ===== TO STRING =====
    @Override
    public String toString() {
        return "Bankuser [userid=" + userid + ", customername=" + customername +
                ", customermail=" + customermail + ", customerphone=" + customerphone +
                ", accountnumber=" + accountnumber + ", password=" + password +
                ", amount=" + amount + "]";
    }

    // ===== HASHCODE & EQUALS =====
    @Override
    public int hashCode() {
        return Objects.hash(accountnumber, amount, customermail, customername, customerphone, password, userid);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Bankuser other = (Bankuser) obj;
        return userid == other.userid;
    }
}
