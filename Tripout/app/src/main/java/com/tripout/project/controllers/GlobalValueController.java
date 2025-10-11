package com.tripout.project.controllers;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class GlobalValueController extends ViewModel {
    private MutableLiveData<String> userId = new MutableLiveData<>();
    private MutableLiveData<Boolean> isLoggedIn = new MutableLiveData<>(false);

    public void updateUserId(String userId) {
        this.userId.setValue(userId);
        this.isLoggedIn.setValue(true);
    }

    public MutableLiveData<Boolean> getIsLoggedIn() {
        return isLoggedIn;
    }

    public MutableLiveData<String> getUserId() {
        return userId;
    }

    public void logout() {
        this.userId.setValue(null);
        this.isLoggedIn.setValue(false);
    }

    public String getCurrentUserid() {
        return userId.getValue();
    }

    public boolean isUserLoggedIn() {
        Boolean loggedIn = isLoggedIn.getValue();

        return loggedIn != null && loggedIn;
    }
}
