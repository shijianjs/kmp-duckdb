package io.github.shijianjs.ktjs.duckdb.node

import io.github.shijianjs.ktjs.duckdb.node.vectors.DuckDBVector
import io.github.shijianjs.ktjs.duckdb.node.values.DuckDBValue
import kotlin.js.JsAny

/**
 * Upstream `class DuckDBDataChunk`: a fixed-size batch of rows, column by column.
 *
 * Converters (`DuckDBValueConverter` / `ToDuckDBValueConverter`) are intentionally not wrapped
 * (see `docs/development/node-api-coverage.md`); the `convert*` methods take the raw converter
 * object as [JsAny].
 */
external interface DuckDBDataChunk {
    /** The number of columns. */
    val columnCount: Double

    /** The number of rows; assignable to size a new chunk before writing. */
    var rowCount: Double

    /** Clears the chunk back to zero rows. */
    fun reset(): Unit

    /** The vector of the column at `columnIndex`. */
    fun getColumnVector(columnIndex: Double): DuckDBVector

    /** Calls `visitValue` for every row of a column. */
    fun visitColumnValues(
        columnIndex: Double,
        visitValue: (DuckDBValue?, Double, Double, DuckDBType) -> Unit,
    )

    /** Appends values to a column. */
    fun appendColumnValues(columnIndex: Double, values: Array<DuckDBValue?>)

    /** Every value of a column. */
    fun getColumnValues(columnIndex: Double): Array<DuckDBValue?>

    /** Converts every value of a column with `converter`. */
    fun convertColumnValues(columnIndex: Double, converter: JsAny): Array<DuckDBValue?>

    /** Replaces the values of a column. */
    fun setColumnValues(columnIndex: Double, values: Array<DuckDBValue?>)

    /** Replaces the values of a column, converting each on the way in. */
    fun setColumnValuesConverted(columnIndex: Double, values: Array<JsAny?>, converter: JsAny)

    /** Calls `visitColumn` for every column. */
    fun visitColumns(visitColumn: (Array<DuckDBValue?>, Double, DuckDBType) -> Unit)

    /** Appends values to `columns` for every column. */
    fun appendToColumns(columns: Array<JsAny?>)

    /** Every column as an array of values. */
    fun getColumns(): Array<Array<DuckDBValue?>>

    /** Converts every column with `converter`. */
    fun convertColumns(converter: JsAny): Array<Array<DuckDBValue?>>

    /** Replaces every column. */
    fun setColumns(columns: Array<Array<DuckDBValue?>>)

    /** Replaces every column, converting each value on the way in. */
    fun setColumnsConverted(columns: Array<JsAny?>, converter: JsAny)

    /** Appends column values into a column-name-keyed object. */
    fun appendToColumnsObject(columnNames: Array<String>, columnsObject: JsAny)

    /** Every column as a column-name-keyed object. */
    fun getColumnsObject(columnNames: Array<String>): JsAny

    /** Calls `visitValue` for every value in column-major order. */
    fun visitColumnMajor(visitValue: (DuckDBValue?, Double, Double, DuckDBType) -> Unit)

    /** Calls `visitValue` for every value of `rowIndex`. */
    fun visitRowValues(
        rowIndex: Double,
        visitValue: (DuckDBValue?, Double, Double, DuckDBType) -> Unit,
    )

    /** Appends values to the row at `rowIndex`. */
    fun appendRowValues(rowIndex: Double, values: Array<DuckDBValue?>)

    /** The values of the row at `rowIndex`. */
    fun getRowValues(rowIndex: Double): Array<DuckDBValue?>

    /** Converts the values of the row at `rowIndex` with `converter`. */
    fun convertRowValues(rowIndex: Double, converter: JsAny): Array<DuckDBValue?>

    /** Calls `visitRow` for every row. */
    fun visitRows(visitRow: (Array<DuckDBValue?>, Double) -> Unit)

    /** Appends rows to a row list. */
    fun appendToRows(rows: Array<Array<DuckDBValue?>>)

    /** Every row. */
    fun getRows(): Array<Array<DuckDBValue?>>

    /** Converts every row with `converter`. */
    fun convertRows(converter: JsAny): Array<Array<DuckDBValue?>>

    /** Replaces every row. */
    fun setRows(rows: Array<Array<DuckDBValue?>>)

    /** Replaces every row, converting each value on the way in. */
    fun setRowsConverted(rows: Array<JsAny?>, converter: JsAny)

    /** Appends row objects into `rowObjects`. */
    fun appendToRowObjects(columnNames: Array<String>, rowObjects: Array<JsAny>)

    /** Every row as an object keyed by column name. */
    fun getRowObjects(columnNames: Array<String>): Array<JsAny>

    /** Calls `visitValue` for every value in row-major order. */
    fun visitRowMajor(visitValue: (DuckDBValue?, Double, Double, DuckDBType) -> Unit)
}

/** The static side of upstream `class DuckDBDataChunk`. */
external interface DuckDBDataChunkStatics {
    /** Creates a chunk for `types`, optionally with `rowCount` rows reserved. */
    fun create(types: Array<DuckDBType>, rowCount: Double?): DuckDBDataChunk
}
