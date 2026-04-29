package com.cn.start.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

//封装处理后的浏览数据
@Data
public class VisitData {

    public String reIp;
    public int count;
}
