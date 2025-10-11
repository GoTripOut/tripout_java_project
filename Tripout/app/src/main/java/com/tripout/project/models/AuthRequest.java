package com.tripout.project.models;

import com.google.gson.annotations.SerializedName;

public class AuthRequest {
    @SerializedName("userID")
    private String userId;

    @SerializedName("userPW")
    private String userPassword;

    protected AuthRequest() {

    }

    public AuthRequest(String userId, String userPassword) {
        this.userId = userId;
        this.userPassword = userPassword;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getUserPassword() {
        return userPassword;
    }

    public void setUserPassword(String userPassword) {
        this.userPassword = userPassword;
    }

    @Override
    public String toString() {
        return "AuthRequest{" +
                "userId='" + userId + '\'' +
                ", userPassword='" + userPassword + '\'' +
                '}';
    }
}
