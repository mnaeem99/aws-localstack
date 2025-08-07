#!/bin/bash
set -e

echo "Waiting for OpenSearch to be ready..."

until curl -s http://localhost:4566/opensearch; do
  sleep 2
done

echo "Creating index 'tipo_app_index'..."

curl -XPUT "http://localhost:4566/opensearch/tipo_app_index" \
  -H "Content-Type: application/json" \
  -d '{"settings":{"number_of_shards":1},"mappings":{"properties":{"name":{"type":"text"}}}}'

echo "Index created."
