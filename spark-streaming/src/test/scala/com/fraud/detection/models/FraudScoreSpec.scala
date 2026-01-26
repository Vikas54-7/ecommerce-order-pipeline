package com.fraud.detection.models

import org.scalatest.flatspec.AnyFlatSpec
import org.scalatest.matchers.should.Matchers

class FraudScoreSpec extends AnyFlatSpec with Matchers {
  
  "FraudScore" should "calculate correct weighted fraud score" in {
    val fraudScore = FraudScore(
      transactionId = "TXN123",
      userId = "USER456",
      ruleBasedScore = 60.0,
      randomForestScore = 80.0,
      xgboostScore = 70.0,
      factors = Seq("High amount", "New account"),
      processingTimeMs = 50
    )
    
    // (60 * 0.30) + (80 * 0.35) + (70 * 0.35) = 18 + 28 + 24.5 = 70.5
    fraudScore.fraudScore shouldBe 70.5 +- 0.01
  }
  
  it should "classify as LOW risk when score < 30" in {
    val fraudScore = FraudScore(
      transactionId = "TXN123",
      userId = "USER456",
      ruleBasedScore = 20.0,
      randomForestScore = 25.0,
      xgboostScore = 15.0,
      factors = Seq.empty,
      processingTimeMs = 50
    )
    
    fraudScore.riskLevel shouldBe "LOW"
    fraudScore.recommendation shouldBe "APPROVE"
  }
  
  it should "classify as MEDIUM risk when 30 <= score < 70" in {
    val fraudScore = FraudScore(
      transactionId = "TXN123",
      userId = "USER456",
      ruleBasedScore = 50.0,
      randomForestScore = 50.0,
      xgboostScore = 50.0,
      factors = Seq("Country mismatch"),
      processingTimeMs = 50
    )
    
    fraudScore.riskLevel shouldBe "MEDIUM"
    fraudScore.recommendation shouldBe "VERIFY"
  }
  
  it should "classify as HIGH risk when score >= 70" in {
    val fraudScore = FraudScore(
      transactionId = "TXN123",
      userId = "USER456",
      ruleBasedScore = 90.0,
      randomForestScore = 85.0,
      xgboostScore = 95.0,
      factors = Seq("Very high amount", "First purchase", "Country mismatch"),
      processingTimeMs = 50
    )
    
    fraudScore.riskLevel shouldBe "HIGH"
    fraudScore.recommendation shouldBe "BLOCK"
  }
  
  it should "have confidence of 0.85" in {
    val fraudScore = FraudScore(
      transactionId = "TXN123",
      userId = "USER456",
      ruleBasedScore = 50.0,
      randomForestScore = 50.0,
      xgboostScore = 50.0,
      factors = Seq.empty,
      processingTimeMs = 50
    )
    
    fraudScore.confidence shouldBe 0.85
  }
}