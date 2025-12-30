package com.mahaveer.ecommerce.service;

import com.mahaveer.ecommerce.exception.UserException;
import com.mahaveer.ecommerce.model.User;



public interface UserService {

    public User findUserById(Long userId) throws UserException;

    public User findUserProfileByJwt(String jwt) throws UserException;

}
