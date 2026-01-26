package com.fraud.detection.algorithms

import com.fraud.detection.models.Transaction
import org.scalatest.flatspec.AnyFlatSpec
import org.scalatest.matchers.should.Matchers
import java.sql.Timestamp

class FraudScorerSpec extends AnyFlatSpec with Matchers {
  
  val scorer = FraudScorer()
  
  def createTransaction(amount: Double = 100.0): Transaction = {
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
      billingCountry = "US",
      shippingCountry = "US",
      isFirstPurchase = false,
      accountAge = 365,
      previousTransactionCount = 10,
      averageTransactionAmount = 100.0
    )
  }
  
  "FraudScorer" should "return FraudScore object" in {
    val transaction = createTransaction()
    val fraudScore = scorer.score(transaction)
    
    fraudScore.transactionId shouldBe "TXN123"
    fraudScore.userId shouldBe "USER456"
  }
  
  it should "include processing time" in {
    val transaction = createTransaction()
    val fraudScore = scorer.score(transaction)
    
    fraudScore.processingTimeMs should be >= 0L
  }
  
  it should "include ML model scores" in {
    val transaction = createTransaction()
    val fraudScore = scorer.score(transaction)
    
    fraudScore.randomForestScore shouldBe 50.0
    fraudScore.xgboostScore shouldBe 50.0
  }
  
  it should "calculate combined fraud score" in {
    val transaction = createTransaction()
    val fraudScore = scorer.score(transaction)
    
    fraudScore.fraudScore should be >= 0.0
    fraudScore.fraudScore should be <= 100.0
  }
}