package com.fraud.detection.models

import java.sql.Timestamp

case class FraudScore(
  transactionId: String,
  userId: String,
  fraudScore: Double,
  riskLevel: String,
  recommendation: String,
  timestamp: Timestamp
)
