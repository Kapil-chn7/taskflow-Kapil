/*
 * @Author: Kapil Chauhan
 * @Problem: 
 * @Started: Do not edit
 * @LastEdited: Do not edit
 */
package com.green_india.taskflow.model;

import java.util.UUID;

import lombok.Data;


@Data
public class UserResponse {
    
    private UUID id;
    private String name;
    private String email;
}