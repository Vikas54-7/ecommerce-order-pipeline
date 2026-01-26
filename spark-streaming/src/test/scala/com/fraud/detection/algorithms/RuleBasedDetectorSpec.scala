package com.fraud.detection.algorithms

import com.fraud.detection.models.Transaction
import org.scalatest.flatspec.AnyFlatSpec
import org.scalatest.matchers.should.Matchers
import java.sql.Timestamp

class RuleBasedDetectorSpec extends AnyFlatSpec with Matchers {
  
  val detector = new RuleBasedDetector()
  
  def createTransaction(
    amount: Double = 100.0,
    isFirstPurchase: Boolean = false,
    billingCountry: String = "US",
    shippingCountry: String = "US",
    accountAge: Int = 365,
    avgAmount: Double = 100.0
  ): Transaction = {
    Transaction(
      transactionId = "TXN123",
      userId = "USER456",
      amount = amount,
      currency = "USD",
      paymentMethod = "credit_card",
      merchantId = "MERCH789",
      deviceFingerprint = "device123",
      ipAddress = "192.168.1.1",
      timestamp = new Timestamp(System.currentTimeMillis()),
      billingCountry = billingCountry,
      shippingCountry = shippingCountry,
      isFirstPurchase = isFirstPurchase,
      accountAge = accountAge,
      previousTransactionCount = 10,
      averageTransactionAmount = avgAmount
    )
  }
  
  "RuleBasedDetector" should "detect high amount transactions" in {
    val transaction = createTransaction(amount = 6000.0)
    val (score, factors) = detector.calculateScore(transaction)
    
    score should be >= 30.0
    factors should contain("Very high amount: $6000.0")
  }
  
  it should "detect medium amount transactions" in {
    val transaction = createTransaction(amount = 1500.0)
    val (score, factors) = detector.calculateScore(transaction)
    
    score should be >= 15.0
    factors should contain("High amount: $1500.0")
  }
  
  it should "flag first purchase" in {
    val transaction = createTransaction(isFirstPurchase = true)
    val (score, factors) = detector.calculateScore(transaction)
    
    score should be >= 20.0
    factors should contain("First purchase")
  }
  
  it should "detect country mismatch" in {
    val transaction = createTransaction(
      billingCountry = "US",
      shippingCountry = "CN"
    )
    val (score, factors) = detector.calculateScore(transaction)
    
    score should be >= 20.0
    factors should contain("Country mismatch")
  }
  
  it should "flag new accounts" in {
    val transaction = createTransaction(accountAge = 15)
    val (score, factors) = detector.calculateScore(transaction)
    
    score should be >= 15.0
    factors.exists(_.contains("New account")) shouldBe true
  }
  
  it should "detect amount ratio anomaly" in {
    val transaction = createTransaction(
      amount = 600.0,
      avgAmount = 100.0
    )
    val (score, factors) = detector.calculateScore(transaction)
    
    score should be >= 20.0
    factors.exists(_.contains("above average")) shouldBe true
  }
  
  it should "return low score for normal transaction" in {
    val transaction = createTransaction(
      amount = 100.0,
      isFirstPurchase = false,
      accountAge = 365,
      avgAmount = 100.0
    )
    val (score, factors) = detector.calculateScore(transaction)
    
    score shouldBe 0.0
    factors shouldBe empty
  }
  
  it should "cap score at 100" in {
    val transaction = createTransaction(
      amount = 10000.0,
      isFirstPurchase = true,
      billingCountry = "US",
      shippingCountry = "CN",
      accountAge = 5,
      avgAmount = 50.0
    )
    val (score, _) = detector.calculateScore(transaction)
    
    score should be <= 100.0
  }
}