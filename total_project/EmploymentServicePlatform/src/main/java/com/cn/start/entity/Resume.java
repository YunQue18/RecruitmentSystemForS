package com.cn.start.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

//简历
@Data
@TableName("resume")
public class Resume {
    @TableId(value = "id",type = IdType.AUTO)
    public Long id;
    @TableField
    public String cover;//简历图片，用于在数据库存储处理后的文件名
    @TableField(exist = false)
    public MultipartFile coverFile;//数据库中没有该字段，但是在传输过程中用于接收文件信息帮助存储
    @TableField
    public String name;
    @TableField
    public String sex;
    @TableField
    public String birthday;
    @TableField
    public String raw;//简历附件，用于在数据库存储处理后的文件名
    @TableField(exist = false)
    public MultipartFile rawFile;//数据库中没有该字段，但是在传输过程中用于接收文件信息帮助存储
    @TableField
    public String education;
    @TableField
    public String school;
    @TableField
    public String email;
    @TableField
    public String mobile;
    @TableField
    public String userId;
}
