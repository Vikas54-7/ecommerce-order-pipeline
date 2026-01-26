package com.fraud.detection

import org.apache.spark.sql.SparkSession

object FraudDetectionApp {
  def main(args: Array[String]): Unit = {
    println("E-Commerce Fraud Detection Pipeline")
    val spark = SparkSession.builder().appName("FraudDetection").getOrCreate()
    spark.stop()
  }
}
