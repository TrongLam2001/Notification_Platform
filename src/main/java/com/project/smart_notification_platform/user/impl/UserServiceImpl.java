package com.project.smart_notification_platform.user.impl;

import com.project.smart_notification_platform.user.*;
import com.project.smart_notification_platform.user.exception.UserNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class UserServiceImpl implements IUserService {

    private static final Logger logger = LoggerFactory.getLogger(UserServiceImpl.class);

    private final UserRepository userRepository;

    private final UserMapper userMapper;

    public UserServiceImpl(UserRepository userRepository, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    @Override
    public UserDTO createUser(UserDTO userDTO) {
        try {
            logger.info("Start create User");
            UserEntity userEntity = userMapper.dtoToEntity(userDTO);

            UUID uuid = UUID.randomUUID();
            userEntity.setUserId(uuid);
            userEntity.setCreatedAt(LocalDateTime.now());
            userEntity.setStatus(UserStatus.ACTIVE);

            userEntity = userRepository.save(userEntity);
            userDTO = userMapper.entityToDto(userEntity);
            logger.info("End create User");
            return userDTO;
        } catch (Exception e) {
            logger.error("Create User Error", e);
            throw new RuntimeException(e);
        }
    }

    @Override
    public UserDTO updateUser(UserDTO userDTO) {
        try {
            logger.info("Start update User");
            UserEntity user = userRepository.findBy(
                    UserSpecification.hasUserId(userDTO.getUserId().toString())
            );

            if (user == null) {
                throw new UserNotFoundException(userDTO.getEmail());
            }

            user = userMapper.dtoToEntity(userDTO);
            user.setUpdatedAt(LocalDateTime.now());
            user = userRepository.save(user);
            userDTO = userMapper.entityToDto(user);
            logger.info("End update User");
            return  userDTO;
        } catch (Exception e) {
            logger.error("Update User Error", e);
            throw new RuntimeException(e);
        }
    }

    @Override
    public UserDTO getUserByEmail(String email) {
        try {
            logger.info("Start getUserByEmail");
            UserEntity user = userRepository.findBy(
                    UserSpecification.hasEmail(email)
            );

            if (user == null) {
                throw new UserNotFoundException(email);
            }

            return  userMapper.entityToDto(user);
        } catch (Exception e) {
            logger.error("Get User By Phone Error", e);
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<UserDTO> getAllUsers(int pageNo, int pageSize) {
        try {
            logger.info("Start getAllUsers");
            pageNo = Math.max(pageNo, 1);
            pageSize = Math.max(pageSize, 10);

            Pageable pageable = PageRequest.of(pageNo, pageSize);
            List<UserEntity> users = userRepository.findAll(pageable).getContent();

            return users.stream().map(userMapper::entityToDto).toList();
        } catch (Exception e) {
            logger.error("Get All Users Error", e);
            throw new RuntimeException(e);
        }
    }

    @Override
    public String deleteUser(String userId) {
        try {
            logger.info("Start deleteUser");

            UserEntity user =  userRepository.findBy(
                    UserSpecification.hasUserId(userId)
            );

            if (user == null) {
                throw new UserNotFoundException();
            }

            user.setStatus(UserStatus.INACTIVE);

            userRepository.save(user);

            return "User has been deleted";
        } catch (Exception e) {
            logger.error("Delete User Error", e);
            throw new RuntimeException(e);
        }
    }
}
