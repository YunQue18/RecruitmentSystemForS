package com.cn.start.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

import java.io.Serializable;
import java.util.List;

@Data
@TableName("thing")
public class Thing implements Serializable {
    @TableId(value = "id",type = IdType.AUTO)
    public Long id;
    @TableField
    public String title;
    @TableField
    public String description;
    @TableField
    public String education;
    @TableField
    public String status;
    @TableField
    public String createTime;
    @TableField
    public String location;
    @TableField
    public String salary;
    @TableField
    public String workExpe;
    @TableField
    public String pv;//pv的意思是Page view，即页面浏览量，可以用来计数，然后进行热门推荐
    @TableField
    public String recommendCount;
    @TableField
    public String wishCount;
    @TableField
    public String collectCount;
    @TableField
    public Long classificationId;

    @TableField(exist = false)
    public List<Long> tags; // 标签

    @TableField(exist = false)
    public MultipartFile imageFile;

    @TableField
    public String userId;
    @TableField
    public String companyId;
    @TableField
    public String companyName;

}
