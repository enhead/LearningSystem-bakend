package com.ruanxie;

import com.ruanxie.utils.HuebUtil;
import lombok.extern.slf4j.Slf4j;
import net.lightbody.bmp.BrowserMobProxy;
import net.lightbody.bmp.BrowserMobProxyServer;
import net.lightbody.bmp.client.ClientUtil;
import net.lightbody.bmp.core.har.Har;
import net.lightbody.bmp.core.har.HarEntry;
import net.lightbody.bmp.proxy.CaptureType;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.support.DefaultListableBeanFactory;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.core.io.ResourceLoader;

import java.io.IOException;
import java.util.Scanner;

@SpringBootTest
@Slf4j
class IntelligentServerApplicationTests {

    @Test
    void contextLoads() {
        System.out.println("hello world");
    }

    /**
     * 下面这个测试失败了，打算先看看能不能用selenium
     */
//    @Autowired
//    WebDriver webDriver;
//    @Autowired
//    BrowserMobProxy browserMobProxy;
//    @Autowired
//    ChromeOptions chromeOptions;
//    @Test
//    void testSelenium(){
////        webDriver.get("https://blog.csdn.net/weixin_44627014/article/details/140064313");
//        //创建一个Selenium代理对象，这个proxy能够定义端口
//        Proxy seleniumProxy= ClientUtil.createSeleniumProxy(browserMobProxy);//别导错包
//        //这个别看很多余，但是少了这个是会报错的
//        DesiredCapabilities capabilities=new DesiredCapabilities();
//        capabilities.setCapability(CapabilityType.PROXY,seleniumProxy);
//        capabilities.setAcceptInsecureCerts(true);//一定要设置这个不然会警告
//
//        //创建一个HAR，会给捕获的东西创建一个名字
//        //HAR（HTTP Archive）是一种用于记录和存储HTTP会话的格式
//        //就是你看到网络请求中的各种信息
//        browserMobProxy.newHar();
//
//        //浏览器内核（谷歌,edge,火狐）
//        //这里因为有多个浏览器，这里就用edge了,理论上是可以配置多个的
//        String browserDriver="webdriver.edge.driver";
//        String browserURL="src/main/resources/edgedriver_win64/msedgedriver.exe";
//        // 设置 Microsoft Edge WebDriver 的路径
//        System.setProperty(browserDriver,browserURL);//这里其实是能放在配置文件中，这里为了图省事了
//
//        //开启一个浏览器，来模拟登录
//        WebDriver driver=new EdgeDriver(capabilities);
//        driver.get("https://blog.csdn.net/weixin_44627014/article/details/140064313");
//    }

    /**
     * 最后证明是edge驱动的问题，在另一个项目能运行，但是这里却会报错
     * （呜呜耗时：半个上午+一个小时）
     *
     * 解决: 没有完全解决，墙内墙外到处看，都解决不了
     *      切换成谷歌驱动
     */
    @Test
    void GetSelenium(){
        //TODO 奇了怪了，无法使用edge，同样的代码在另一个代码中能用。因此这里换成了谷歌

        // 设置 Microsoft Edge WebDriver 的路径
//        System.setProperty("webdriver.edge.driver", "src/main/resources/edgedriver_win64/msedgedriver.exe");
        // 创建 Edge WebDriver 实例
//        WebDriver driver=new EdgeDriver();

        // 启动 BrowserMob Proxy
        BrowserMobProxy proxy = new BrowserMobProxyServer();
        proxy.start();
        proxy.setHarCaptureTypes(CaptureType.RESPONSE_CONTENT);
        proxy.enableHarCaptureTypes(CaptureType.RESPONSE_BINARY_CONTENT);
        // 创建代理对象
        Proxy seleniumProxy = ClientUtil.createSeleniumProxy(proxy);
        proxy.newHar("com.hueb");



        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");

        options.setProxy(seleniumProxy);
        options.setAcceptInsecureCerts(true);

        System.setProperty("webdriver.chrome.driver", "src/main/resources/chromedriver-win64/chromedriver.exe");// chromedriver服务地址
        WebDriver driver = new ChromeDriver(options); // 新建一个WebDriver 的对象，但是new 的是谷歌的驱动




        // 打开百度网站
        driver.get("http://www.baidu.com");
//        driver.get("https://cas-443.webvpn.hueb.edu.cn/authserver/login?service=https%3A%2F%2Fwebvpn.hueb.edu.cn%2Fusers%2Fauth%2Fcas%2Fcallback%3Furl");

        WebDriver webDriver1=new ChromeDriver(options);
        driver.get("https://jwxt.webvpn.hueb.edu.cn/jwglxt/xtgl/index_initMenu.html?jsdm=&_t=1711540059835");
        // 获取并处理 HAR 内容
        Har har = proxy.getHar();
        for (HarEntry entry : har.getLog().getEntries()) {
            String requestUrl = entry.getRequest().getUrl();
            if (requestUrl.startsWith("https://cas-443.webvpn.hueb.edu.cn/authserver/getCaptcha.htl")) {
                System.out.println("Captcha URL: " + requestUrl);
                // 在此处处理验证码图片，例如保存到文件
                System.out.println(entry.getResponse().getContent().getText());
            }
        }
    }

