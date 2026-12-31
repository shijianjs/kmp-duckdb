package io.github.shijianjs.ktjs.duckdb.node

import io.github.shijianjs.ktjs.duckdb.node.values.blobValue
import io.github.shijianjs.ktjs.duckdb.node.values.dateValue
import io.github.shijianjs.ktjs.duckdb.node.values.decimalValue
import io.github.shijianjs.ktjs.duckdb.node.values.intervalValue
import io.github.shijianjs.ktjs.duckdb.node.values.jsBigInt
import io.github.shijianjs.ktjs.duckdb.node.values.listValue
import io.github.shijianjs.ktjs.duckdb.node.values.uuidValue
import kotlin.js.JsAny
import kotlin.js.Promise
import kotlin.js.unsafeCast
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

/** Covers the appender, data chunks, values, pending results and statement extraction. */
class NodeApiAdvancedTest {
    @Test
    fun appenderWritesRowsColumnByColumn() = run {
        DuckDBNodeApi.DuckDBInstance.create(":memory:").then { instance ->
            instance.connect().then { connection ->
                connection.run("CREATE TABLE t(i INTEGER, s VARCHAR)").then {
                    connection.createAppender("t").then { appender ->
                        appender.appendInteger(1.0)
                        appender.appendVarchar("a")
                        appender.endRow()
                        appender.appendInteger(2.0)
                        appender.appendVarchar("b")
                        appender.endRow()
                        appender.flushSync()
                        appender.closeSync()
                        connection.runAndReadAll("SELECT count(*) AS c, sum(i) AS s FROM t").then { reader ->
                            assertEquals("2", reader.value(0.0, 0.0).toString())
                            assertEquals("3", reader.value(1.0, 0.0).toString())
                            reader.closeSync()
                            connection.closeSync()
                            instance.closeSync()
                        }
                    }
                }
            }
        }.asDynamic()
    }

    @Test
    fun dataChunkReadsAndWritesColumnsAndVectors() = run {
        DuckDBNodeApi.DuckDBInstance.create(":memory:").then { instance ->
            instance.connect().then { connection ->
                connection.runAndReadAll("SELECT 1::INTEGER AS i, 'x' AS s").then { reader ->
                    val types = arrayOf(reader.columnType(0.0), reader.columnType(1.0))
                    val chunk = DuckDBNodeApi.DuckDBDataChunk.create(types, 2.0)
                    assertEquals(2.0, chunk.columnCount)
                    assertEquals(2.0, chunk.rowCount)

                    chunk.setColumnValues(0.0, arrayOf(10.0.toVal(), 20.0.toVal()))
                    chunk.setColumnValues(1.0, arrayOf("a".toVal(), "b".toVal()))

                    val vector = chunk.getColumnVector(0.0)
                    assertEquals(2.0, vector.itemCount)
                    assertEquals("10", vector.getItem(0.0).toString())
                    assertEquals("20", vector.getItem(1.0).toString())

                    val rows = chunk.getRows()
                    assertEquals(2, rows.size)
                    assertEquals("a", rows[0][1].toString())
                    assertEquals("b", rows[1][1].toString())

                    reader.closeSync()
                    connection.closeSync()
                    instance.closeSync()
                }
            }
        }.asDynamic()
    }

    @Test
    fun dataChunkWriterAppendsBufferedRowsToTheAppender() = run {
        DuckDBNodeApi.DuckDBInstance.create(":memory:").then { instance ->
            instance.connect().then { connection ->
                connection.run("CREATE TABLE w(i INTEGER, s VARCHAR)").then {
                    connection.createAppender("w").then { appender ->
                        val writer = DuckDBNodeApi.DuckDBDataChunkWriter.forAppender(appender)
                        writer.appendRow(arrayOf(1.0.toVal(), "x".toVal()))
                        writer.appendRow(arrayOf(2.0.toVal(), "y".toVal()))
                        writer.flush()
                        appender.flushSync()
                        appender.closeSync()
                        connection.runAndReadAll("SELECT count(*) AS c FROM w").then { reader ->
                            assertEquals("2", reader.value(0.0, 0.0).toString())
                            reader.closeSync()
                            connection.closeSync()
                            instance.closeSync()
                        }
                    }
                }
            }
        }.asDynamic()
    }

    @Test
    fun valueWrappersExposeTheirUpstreamShape() = run {
        assertEquals("2024-01-01", dateValue(19723.0).toString())
        assertEquals(0.0, DuckDBNodeApi.DuckDBDateValue.Epoch.days)
        assertEquals("0", DuckDBNodeApi.DuckDBTimestampValue.Epoch.micros.toString())

        val list = listValue(arrayOf(1.0.toVal(), 2.0.toVal()))
        assertEquals(2, list.items.size)
        assertEquals("1", list.items[0].toString())

        assertEquals("123.45", decimalValue(jsBigInt(12345.0), 5.0, 2.0).toString())
        assertEquals(3.0, blobValue("abc".toVal()).bytes.length.toDouble())
        assertTrue(uuidValue(jsBigInt("0")).toString().isNotEmpty())
        val interval = intervalValue(1.0, 2.0, jsBigInt(3.0))
        assertEquals(1.0, interval.months)
        assertEquals(2.0, interval.days)
        assertEquals("3", interval.micros.toString())
        assertEquals("1970-01-01", DuckDBNodeApi.DuckDBDateValue.Epoch.toString())
        assertEquals("11111111", DuckDBNodeApi.DuckDBBitValue.fromString("11111111", "1").toString())

        assertTrue(intervalValue(1.0, 2.0, jsBigInt(3.0)).toString().isNotEmpty())
        assertEquals(1, listValue(arrayOf(1.0.toVal())).items.size)
    }

    @Test
    fun pendingResultExtractedStatementsAndInstanceCacheWork() = run {
        DuckDBNodeApi.DuckDBInstanceCache.singleton.getOrCreateInstance(":memory:").then { instance ->
            instance.connect().then { connection ->
                connection.extractStatements("SELECT 1 AS a; SELECT 2 AS b").then { statements ->
                    assertEquals(2.0, statements.count)
                    statements.prepare(1.0).then { statement ->
                        statement.runAndReadAll().then { reader ->
                            assertEquals("2", reader.value(0.0, 0.0).toString())
                            reader.closeSync()
                            statement.destroySync()
                            connection.start("SELECT 42 AS answer").then { pending ->
                                pending.runAllTasks().then {
                                    pending.readAll().then { answer ->
                                        assertEquals("42", answer.value(0.0, 0.0).toString())
                                        answer.closeSync()
                                        pending.closeSync()
                                        connection.closeSync()
                                        instance.closeSync()
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }.asDynamic()
    }
}

private fun Any?.toVal(): JsAny = this.unsafeCast<JsAny>()

private fun Promise<*>.asDynamic(): JsAny = this as JsAny
