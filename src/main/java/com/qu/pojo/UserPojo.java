package com.qu.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import static com.alibaba.fastjson2.schema.JSONSchema.Type.Null;

@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName (value = "user")
public class UserPojo {
    @TableId(value = "username")
    private String username;
    @TableField(value = "password")
    private String password;
}
