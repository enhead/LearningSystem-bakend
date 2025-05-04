# -*- coding: utf-8 -*-

class DatabaseConfig:
    # Neo4j数据库配置
    NEO4J_URI = "http://localhost:7474"
    NEO4J_USERNAME = "neo4j"
    NEO4J_PASSWORD = "123456"
    
    @classmethod
    def get_neo4j_config(cls):
        return {
            "uri": cls.NEO4J_URI,
            "auth": (cls.NEO4J_USERNAME, cls.NEO4J_PASSWORD)
        } 