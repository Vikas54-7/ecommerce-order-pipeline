package com.fraud.detection.models

import org.scalatest.flatspec.AnyFlatSpec
import org.scalatest.matchers.should.Matchers
import java.sql.Timestamp

class TransactionSpec extends AnyFlatSpec with Matchers {
  
  "Transaction" should "create a valid transaction object" in {
    val transaction = Transaction(
      transactionId = "TXN123",
      userId = "USER456",
      amount = 299.99,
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
      averageTransactionAmount = 150.50
    )
    
    transaction.transactionId shouldBe "TXN123"
    transaction.userId shouldBe "USER456"
    transaction.amount shouldBe 299.99
  }
  
  it should "handle optional fields correctly" in {
    val transaction = Transaction(
      transactionId = "TXN123",
      userId = "USER456",
      amount = 100.0,
      currency = "USD",
      paymentMethod = "credit_card",
      merchantId = "MERCH789",
      deviceFingerprint = "device123",
      ipAddress = "192.168.1.1",
      timestamp = new Timestamp(System.currentTimeMillis()),
      billingCountry = "US",
      shippingCountry = "US",
      isFirstPurchase = true,
      accountAge = 30,
      previousTransactionCount = 0,
      averageTransactionAmount = 0.0,
      hourOfDay = Some(14),
      dayOfWeek = Some(3)
    )
    
    transaction.hourOfDay shouldBe Some(14)
    transaction.dayOfWeek shouldBe Some(3)
  }
}