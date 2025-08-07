package com.qu.utils;

import com.alibaba.fastjson2.JSON;

import java.util.HashMap;
import java.util.Map;

public class Result {
    public static  String okGetString()
    {
        Map<String,Object>map=new HashMap<>();
        map.put("code",200);
        map.put("message","成功");
        String s;
        s = JSON.toJSONString(map);
        return s;
    }
}
