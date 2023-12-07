package com.ecommerce.service;

import java.util.List;

import com.ecommerce.entity.User;
import org.springframework.data.jpa.repository.Query;

public interface UserService {

	User addUser(User user);

	User updateUser(User user);

	User getUserByEmailAndStatus(String emailId, String status);

	User getUserByEmailid(String emailId);

	List<User> getUserByRole(String role);

	User getUserById(int userId);

	List<User> getUserBySellerAndRoleAndStatusIn(User seller, String role, List<String> status);

	User getUserByEmailIdAndRoleAndStatus(String emailId, String role, String status);

	List<User> updateAllUser(List<User> users);

	List<User> getUserByRoleAndStatus(String role, String status);

	@Query("select u from User u where u.emailId = ?1")
    User getUserByUsername(String username);
}
