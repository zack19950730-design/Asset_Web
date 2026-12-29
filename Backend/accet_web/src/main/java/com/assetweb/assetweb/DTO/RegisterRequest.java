package com.assetweb.assetweb.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Pattern;
public class RegisterRequest {
    @NotBlank(message="姓名不可空白")
    private String name;
    private String address;
    @NotBlank(message = "電話不可空白")
    @Size(max=10,message="電話最多10碼")
    @Pattern(regexp = "\\d{9,10}", message = "電話必須是9到10位數字")
    private String phone;
    @NotBlank(message="信箱不可空白")
    @Email(message = "信箱格式不對")
    private String email;
    @NotBlank(message = "帳號不可空白")
    @Size(min=6,max=15,message="長度6~15個字元")
    private String account;
    @NotBlank(message = "密碼不可空白")
    @Size(min=6 ,max=25,message="長度6~25個字元")
    private String password;
    @NotBlank(message = "確認密碼不可空白")
    private String confirmPassword;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAccount() {
        return account;
    }

    public void setAccount(String account) {
        this.account = account;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getConfirmPassword() {
        return confirmPassword;
    }

    public void setConfirmPassword(String confirmPassword) {
        this.confirmPassword = confirmPassword;
    }
}
