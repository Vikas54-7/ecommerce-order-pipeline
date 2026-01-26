package com.fraud.detection.algorithms

import com.fraud.detection.models.Transaction

class RuleBasedDetector extends Serializable {
  def calculateScore(transaction: Transaction): Double = {
    var score = 0.0
    if (transaction.amount > 1000.0) score += 30.0
    Math.min(score, 100.0)
  }
}
