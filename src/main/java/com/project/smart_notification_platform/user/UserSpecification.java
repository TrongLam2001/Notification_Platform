package com.project.smart_notification_platform.user;

import org.springframework.data.jpa.domain.Specification;

public final class UserSpecification {

    public static Specification<UserEntity> isUsernameLike(String username) {
        return (root, query, cb) ->
                cb.like(root.get("username"), "%" + username + "%");
    }

    public static Specification<UserEntity> hasUserId(String userId) {
        return (root, query, cb) -> cb.equal(root.get("userId"), userId);
    }

    public static Specification<UserEntity> hasEmail(String email) {
        return (root, query, cb) ->
                cb.equal(root.get("email"), email);
    }

    public static Specification<UserEntity> hasPhone(String phone) {
        return (root, query, cb) ->
                cb.equal(root.get("phone"), phone);
    }

    public static Specification<UserEntity> hasStatus(UserStatus status) {
        return (root, query, cb) ->
                cb.equal(root.get("status"), status);
    }
}
