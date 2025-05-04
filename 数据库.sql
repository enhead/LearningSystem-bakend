# TODO 这里和那个教学执行计划的专业最后写到语雀文档中
drop database if exists IntelligentSystem;


# 这里暂时先不管学院（机构）和尽量跳过实验课了
/*
 这里为了方便操作，像部分很简单的表，有一些不在做连接操作，而是直接存下名字，不在配合id查询了
 像下面专业这张表


 */
create schema IntelligentSystem;
use IntelligentSystem;
CREATE TABLE User(
    accountId VARCHAR(50) COMMENT '账号，对于学生使用学号',
    username  VARCHAR(50) UNIQUE COMMENT '用户名，后续可用于登录，具备唯一约束',
    password  VARCHAR(50) COMMENT '密码',
    role      CHAR(1) COMMENT '角色：''1''表示学生，''2''表示教学管理人员',
    avatar    varchar(1000) COMMENT '头像',
    PRIMARY KEY (accountId,role)
);

CREATE TABLE Student
(
    studentId     VARCHAR(50) PRIMARY KEY COMMENT '学号，直接就是用户的逻辑外键',
    studentName   VARCHAR(15) COMMENT '学生姓名',
    majorName     VARCHAR(50) COMMENT '专业名',
    className     VARCHAR(20) COMMENT '班级，例如："软工22_1"',
    yearOfEntry   VARCHAR(4) COMMENT '年级'
    -- nowSchoolYear VARCHAR(10) COMMENT '学年，例如："2023-2024"',
    -- nowTerm       CHAR(1) COMMENT '学期名，"1" 或者 "2"'
    # 这里发现这个没有什么意义，设为全局参数就行
    -- gender CHAR(1) COMMENT '性别 "1"表示男；"0"表示女', 不要了
    -- userId INT COMMENT '逻辑外键，参考UserInfo表的accountId'
);
-- 课表请求可以拿到所有信息
-- 如果需要机构id还需要从成绩表中获取


CREATE TABLE Teacher
(
    teacherId   VARCHAR(50) PRIMARY KEY COMMENT '教工号',
    teacherName VARCHAR(15) COMMENT '教师姓名'
);
-- 课表中能拿到，但是实践课拿不到

CREATE TABLE Course (
    courseId               VARCHAR(50) PRIMARY KEY COMMENT '课程号ID',
    courseName             VARCHAR(100) COMMENT '课程名称',
    credit                 FLOAT COMMENT '学分，保留2位小数',
    courseNature           VARCHAR(5) COMMENT '课程性质名称：必修、限选、任选',
    courseType             VARCHAR(5) COMMENT '课程标记：主修、辅修',
    courseCategoryName     VARCHAR(20) COMMENT '课程类别名称：全校基础课、公共基础课、任意选修课等',

    courseOwnershipName    VARCHAR(50) COMMENT '课程归属名称，关系到教学计划',

    totalLabHours          INT COMMENT '实验总学时',
    totalTheoryHours       INT COMMENT '理论总学时',
    totalPracticeHours     INT COMMENT '实践总学时'
);
# 课程总学时和组成可以推出来

-- (课表能查)(发现会有点问题，实践课记录不了)
-- 最终打算大部分字段：在教学执行计划的课程信息中查，然后课程归属在成绩表中查
-- 突然发现课程归属只有选修有
# TODO 待解决：就是课程归属这个字段，目前就发现只有课表能查，并且这个字段对后面的功能也只有选修才用得到，其他的还用不到，可能要考虑删掉了
#       这里只有选修才有这个，但是其他都没有


CREATE TABLE TeachingClass
(
    teachingClassId          VARCHAR(50) PRIMARY KEY COMMENT '教学班ID',
    teachingClassName        VARCHAR(150) COMMENT '教学班名称',

    courseId                 VARCHAR(50) COMMENT '课程号ID,逻辑外键'
    -- schoolYear               VARCHAR(10) COMMENT '学年名称 例如"2023-2024"',# 这里会跟下面有点冗余了
    -- termName                 CHAR(1) COMMENT '学期名称',
    # 这里感觉修读那边已经有了，这里的学年和学期名感觉不是特别有必要
    -- teachingClassComposition VARCHAR(100) COMMENT '教学班级组成，例如："软工22_1;软工22_2";"无";"2022"'
);
-- 课表中都有，成绩表中缺教学班组成，这里打算把教学班组成先删了


CREATE TABLE Enrollment
(
    teachingClassId VARCHAR(50) COMMENT '教学班ID',
    studentId       VARCHAR(50) COMMENT '学号',

    examType        VARCHAR(30) COMMENT '考试性质 例如"正常考试";"补考一"',
    -- grade CHAR(1) COMMENT '成绩',
    grade           CHAR(10) COMMENT '成绩 一般为保留一位的浮点型；但是也可能为"缺考"',
    schoolYear      VARCHAR(10) COMMENT '学年名 例如"2023",表示的是从2023-2024这个跨度的学年的    ',
    term            CHAR(1) COMMENT '学期名称',
    -- retakeFlag CHAR(1) COMMENT '重修标记' # 不考虑了砍掉，有点稀有
    -- 绩点和学分绩点可根据需要计算推导
    PRIMARY KEY (teachingClassId, studentId) COMMENT '主键由教学班ID和学号组成'
);
-- 成绩表都有

