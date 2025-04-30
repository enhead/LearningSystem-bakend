package com.ruanxie.dto.classdetect;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

@Data
public class BaiduFaceSearchUserDTO {
    @JSONField(name = "group_id")
    private String groupId;

    @JSONField(name = "user_id")
    private String userId;

    private int score;
}
