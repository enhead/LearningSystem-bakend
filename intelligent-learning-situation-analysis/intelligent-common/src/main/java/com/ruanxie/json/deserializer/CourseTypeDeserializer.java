package com.ruanxie.json.deserializer;

import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.JSONToken;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;

import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;

public class CourseTypeDeserializer implements ObjectDeserializer {
    private static final Map<String, String> courseTypeMap = new HashMap<>();
    static {
        courseTypeMap.put("zx", "主修");
        courseTypeMap.put("fx", "辅修");

    }

    @Override
    public <T> T deserialze(DefaultJSONParser defaultJSONParser, Type type, Object o) {
        String classHourMark = defaultJSONParser.parseObject(String.class);
        String classHourName = courseTypeMap.getOrDefault(classHourMark, "未知类型");
        return (T) classHourName;
    }

    @Override
    public int getFastMatchToken() {
        return JSONToken.LITERAL_STRING;
    }
}
