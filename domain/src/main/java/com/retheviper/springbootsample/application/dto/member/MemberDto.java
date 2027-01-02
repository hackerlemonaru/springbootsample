package com.retheviper.springbootsample.application.dto.member;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Member DTO class.
 *
 * @author retheviper
 */
@Data
public class MemberDto implements Serializable {

    /**
     * Member ID
     */
    private long id;

    /**
     * Member's user ID
     */
    private String userId;

    /**
     * Member's name
     */
    private String name;

    /**
     * Member's password
     */
