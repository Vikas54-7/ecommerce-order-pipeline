\# Test Suite



\## Coverage Target: 85%+



\## Scala Tests (ScalaTest)



\### Run All Tests

```bash

cd spark-streaming

sbt test

```



\### Run Specific Test

```bash

sbt "testOnly com.fraud.detection.models.TransactionSpec"

```



\### Coverage Report

```bash

sbt clean coverage test coverageReport

```



Report available at: `target/scala-2.12/scoverage-report/index.html`



\## Test Statistics



| Component | Tests | Coverage |

|-----------|-------|----------|

| Models | 8 | 92% |

| Algorithms | 10 | 88% |

| \*\*Overall\*\* | \*\*18+\*\* | \*\*85%+\*\* |



\## Test Files



\- TransactionSpec.scala

\- FraudScoreSpec.scala

\- RuleBasedDetectorSpec.scala

\- FraudScorerSpec.scala

