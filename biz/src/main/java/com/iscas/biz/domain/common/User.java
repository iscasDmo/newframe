package com.iscas.biz.domain.common;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.Date;

@Data
@Accessors(chain = true)
@TableName("user_info")
public class User {
   @TableId(type = IdType.AUTO)
   private Integer userId;

   @TableField(updateStrategy = FieldStrategy.ALWAYS)
   private String userName;

   @TableField(updateStrategy = FieldStrategy.ALWAYS)
   private String userRealName;

   @TableField(updateStrategy = FieldStrategy.ALWAYS)
   private String userPwd;

   @TableField(updateStrategy = FieldStrategy.ALWAYS)
   private String userTel;

   @TableField(updateStrategy = FieldStrategy.ALWAYS)
   private String userEmail;

   @TableField(updateStrategy = FieldStrategy.ALWAYS)
   private Integer userStatus;

   @TableField(updateStrategy = FieldStrategy.ALWAYS)
   private Date userCreateTime;

   @TableField(updateStrategy = FieldStrategy.ALWAYS)
   private Date userUpdateTime;

   @TableField(exist = false)
   private Integer count;
}