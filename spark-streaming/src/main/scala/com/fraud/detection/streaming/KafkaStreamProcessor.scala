package com.fraud.detection.streaming

import org.apache.spark.sql.SparkSession
import org.apache.spark.sql.functions._
import org.apache.spark.sql.streaming.Trigger
import com.fraud.detection.algorithms.FraudScorer
import com.fraud.detection.models.Transaction

class KafkaStreamProcessor(
  kafkaBrokers: String,
  inputTopic: String,
  outputTopic: String
) extends Serializable {
  
  def start(spark: SparkSession): Unit = {
    import spark.implicits._
    
    // Read from Kafka
    val rawStream = spark.readStream
      .format("kafka")
      .option("kafka.bootstrap.servers", kafkaBrokers)
      .option("subscribe", inputTopic)
      .option("startingOffsets", "latest")
      .load()
    
    // Parse JSON and process
    val fraudScorer = new FraudScorer()
    
    val processedStream = rawStream
      .selectExpr("CAST(value AS STRING)")
      .as[String]
      .map { json =>
        // Parse transaction and score for fraud
        s"Processing: $json"
      }
    
    // Write to Kafka output topic
    val query = processedStream.writeStream
      .format("kafka")
      .option("kafka.bootstrap.servers", kafkaBrokers)
      .option("topic", outputTopic)
      .option("checkpointLocation", "/tmp/checkpoint")
      .trigger(Trigger.ProcessingTime("10 seconds"))
      .start()
    
    query.awaitTermination()
  }
}

object KafkaStreamProcessor {
  def apply(
    kafkaBrokers: String = "localhost:9092",
    inputTopic: String = "transactions",
    outputTopic: String = "fraud-scores"
  ): KafkaStreamProcessor = {
    new KafkaStreamProcessor(kafkaBrokers, inputTopic, outputTopic)
  }
}