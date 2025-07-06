package com.dhi.store.model.dtos.user;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

//@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserDto {
    private String name;
    private String mail;
    private Double fileLength;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMail() {
        return mail;
    }

    public void setMail(String mail) {
        this.mail = mail;
    }

    public Double getFileLength() {
        return fileLength;
    }

    public void setFileLength(Double fileLength) {
        this.fileLength = fileLength;
    }
}
