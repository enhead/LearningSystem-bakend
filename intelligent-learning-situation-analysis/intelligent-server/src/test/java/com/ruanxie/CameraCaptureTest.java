package com.ruanxie;


import com.ruanxie.utils.CameraCaputureUtil;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class CameraCaptureTest {
    @Autowired
    CameraCaputureUtil cameraCaputureUtil;
    @Test
    public void ameraCapture(){
        cameraCaputureUtil.start();
//        cameraCaputureUtil.captureImage("target/111.jpg");
        cameraCaputureUtil.captureImage("111.jpg");//保存在了-server文件夹中
        cameraCaputureUtil.captureImage("target\\classes\\static\\images\\yolo\\CameraCapture\\V_0captured_0.jpg");

    }

}