    /**
     * 这里是为了测试SeleniumAndProxy的bean对象能否正常运行?
     *
     * 测试结果：成功
     *
     * 到启动项中在试一次，发现不行，相对路径竟然神奇的变为了:C:\Users\wuyihan\Desktop\current_project\LeaningSystem\LeaningSystem-bakend\src\main\resources\chromedriver-win64\chromedriver.exe
     * 但是测试时能够成功
     * 测试项能够成功的路径为：String browserURL="src/main/resources/chromedriver-win64/chromedriver.exe";
     * System.setProperty(browserDriver,browserURL);//所以这里不采用这种方法了，将使用的是
     */
//    @Autowired
//    WebDriver webDriver;
//    @Autowired
//    BrowserMobProxy browserMobProxy;
//    @Test
//    public void TestSeleniumAndProxyBeanObject(){
//
//        browserMobProxy.newHar();
//        webDriver.get("https://cas-443.webvpn.hueb.edu.cn/authserver/getCaptcha.htl");
//        Har har=browserMobProxy.getHar();
//        for (HarEntry entry : har.getLog().getEntries()) {
//            String requestUrl = entry.getRequest().getUrl();
//            if (requestUrl.startsWith("https://cas-443.webvpn.hueb.edu.cn/authserver/getCaptcha.htl")) {
//                System.out.println("Captcha URL: " + requestUrl);
//                // 在此处处理验证码图片，例如保存到文件
//            }
//        }
//        webDriver.quit();
//    }

    /**
     * 获取浏览器驱动的绝对位置(不知道为什么)
     */
    @Autowired
    private ResourceLoader resourceLoader;
    @Test
    public void getDriverPath() throws IOException {
        String browserDriver="webdriver.chrome.driver";
        String browserURL="intelligent-learning-situation-analysis/intelligent-server/src/main/resources/chromedriver-win64/chromedriver.exe";
        // 加载资源文件
        org.springframework.core.io.Resource resource = resourceLoader.getResource("classpath:chromedriver-win64/chromedriver.exe");

        String chromeDriverPath = resource.getFile().getAbsolutePath();

//        String browserURL="C:\\Users\\wuyihan\\Desktop\\current_project\\LeaningSystem\\LeaningSystem-bakend\\intelligent-learning-situation-analysis\\intelligent-server\\src\\main\\resources\\chromedriver-win64\\chromedriver.exe";
        // 设置 Microsoft Edge WebDriver 的路径（环境变量中）
//        System.setProperty(browserDriver,browserURL);
        System.setProperty(browserDriver,chromeDriverPath);
        log.info(chromeDriverPath);
    }

