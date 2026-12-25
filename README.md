# dcit201-assignment1-java-22480297

**NAME:**  Anku Jeremiah Dzidzorm

**STUDENT ID:** 22480297

**REPOSITORY:** https://github.com/via-efo/dcit201-assignment1-java-22480297

## Question 1: MomoWallet

### How To Run THe File
Click the green arrow next to `main` and choose **Run 'WalletTest.main()'**.
[]()

**Run From the terminal**

Compile: `javac MoMoWallet.java WalletTest.java`

Run:`java WalletTest`
              
### Output

**Valid Deposit: true
Invalid Deposit: false
Wrong PIN Withdrawal: false
Successful Withdrawal: true
Transfer: true
Withdrawal Above Balance: false
Withdrawal Above Daily Limit: false
Change PIN: true
Invalid phone number caught: Wrong phone number**

Wallet Details:
Ama Mensah (024****567): GHS 2500.00
Kofi Mensah (055****543): GHS 500.00

Process finished with exit code 0


# Explanation

## 1.

There is no `setBalance()` because we do not want other classes to change the wallet balance directly.

The balance should only change through the methods provided in the class, such as `deposit()`, `withdraw()` and `transfer()`.
If a `setBalance()` method existed, someone could change the balance without actually depositing money. Removing it helps to protect the wallet balance.

## 2. 

There is no `getPin()` because the PIN is private and should remain confidential.

If we created a `getPin()` method, other classes could access and display the user's PIN. This would be a security risk.


## 3.

If balance were public, any other class could access and change it directly.

For example:

```java
wallet1.balance = 100000;
```

This would allow someone to increase or decrease the wallet balance without using the deposit or withdrawal methods.

## Conclusion

The reason for making the fields private is encapsulation.

Encapsulation protects the data in a class by preventing direct access from other classes. It ensures that important information, such as the wallet balance and PIN, can only be accessed or changed in controlled ways.
```



## Class Hierarchy

The class hierarchy shows how the different vehicle classes inherit from one another.

```text
                  Vehicle
                     |
        ---------------------------
        |           |             |
      Trotro       Taxi      IntercityBus
                                  |
                                VipBus
```

The `Vehicle` class is the parent class. Trotro, Taxi and IntercityBus inherit from Vehicle. VipBus inherits from IntercityBus.

## Overriding getRegistrationNumber() in Taxi

I tried to override the `getRegistrationNumber()` method in the Taxi class by writing
```java
@Override
public String getRegistrationNumber() {
    return "Taxi Registration";
}
```

### Compiler Error

```text
getRegistrationNumber() in Taxi cannot override
getRegistrationNumber() in Vehicle
overridden method is final
```

### Explanation

The error occurs because the `getRegistrationNumber()` method in the Vehicle class was declared with the `final` keyword.
A final method cannot be overridden by any subclass.
Since Taxi extends Vehicle, so it inherits the `getRegistrationNumber()` method, but it cannot provide its own version of that method.
The `final` keyword prevents subclasses from changing how the registration number is returned.

