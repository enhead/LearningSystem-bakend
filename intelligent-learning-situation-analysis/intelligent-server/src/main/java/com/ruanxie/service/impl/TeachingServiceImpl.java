package com.ruanxie.service.impl;

import com.ruanxie.dto.student.StudentHuebImportDTO;
import com.ruanxie.entity.Student;
import com.ruanxie.json.jsonconverter.StudentJsonConverter;
import com.ruanxie.mapper.StudentMapper;
import com.ruanxie.mapper.TeachingMapper;
import com.ruanxie.service.StudentService;
import com.ruanxie.service.TeachingService;
import com.ruanxie.utils.HuebUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;

@Service//这个别忘了，声明是业务层，同时变为组件
@Slf4j
public class TeachingServiceImpl implements TeachingService {

}
