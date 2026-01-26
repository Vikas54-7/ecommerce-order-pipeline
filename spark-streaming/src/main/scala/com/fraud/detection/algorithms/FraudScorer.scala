package com.fraud.detection.algorithms

import com.fraud.detection.models.{Transaction, FraudScore}
import java.sql.Timestamp

class FraudScorer extends Serializable {
  val detector = new RuleBasedDetector()
  def score(transaction: Transaction): FraudScore = {
    val ruleScore = detector.calculateScore(transaction)
    val riskLevel = if (ruleScore < 30) "LOW" else if (ruleScore < 70) "MEDIUM" else "HIGH"
    FraudScore(transaction.transactionId, transaction.userId, ruleScore, riskLevel, "APPROVE", new Timestamp(System.currentTimeMillis()))
  }
}