    /**
     * 测试抓取验证码
     */
    @Autowired
    HuebUtil huebUtil;
    @Autowired
    HuebUtil huebUtil1;
    @Test
    public void testGetCapture() throws InterruptedException {
        huebUtil.getCaptcha();
        Thread.sleep(100000);
    }
    @Autowired
    private ApplicationContext applicationContext;
    @Test
    public void testGetHuebCookie() throws InterruptedException {
        Scanner scanner=new Scanner(System.in);
        huebUtil.getCaptcha();

        String cookie= huebUtil.getCookies("202222450342","2790440179wyh",scanner.next());
        System.out.println(cookie);
//        huebUtil.getWebDriver().get("https://jwxt.webvpn.hueb.edu.cn/jwglxt/xtgl/index_initMenu.html?jsdm=&_t=1722604497339");
//        Thread.sleep(100000);
//        huebUtil.getWebDriver().manage().deleteAllCookies();//deleteAllCookies();
        // 清除本地存储
//        webDriver.executeScript("window.localStorage.clear();");
//        webDriver.executeScript("window.sessionStorage.clear();");
        // 清除LocalStorage
//        ((JavascriptExecutor) webDriver).executeScript("window.localStorage.clear();");

// 清除SessionStorage
//        ((JavascriptExecutor) webDriver).executeScript("window.sessionStorage.clear();");
        // 刷新页面以查看是否仍然保持登录状态
//        webDriver.navigate().refresh();

        //获取上下文
//        DefaultListableBeanFactory defaultListableBeanFactory =
//                (DefaultListableBeanFactory)applicationContext.getAutowireCapableBeanFactory();
        //销毁指定实例 execute是上文注解过的实例名称 name="execute"
//        defaultListableBeanFactory.destroyBean("webDriver");
//        defaultListableBeanFactory.registerBeanDefinition("webDriver",webDriver);

//        webDriver=defaultListableBeanFactory.getBean(WebDriver.class);
//        webDriver.get("https://cas-443.webvpn.hueb.edu.cn/authserver/login");
//        huebUtil.getWebDriver().get("data:,");
        //TODO 探究：这里不知道为什么，删除cookie   ，再次刷新就会恢复，有时候使用退出登录请求也无法退出
//        huebUtil.getWebDriver().get("https://cas-443.webvpn.hueb.edu.cn/cas/logout?service=https://webvpn.heuet.edu.cn");
//        huebUtil.getWebDriver().get("https://jwxt.webvpn.hueb.edu.cn/jwglxt/logout?t=1722649064939&login_type=");
//        huebUtil.getWebDriver().navigate().refresh();
//        System.out.println(huebUtil.getWebDriver().manage().getCookies());
//        WebDriver webDriver1=new ChromeDriver(chromeOptions);
//        webDriver1.get("https://cas-443.webvpn.hueb.edu.cn/authserver/login?service=https%3A%2F%2Fwebvpn.hueb.edu.cn%2Fusers%2Fauth%2Fcas%2Fcallback%3Furl");
//        huebUtil.getWebDriver().get("https://cas-443.webvpn.hueb.edu.cn/authserver/login?service=https%3A%2F%2Fwebvpn.hueb.edu.cn%2Fusers%2Fauth%2Fcas%2Fcallback%3Furl");
//        cookie= huebUtil.getCookies("202222450342","zhang1129",scanner.next());
//        System.out.println(cookie);
//        huebUtil.getCaptcha();
//        huebUtil.getWebDriver().get("https://cas-443.webvpn.hueb.edu.cn/authserver/login?service=https%3A%2F%2Fwebvpn.hueb.edu.cn%2Fusers%2Fauth%2Fcas%2Fcallback%3Furl");
        scanner.next();//阻塞一下线程

    }


}