CREATE TABLE TeachingClassSchedule
(
    teachingClassId VARCHAR(50) COMMENT '教学班ID 逻辑外键',
    teacherId       VARCHAR(50) COMMENT '教工号ID 逻辑外键',
    weekRange       VARCHAR(50) COMMENT '周次，例如："1-6周,8-16周(双)"',
    classTime       VARCHAR(20) COMMENT '节次，例如："3-5节"',
    -- 教学班id、教工号id、周次和节次共同构成主键?

    classHourMark   VARCHAR(10) COMMENT '学时标记 例如"★"表示理论',
    campusName      VARCHAR(50) COMMENT '校区名称',
    venueName       VARCHAR(100) COMMENT '场地名称',
    PRIMARY KEY (teachingClassId, teacherId, weekRange, classTime) COMMENT '主键由教学班ID、教工号ID、周次和节次组成'
);
-- 课表中都能查

CREATE TABLE Major
(
    majorId   VARCHAR(50) PRIMARY KEY COMMENT '专业号ID',
    majorName VARCHAR(50) UNIQUE COMMENT '专业名'
);
-- 专业信息或成绩中能查

CREATE TABLE TeachingPlanInfo
(
    teachingPlanInfoId VARCHAR(50) PRIMARY KEY COMMENT '教学执行计划信息ID，例如："20224551";"F8010C699FE1EA26E0539FDA1EDEE66D"',
    majorName          VARCHAR(50) COMMENT '专业名 跟上面是一样的',
    yearOfEntry        VARCHAR(4) COMMENT '年级',
    courseCount        INT COMMENT '课程数',
    educationSystem    INT COMMENT '学制 4年；5年',
    minimumCredits     INT COMMENT '最低学分（限选+必修+任选）'
    -- 对于主修：任选固定为17分，必修固定按教学计划，能够推出限选
);
-- 专业信息中能查

CREATE TABLE TeachingPlanCourseInfo
(
    teachingPlanCourseInfoId VARCHAR(50) PRIMARY KEY COMMENT '教学执行计划课程信息ID 例如“EA08732A56F188ACE055000000000001”',
    courseId                 VARCHAR(50) COMMENT '课程号ID',
    teachingPlanInfoId       VARCHAR(50) COMMENT '教学执行计划信息ID 格式跟上面差不多',
    suggestedYear            VARCHAR(10) COMMENT '建议修读学年',
    suggestedTerm            VARCHAR(2) COMMENT '建议修读学期',

        -- coreCourseFlag BOOLEAN COMMENT '专业核心课标记 本处教务系统给的是有问题的，可能后续需要人为改'
    coreCourseFlag           BOOLEAN COMMENT '专业核心课标记，true表示是核心课，false表示不是'
        -- 最终决定放在这里
);
-- 专业执行计划中能查


-- 偷工减料版课表
create table CourseScheduleOfStudent
(
    studentId       varchar(50) primary key comment '学号',
    courseSchedule  json comment '当前学期学生对应的课表'
);

-- 建立索引
CREATE INDEX idx_teachingClassId ON TeachingClassSchedule (teachingClassId);
CREATE INDEX idx_majorName ON TeachingPlanInfo (majorName, yearOfEntry);
CREATE INDEX idx_teachingPlanInfoId ON TeachingPlanCourseInfo (teachingPlanInfoId);

insert into User values ('202222450342','wawu','123456','1','https://tse4-mm.cn.bing.net/th/id/OIP-C.8g0xLAm3y149ITMopaqEPAHaEK?w=303&h=180&c=7&r=0&o=5&dpr=2.2&pid=1.7');
insert into User values ('202222450339','walnut','123456','1','https://pic.baike.soso.com/p/20110814/20110814172427-1918516493.jpg');
insert into User values ('202222450619','heo','123456','1','https://profile-avatar.csdnimg.cn/91d4e23bbb0947bcb77ab8d03a159b97_xiugonghao.jpg!1');

-- 测试
# create table test(
#     id int primary key,
#     name varchar(100)
# );

-- 测试json存取
#create table TestJson
#(
#    json json not null
#);


# TODO 待做：加表，到课率、抬头率、作业完成情况
CREATE TABLE ClassDetect(
    studentId       varchar(50) COMMENT '学号',
    detectBegin     DATETIME    COMMENT '检测开始时间',
    detectEnd       DATETIME    COMMENT '检测结束时间',
    bowCount        INT         COMMENT '低头次数',
    writeCount      INT         COMMENT '写字次数',
    listenCount     INT         COMMENT '听讲次数',
    distractCount   INT         COMMENT '分心次数',
    readCount       INT         COMMENT '阅读次数'
);