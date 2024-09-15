package com.ruanxie.handle;

import com.alibaba.fastjson.JSONObject;
import com.ruanxie.properties.CameraAndYoloProperties;
import com.ruanxie.utils.CameraCaputureUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketMessage;
import org.springframework.web.socket.WebSocketSession;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Hashtable;
import java.util.Map;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

//TODO 这里感觉不适用于多线程环境
@Component
@Slf4j
public class CameraAndYoloWebSocketHandler implements org.springframework.web.socket.WebSocketHandler {
    private static final Map<String, WebSocketSession> SESSIONS = new ConcurrentHashMap<>();

    ScheduledExecutorService scheduledExecutorService;
    ScheduledFuture<?> scheduledFuture;
    ExecutorService yoloExecutor; // 用于异步执行 YOLOv5 任务
        //注意：不能在这里新建，否则线程池关闭后会导致该线程池不能再接受新的任务
//    关键点：
//    每次新连接时重新初始化线程池：通过在 afterConnectionEstablished 方法中重新创建 yoloExecutor，每次连接都能处理新的 YOLO 任务。
//    断开时优雅关闭线程池：在连接断开时，优雅关闭执行任务的线程池，防止资源泄露。

    //版本控制
    AtomicInteger versonCounter = new AtomicInteger(0);

    //TODO: 注意这里无法直接@Autowired
    static CameraCaputureUtil cameraCaputureUtil;
    static CameraAndYoloProperties cameraAndYoloProperties;
    @Autowired
    public void setCameraCaputureUtil(CameraCaputureUtil cameraCaputureUtil){
        CameraAndYoloWebSocketHandler.cameraCaputureUtil=cameraCaputureUtil;
    }
    @Autowired
    public void setCameraAndYoloProperties(CameraAndYoloProperties cameraAndYoloProperties){
        CameraAndYoloWebSocketHandler.cameraAndYoloProperties=cameraAndYoloProperties;
    }


    @Override
    public void afterConnectionEstablished(WebSocketSession session) throws Exception {


        //创建线程池
        scheduledExecutorService = Executors.newScheduledThreadPool(1);//用于创建一个具有调度功能的线程池，也称为 调度线程池。
            //corePoolSize 参数指定了线程池的核心线程数，即至少保持活跃的线程数量
        //创建yolo异步运行线程
        yoloExecutor= Executors.newSingleThreadExecutor();

        //抓拍准备工作
        AtomicInteger counter = new AtomicInteger(0); // 定义一个计数器()//不能是普通的int，这个类型符合线程安全

        cameraCaputureUtil.start();


        //TODO TEST
//        cameraCaputureUtil.captureImage("222.jpg");

        // 开始定时拍照，每五秒进行一次
        scheduledFuture = scheduledExecutorService.scheduleAtFixedRate(() -> {
            int cnt=counter.getAndIncrement();
            //文件名:
//            DateTimeFormatter dateTimeFormatter1 = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH:mm:ss");
            String fileName= "V_"+versonCounter.get()+"captured_" + cnt + ".jpg";
            //保存图片
            String savePath = cameraAndYoloProperties.getCaptureImageDir() + fileName; // 使用计数器标记不同的图片
            String saveResultPath= cameraAndYoloProperties.getProjectOutputPath()+"/"+cameraAndYoloProperties.getDetectResultName()+"/"+fileName;

            cameraCaputureUtil.captureImage(savePath);
//            System.out.println(LocalDateTime.now());
            System.out.println("Captured image: " + savePath);

            DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            Map<String,Object> result=new Hashtable<>();//定义返回结果
            result.put("time",LocalDateTime.now().format(dateTimeFormatter));
            result.put("saveResultPath",saveResultPath.replace(cameraAndYoloProperties.getProjectSaveStaticBaseLocation(),""));
            //yolo识别
            //TODO yolov5相当耗内存和时间，能否优化（感觉优化空间还是有的）
            // 这里主要是启动程序相当耗时间，可以试试能否一直启动（这里就需要去改python程序了）
            yoloExecutor.submit(()->{
                //命令：python C:\Users\wuyihan\Desktop\class_detect\yolov5\yolov5\detect.py --source C:\Users\wuyihan\Desktop\class_detect\yolov5\yolov5\test --weights C:\Users\wuyihan\Desktop\class_detect\yolov5\yolov5\weights\crowdhuman_vbody_yolov5m.pt --project C:\Users\wuyihan\Desktop\springboot-web-quickstart2\test-YOLOV5\yolo --name result --exist-ok
//                String[] command = {
//                        "cmd.exe", "/c",
//                        "conda activate pytorch_test && " +
//                                "python yolov5/detect.py --source " + savePath +
//                                " --classes 1 --weights yolov5/weights/crowdhuman_vbody_yolov5m.pt " +
//                                "--project src/main/resources/static/images/yolo --name result --exist-ok "
//                };
                //这里不知道为什么字符串不行
//                System.out.println(command);
//        String[] command=CameraAndYoloProperties.getYoloRunPersonDetectCMD(savePath).split(" ");//这里idea只能通过类名调静态方法
                if (cnt % 5 == 0){
                    String[] command = CameraAndYoloProperties.getYoloRunPersonDetectCMD(savePath).split(" ");
                    System.out.println(Arrays.toString(command));
//                    result.put("type",1);//TODO 优化
                    yoloDetect(session,command,result);
                }else{
                    String[] command = CameraAndYoloProperties.getYoloRunClassDetectCMD(savePath).split(" ");
                    System.out.println(Arrays.toString(command));
//                    result.put("type",2);
                    yoloDetect(session,command,result);
                }
            });
        }, 0, cameraAndYoloProperties.getCapturePeriod(), TimeUnit.SECONDS);//这里感觉可以把提取到配置文件种
    }

