# 时间 2024-9-18 22:58
# -*- coding: utf-8 -*-
from http.client import HTTPException

from flask import Flask,request,jsonify
from flask_cors import CORS
from answer_search import AnswerSearcher
from question_classifier import QuestionClassifier
from question_parser import QuestionPaser
from common.Result import Result


"""
问题：
离散结构=可以替换各种课程
        
# problems=["离散结构的知识单元","离散结构属于什么","数学基础的知识点","离散结构的先修课程","递归的掌握程度","递归的重要程度","李四的职称","李四老师多大","李四老师性别","张三的学号","张三同学的性别","张三同学多大","张三上大几","张三选修的课程","李四讲授的课程","张三什么专业的","李四管理的学生",]
    # problems=["离散结构的知识单元有哪些","离散结构的简介","离散结构的学时是多少","操作系统的先修课程有什么","离散结构的教学大纲","离散结构的知识点有哪些",
    #           "离散结构属于什么专业","功能组织掌握程度","功能组织重要程度","递归的前置知识点",
    #           "递归的后继知识点","程序设计基础的前置知识单元","程序设计基础的后继知识单元","操作系统的后继课程","操作系统的前置课程","建模基础涵盖哪些知识点",
    #           "建模基础属于什么课程","离散结构有多少知识单元？","离散结构有多少知识点？"]
"""



# 须知：
# 1.这里做了两个改造：searcher.search_main中返回的是一个字符串，里面还有可能想查找的东西
        # 原本这里返回的是一个数组
# 2.这里我还没有仔细看代码，但是这里返回的是一个数组，这里我就取一个

# 主要的功能都是从这个类来的
class ChatBotGraph:
    def __init__(self):
        self.classifier = QuestionClassifier()
        self.parser = QuestionPaser()
        self.searcher = AnswerSearcher()

    def chat_main(self, sent):
        answer = '没能理解您的问题，我数据量有限，仍在扩充中...'
        res_classify = self.classifier.classify(sent)

        # print('类别：',res_classify)
        res_sql = self.parser.parser_main(res_classify)
        # print('sql语句',res_sql)

        final_answers = self.searcher.search_main(res_sql)
        return final_answers

app = Flask(__name__)
CORS(app)  #TODO 解决跨域问题 允许所有来源的跨域请求

# 网络请求相关
@app.route('/')
def hello_world():
    return 'Hello World'

# 构造聊天的结果,想着想java那样统一下返回结果
@app.route('/api/chat',methods=['POST'])
def chat():
    json=request.get_json()
    question=json['question']
    print(f'通过网络请求得到的问题：{question}')
    # TODO 就是这里还有一个可能要查找，这里看看咋放进来，这里先写个最基本的
    answer=handler.chat_main(question)
    print(f'这里是得到的答案:{answer}')

    return jsonify(Result.success(answer).to_dict())


# 这里搞了个全局异常处理，如果找不到答案时返回(有时候找不到问题时会报错)
# 想debug把这个注释掉
 # 注册全局异常处理器
@app.errorhandler(Exception)
def handle_exception(e):
    print(e)
    # 区分 HTTP 异常和其他普通异常
    if isinstance(e, HTTPException):
        return jsonify(Result.error(f"HTTP错误: {e.description}").to_dict()), e.code
    else:
        # 返回自定义的错误信息，HTTP 状态码 500
        return jsonify(Result.error(f"服务器内部错误: {str(e)}").to_dict()), 500


if __name__ == '__main__':
    handler = ChatBotGraph()  # 提前进行初始化
    app.run(debug=True)