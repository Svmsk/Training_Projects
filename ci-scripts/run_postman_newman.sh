#!/usr/bin/env bash
COLLECTION="postman/BlazeDemo.postman_collection.json"
REPORT_DIR="postman/reports"
mkdir -p $REPORT_DIR

if ! command -v newman &> /dev/null
then
  echo "Newman not found. Install with: npm install -g newman newman-reporter-html"
  exit 1
fi

newman run "$COLLECTION" -r cli,html --reporter-html-export "$REPORT_DIR/report.html"
echo "Report generated at $REPORT_DIR/report.html"
