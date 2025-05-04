# 基于课程知识图谱的问答系统

这是一个基于知识图谱的课程问答系统，可以回答关于课程、知识单元和知识点的问题。

## 功能特点

- 支持课程相关问答（介绍、大纲、学时等）
- 支持知识单元相关问答（介绍、包含的知识点等）
- 支持知识点相关问答（重要程度、掌握程度等）
- 支持前置知识查询
- 支持相关课程查询
- 统一的异常处理机制
- 支持跨域请求
- 提供健康检查接口

## 系统要求

- Python 3.7+
- Neo4j 数据库
- 其他依赖见 requirements.txt

## 安装步骤

1. 克隆项目到本地：
```bash
git clone [项目地址]
cd course-qa-system
```

2. 安装依赖：
```bash
pip install -r requirements.txt
```

3. 配置数据库：
   - 在 `config/database.py` 中配置 Neo4j 数据库连接信息
   - 确保 Neo4j 数据库已启动

4. 初始化知识图谱：
```bash
# 清空数据库（谨慎使用）
# python resource/scripts/clear_database.py

# 构建知识图谱
python resource/scripts/build_graph.py
```

## 启动服务

```bash
python app.py
```

服务将在 http://localhost:5000 启动

## API 接口

### 1. 服务状态检查

- URL: `/`
- 方法: GET
- 响应:
```json
{
    "code": 200,
    "msg": "success",
    "data": "问答系统服务正常运行"
}
```

### 2. 问答接口

- URL: `/api/chat`
- 方法: POST
- 请求体:
```json
{
    "question": "离散结构的知识点有哪些？"
}
```
- 响应:
```json
{
    "code": 200,
    "msg": "success",
    "data": "离散结构包含的知识点如下：..."
}
```

### 3. 健康检查接口

- URL: `/api/health`
- 方法: GET
- 响应:
```json
{
    "code": 200,
    "msg": "success",
    "data": "服务正常运行"
}
```

## 错误处理

系统实现了统一的异常处理机制，所有错误响应都遵循以下格式：

```json
{
    "code": 500,  // HTTP状态码
    "msg": "错误信息",
    "data": null
}
```

错误类型包括：
1. HTTP错误（如404、500等）
2. 业务逻辑错误
3. 系统内部错误

## 示例问题

1. 课程相关：
   - 离散结构的介绍是什么？
   - 离散结构的教学大纲是什么？
   - 离散结构的学时是多少？
   - 离散结构的知识单元有哪些？
   - 离散结构属于什么专业？

2. 知识单元相关：
   - 程序设计基础的前置知识单元有哪些？
   - 程序设计基础的后继知识单元有哪些？
   - 建模基础涵盖哪些知识点？
   - 建模基础属于什么课程？

3. 知识点相关：
   - 递归的重要程度是什么？
   - 递归的掌握程度要求是什么？
   - 递归的前置知识点有哪些？
   - 递归的后继知识点有哪些？

4. 课程关系相关：
   - 操作系统的先修课程有哪些？
   - 操作系统的后继课程有哪些？
   - 操作系统的前置课程有哪些？

## 项目结构

```
course-qa-system/
├── app.py            # 主程序入口
├── config/           # 配置文件
│   └── database.py  # 数据库配置
├── core/            # 核心功能模块
│   ├── chatbot_graph.py    # 问答系统主类
│   ├── question_classifier.py  # 问题分类器
│   ├── question_parser.py      # 问题解析器
│   └── answer_search.py        # 答案搜索器
├── resource/        # 资源文件
│   ├── data/       # 数据文件
│   │   └── 特征词/  # 特征词文件
│   └── scripts/    # 脚本文件
│       ├── build_graph.py     # 构建知识图谱
│       ├── build_relations.py # 构建关系
│       └── clear_database.py  # 清空数据库（谨慎使用）
├── common/          # 公共工具
│   └── Result.py   # 统一响应格式
├── requirements.txt # 项目依赖
└── README.md       # 项目说明
```

## 注意事项

1. 确保 Neo4j 数据库已正确配置并运行
2. 首次运行前需要执行知识图谱构建脚本
3. 建议使用虚拟环境运行项目
4. 系统会自动处理未捕获的异常，返回友好的错误信息
5. 特征词文件位于 `resource/data/特征词/` 目录下
6. 数据库配置信息在 `config/database.py` 中设置

## 开发说明

1. 特征词文件说明：
   - `kecheng.txt`: 课程相关特征词
   - `kechengJX.txt`: 课程教学相关特征词
   - `kechengNX.txt`: 课程内容相关特征词
   - `zhuanye.txt`: 专业相关特征词
   - `xiti.txt`: 习题相关特征词

2. 数据库配置：
   - 默认连接地址：http://localhost:7474
   - 用户名和密码在 `config/database.py` 中配置

3. 调试模式：
   - 开发时建议开启 debug 模式
   - 生产环境请关闭 debug 模式

## 许可证

[许可证类型] 