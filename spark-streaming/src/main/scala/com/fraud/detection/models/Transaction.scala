package com.fraud.detection.models

import java.sql.Timestamp

case class Transaction(
  transactionId: String,
  userId: String,
  amount: Double,
  paymentMethod: String
)
