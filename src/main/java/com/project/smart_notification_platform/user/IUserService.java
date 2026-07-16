package com.project.smart_notification_platform.user;

import java.util.List;

public interface IUserService {

    UserDTO createUser(UserDTO userDTO);

    UserDTO updateUser(UserDTO userDTO);

    UserDTO getUserByEmail(String email);

    List<UserDTO> getAllUsers(int pageNo, int pageSize);

    String deleteUser(String userId);
}