    /**
     * 进行进行yolo识别，同时通过websocket返回给前端识别后的数据
     *      (这里将这部分代码抽取出来)
     * @param session
     * @param command
     * @param result
     */
    private void yoloDetect(WebSocketSession session,String[] command,Map result){

        try {
            // 使用 ProcessBuilder 构建并启动进程
            ProcessBuilder processBuilder = new ProcessBuilder(command);
            processBuilder.redirectErrorStream(true); // 将错误流和标准输出流合并
            Process process = processBuilder.start();

            // 获取输出并打印
            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
            String line;

            Map<String,Object> detectResult=new Hashtable<>();//检测的结果
            // 定义匹配物体类型和数量的正则表达式
            Pattern detectionPattern = Pattern.compile("(\\d+)\\s([a-zA-Z]+), ");
            while ((line = reader.readLine()) != null) {
//                    System.out.println(line);//配置好后在注释掉
                // 只处理以 "image" 开头的行
                if (line.startsWith("image")) {
//                        System.out.println("Processing detection result: " + line);

                    // 查找检测的类型和数量
                    Matcher matcher = detectionPattern.matcher(line);
                    while (matcher.find()) {
                        // group(1) 是数量，group(2) 是类别
                        Integer count =Integer.valueOf(matcher.group(1));
                        String type = matcher.group(2);
                        System.out.println("检测到 " + count + " 个 " + type);
                        detectResult.put(type,count);
//                                session.sendMessage(new TextMessage("检测到 " + count + " 个 " + type));
                    }
                    result.put("detectResult",detectResult);
                    session.sendMessage(new TextMessage(JSONObject.toJSONString(result)));
                }
            }

            // 等待进程结束
            int exitCode = process.waitFor();
            System.out.println("Process exited with code: " + exitCode);

        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }

    }

    @Override
    public void handleMessage(WebSocketSession session, WebSocketMessage<?> message) throws Exception {

    }

    @Override
    public void handleTransportError(WebSocketSession session, Throwable exception) throws Exception {

    }

    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus closeStatus) throws Exception {
        // 1.取消定时任务
        if (scheduledFuture != null && !scheduledFuture.isCancelled()) {
            scheduledFuture.cancel(true);
            System.out.println("task stopped.");
        }

        // 2.关闭定时任务线程池
        scheduledExecutorService.shutdown();
        try {
            if (!scheduledExecutorService.awaitTermination(1, TimeUnit.SECONDS)) {
                scheduledExecutorService.shutdownNow();
            }
        } catch (InterruptedException e) {
            scheduledExecutorService.shutdownNow();
        }

        // 3.关闭YOLO执行线程池
        yoloExecutor.shutdown();
        try {
            if (!yoloExecutor.awaitTermination(1, TimeUnit.SECONDS)) {
                yoloExecutor.shutdownNow();
            }
        } catch (InterruptedException e) {
            yoloExecutor.shutdownNow();
        }

        // 停止摄像头抓拍
        cameraCaputureUtil.stop();
        versonCounter.getAndIncrement();

        System.out.println("任务已经关闭");
    }


    @Override
    public boolean supportsPartialMessages() {
        return false;
    }
}
