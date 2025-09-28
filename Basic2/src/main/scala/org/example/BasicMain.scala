package org.example

import com.databricks.connect.DatabricksSession
import org.apache.spark.sql.SparkSession

object BasicMain {
  def main(args: Array[String]): Unit = {
    val spark = DatabricksSession.builder().getOrCreate()
    println("Table to display : " + args(0))
    val df = spark.read.table(args(0))
    df.limit(5).show()
  }
}
