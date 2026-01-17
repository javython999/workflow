# Kafka Connector 설정
### config.json
```json
{	
    "connector.class": "io.debezium.connector.mysql.MySqlConnector",	
    "tasks.max": "1",	
    "database.hostname": "mysql",	
    "database.port": "3306",	
    "database.user": "debezium",	
    "database.password": "debezium_password",	
    "database.server.id": "184054",	"topic.prefix": "financial",	
    "database.include.list": "finance_app",	
    "schema.history.internal.kafka.bootstrap.servers": "kafka:29092",	
    "schema.history.internal.kafka.topic": "financial.schema.history",	
    "include.schema.changes": "true",	
    "transforms": "unwrap",	
    "transforms.unwrap.type": "io.debezium.transforms.ExtractNewRecordState",	
    "key.converter": "org.apache.kafka.connect.json.JsonConverter",	
    "value.converter": "org.apache.kafka.connect.json.JsonConverter",	
    "key.converter.schemas.enable": "false",	
    "value.converter.schemas.enable": "false"
}
```

# Kafka Connector 등록 및 확인
```shell
curl -X PUT -H "Content-Type: application/json" --data @C:\\config.json http://localhost:8083/connectors/mysql-connector/config
```
```shell
curl http://localhost:8083/connectors
```

# Kafka 토픽 목록 확인
```shell
docker exec kafka kafka-topics --bootstrap-server localhost:9092 --list
```