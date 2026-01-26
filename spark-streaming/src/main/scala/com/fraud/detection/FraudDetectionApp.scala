package com.fraud.detection

import org.apache.spark.sql.SparkSession
import com.fraud.detection.streaming.KafkaStreamProcessor

object FraudDetectionApp {
  
  def main(args: Array[String]): Unit = {
    println("Starting E-Commerce Fraud Detection Pipeline")
    
    val spark = SparkSession.builder()
      .appName("FraudDetection")
      .config("spark.sql.shuffle.partitions", "12")
      .config("spark.streaming.kafka.maxRatePerPartition", "10000")
      .getOrCreate()
    
    try {
      println("✓ Spark session created")
      println("✓ Initializing Kafka stream processor...")
      
      val processor = KafkaStreamProcessor(
        kafkaBrokers = "localhost:9092",
        inputTopic = "transactions",
        outputTopic = "fraud-scores"
      )
      
      println("✓ Starting real-time fraud detection")
      processor.start(spark)
      
    } catch {
      case ex: Exception =>
        println(s"Error: ${ex.getMessage}")
        ex.printStackTrace()
        sys.exit(1)
    } finally {
      spark.stop()
    }
  }
}