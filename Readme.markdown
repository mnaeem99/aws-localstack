# LocalStack AWS Setup and Commands

## Setup AWS LocalStack Docker on Windows
- **Install Docker Desktop**: Download and install Docker Desktop from the official Docker website.
- **Install AWS CLI**: Install the AWS CLI using `pip install awscli` or download the Windows installer from AWS.
- **Install LocalStack CLI**: Run `pip install localstack` to install the LocalStack CLI.
- **Pull LocalStack Docker Image**: Execute `docker pull localstack/localstack` to download the LocalStack image.
- **Start LocalStack**: Run `docker run --rm -p 4566:4566 -p 4510-4559:4510-4559 localstack/localstack` or use `localstack start` for CLI startup.

## Starting Services
- **Start Services with LocalStack CLI**: `set SERVICES=s3,lambda,opensearch,dynamodb && localstack start`
- **Start Services with Docker Compose**: `docker-compose up`

## Check Services Status
- **Check Status**: `localstack status services`

## S3 Operations
- **Create S3 Bucket**: `aws --endpoint-url=http://localhost:4566 s3 mb s3://my-local-bucket`
- **List S3 Buckets**: `aws --endpoint-url=http://localhost:4566 s3 ls`

## Lambda Operations
- **Deploy Lambda Function**: `aws --endpoint-url=http://localhost:4566 lambda create-function --function-name hello-java --runtime java11 --handler com.example.HelloHandler --memory-size 512 --zip-file fileb://lambda-java-example/target/lambda-java-example-1.0-SNAPSHOT.jar --role arn:aws:iam::000000000000:role/lambda-role`
- **Invoke Lambda Function**: `aws --endpoint-url=http://localhost:4566 lambda invoke --function-name hello-java out.txt; Get-Content out.txt`

## OpenSearch Operations
- **Create OpenSearch Domain**: `awslocal opensearch create-domain --domain-name my-domain --engine-version OpenSearch_2.11 --cluster-config InstanceType=t2.small.search,InstanceCount=1`
- **Create Index**: `curl -XPUT http://localhost:4566/tipo_app_index -H "Host: my-domain.us-east-1.opensearch.localhost.localstack.cloud" -H "Content-Type: application/json" -d "{\"settings\":{\"number_of_shards\":1},\"mappings\":{\"properties\":{\"name\":{\"type\":\"text\"}}}}"`
- **Add Document to Index**: `curl -XPOST http://localhost:4566/tipo_app_index/_doc/1 -H "Host: my-domain.us-east-1.opensearch.localhost.localstack.cloud" -H "Content-Type: application/json" -d "{\"name\": \"Naeem\"}"`
- **Search and Filter Documents**: `curl -XGET "http://localhost:4566/tipo_app_index/_search" -H "Host: my-domain.us-east-1.opensearch.localhost.localstack.cloud" -H "Content-Type: application/json" -d "{\"query\": {\"match\": {\"name\": \"Naeem\"}}}"`
- **Update Document**: `curl -XPOST "http://localhost:4566/tipo_app_index/_update/1" -H "Host: my-domain.us-east-1.opensearch.localhost.localstack.cloud" -H "Content-Type: application/json" -d "{\"doc\": {\"name\": \"Muhammad Naeem\"}}"`
- **Delete Document**: `curl -XDELETE "http://localhost:4566/tipo_app_index/_doc/1" -H "Host: my-domain.us-east-1.opensearch.localhost.localstack.cloud"`
- **Bulk API (Index Multiple Documents)**: `echo {"index": {"_id": "2"}}>bulk.json & echo {"name": "Ali"}>>bulk.json & echo {"index": {"_id": "3"}}>>bulk.json & echo {"name": "Sara"}>>bulk.json` then `curl -XPOST "http://localhost:4566/tipo_app_index/_bulk" -H "Host: my-domain