//TODO 有时间：为每个登录的用户创建自己的浏览器
/*
对，你需要确保在用户登录成功时，将 `userId` 存储在 `HttpSession` 中，以便在会话销毁时能够正确清理 `WebDriver` 实例。

### 修改登录接口

在登录接口中，除了存储 `WebDriver` 实例外，还需要将 `userId` 存储在 `HttpSession` 中：

```java
@PostMapping("/login")
@ApiOperation("登录")
public Result<UserLoginVO> login(@RequestBody UserLoginDTO userLoginDTO, HttpSession session) {
    log.info("用户登录：{}", userLoginDTO);
    User user = userService.login(userLoginDTO);

    // 生成 JWT 令牌
    Map<String, Object> claims = new HashMap<>();
    claims.put(JwtClaimsConstant.accountId, user.getAccountId());
    claims.put(JwtClaimsConstant.role, user.getRole());
    String token = JwtUtil.createJWT(
            jwtProperties.getAdminSecretKey(),
            jwtProperties.getAdminTtl(),
            claims);
    log.info("jwt令牌生成成功：{}", token);

    UserLoginVO userLoginVO = new UserLoginVO();
    BeanUtils.copyProperties(user, userLoginVO);
    userLoginVO.setToken(token);

    // 存储 userId 和 WebDriver 实例到 session
    session.setAttribute("userId", user.getAccountId());
    try {
        WebDriver webDriver = webDriverManager.createWebDriverForUser(user.getAccountId());
        session.setAttribute("webDriver", webDriver);
    } catch (IOException e) {
        e.printStackTrace();
        return Result.failure("Failed to create WebDriver");
    }

    return Result.success(userLoginVO);
}
```

### 修改 `SessionListener`

确保 `SessionListener` 能够获取到 `userId` 并清理 `WebDriver` 实例：

```java
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.servlet.http.HttpSessionEvent;
import javax.servlet.http.HttpSessionListener;

@Component
public class SessionListener implements HttpSessionListener {

    @Autowired
    private WebDriverManager webDriverManager;

    @Override
    public void sessionDestroyed(HttpSessionEvent se) {
        String userId = (String) se.getSession().getAttribute("userId");
        if (userId != null) {
            webDriverManager.removeWebDriverForUser(userId);
        }
    }
}
```

### 完整的 `WebDriverManager` 和 `WebDriverFactory`

确保 `WebDriverManager` 和 `WebDriverFactory` 实现正确：

```java
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@Component
public class WebDriverManager {

    @Autowired
    private WebDriverFactory webDriverFactory;
    @Autowired
    private ChromeOptions chromeOptions;

    private Map<String, WebDriver> userWebDrivers = new HashMap<>();

    public WebDriver createWebDriverForUser(String userId) throws IOException {
        WebDriver webDriver = userWebDrivers.get(userId);
        if (webDriver == null) {
            webDriver = webDriverFactory.createWebDriver(chromeOptions);
            userWebDrivers.put(userId, webDriver);
        }
        return webDriver;
    }

    public WebDriver getWebDriverForUser(String userId) {
        return userWebDrivers.get(userId);
    }

    public void removeWebDriverForUser(String userId) {
        WebDriver webDriver = userWebDrivers.remove(userId);
        if (webDriver != null) {
            webDriver.quit();
        }
    }
}
```

```java
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class WebDriverFactory {

    @Autowired
    private ResourceLoader resourceLoader;
    @Autowired
    private ChromeDriverProperties chromeDriverProperties;

    public WebDriver createWebDriver(ChromeOptions chromeOptions) throws IOException {
        // 加载资源文件
        org.springframework.core.io.Resource resource = resourceLoader.getResource(chromeDriverProperties.getDriverPath());
        String chromeDriverPath = resource.getFile().getAbsolutePath();
        // 设置 ChromeDriver 路径
        System.setProperty(WebDriverConstant.WEBDRIVER_CHROME_DRIVER, chromeDriverPath);

        // 创建 WebDriver 实例
        return new ChromeDriver(chromeOptions);
    }
}
```

### 确保配置类

确保配置类注册 `SessionListener`：

```java
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.servlet.http.HttpSessionListener;

@Configuration
public class AppConfig {

    @Bean
    public HttpSessionListener httpSessionListener() {
        return new SessionListener();
    }
}
```

这样每个用户登录时都会创建一个 `WebDriver` 实例，并将其与用户会话关联。在会话结束时，将清理该用户的 `WebDriver` 实例。
 */
