package io.github.shijianjs.ktjs.duckdb.node

import io.github.shijianjs.ktjs.duckdb.node.values.DuckDBValue
import kotlin.js.JsAny

/** Upstream `type DuckDBTableBindFunction`: runs once per bind, before the scan. */
typealias DuckDBTableBindFunction = (bindInfo: DuckDBTableFunctionBindInfo) -> Unit

/** Upstream `type DuckDBTableInitFunction`: runs per query (and per thread for local init). */
typealias DuckDBTableInitFunction = (initInfo: DuckDBTableFunctionInitInfo) -> Unit

/** Upstream `type DuckDBTableMainFunction`: produces one chunk of the scan per call. */
typealias DuckDBTableMainFunction = (
    functionInfo: DuckDBTableFunctionInfo,
    outputDataChunk: DuckDBDataChunk,
) -> Unit

/** Upstream `interface DuckDBTableFunctionOptions`: the `DuckDBTableFunction.create` options object. */
external interface DuckDBTableFunctionOptions {
    /** The SQL name of the function. */
    var name: String

    /** The bind callback. */
    var bindFunction: DuckDBTableBindFunction

    /** The init callback. */
    var initFunction: DuckDBTableInitFunction

    /** The optional per-thread local init callback. */
    var localInitFunction: DuckDBTableInitFunction?

    /** The main callback that fills each output chunk. */
    var mainFunction: DuckDBTableMainFunction

    /** The positional parameter types. */
    var parameterTypes: Array<DuckDBType>?

    /** The named parameter types, as a `Record<string, DuckDBType>` JS object. */
    var namedParameterTypes: JsAny?

    /** Whether the function supports projection pushdown. */
    var supportsProjectionPushdown: Boolean?

    /** Extra info passed to the callbacks. */
    var extraInfo: JsAny?
}

/** Upstream `class DuckDBTableFunction`: a user-defined table function. */
external interface DuckDBTableFunction {
    /** Frees the function synchronously. */
    fun destroySync(): Unit

    /** Sets the SQL name. */
    fun setName(name: String): Unit

    /** Sets the bind callback. */
    fun setBindFunction(bindFunction: DuckDBTableBindFunction): Unit

    /** Sets the init callback. */
    fun setInitFunction(initFunction: DuckDBTableInitFunction): Unit

    /** Sets the per-thread local init callback. */
    fun setLocalInitFunction(localInitFunction: DuckDBTableInitFunction): Unit

    /** Sets the main callback. */
    fun setMainFunction(mainFunction: DuckDBTableMainFunction): Unit

    /** Appends one positional parameter type. */
    fun addParameter(parameterType: DuckDBType): Unit

    /** Adds one named parameter. */
    fun addNamedParameter(name: String, parameterType: DuckDBType): Unit

    /** Enables or disables projection pushdown. */
    fun setSupportsProjectionPushdown(pushdown: Boolean): Unit

    /** Sets the extra info passed to the callbacks. */
    fun setExtraInfo(extraInfo: JsAny): Unit
}

/** The static side of upstream `class DuckDBTableFunction`. */
external interface DuckDBTableFunctionStatics {
    /** Creates a table function from its options. */
    fun create(options: DuckDBTableFunctionOptions): DuckDBTableFunction
}

/** Upstream `class DuckDBTableFunctionInfo`: the per-scan state of a table function. */
external interface DuckDBTableFunctionInfo {
    /** The extra info passed to `create`. */
    val extraInfo: JsAny?

    /** The extra info passed to `create`. */
    fun getExtraInfo(): JsAny?

    /** The bind data set by the bind callback. */
    val bindData: JsAny?

    /** The bind data set by the bind callback. */
    fun getBindData(): JsAny?

    /** The init data set by the init callback. */
    val initData: JsAny?

    /** The init data set by the init callback. */
    fun getInitData(): JsAny?

    /** The per-thread init data set by the local init callback. */
    val localInitData: JsAny?

    /** The per-thread init data set by the local init callback. */
    fun getLocalInitData(): JsAny?

    /** Reports an error. */
    fun setError(error: String): Unit
}

/** Upstream `class DuckDBTableFunctionBindInfo`: what the bind callback receives. */
external interface DuckDBTableFunctionBindInfo {
    /** The client context of the connection running the query. */
    val clientContext: DuckDBClientContext

    /** The client context of the connection running the query. */
    fun getClientContext(): DuckDBClientContext

    /** The extra info passed to `create`. */
    val extraInfo: JsAny?

    /** The extra info passed to `create`. */
    fun getExtraInfo(): JsAny?

    /** The number of positional arguments supplied. */
    val parameterCount: Double

    /** The number of positional arguments supplied. */
    fun getParameterCount(): Double

    /** The positional argument at `index`. */
    fun getParameter(index: Double): DuckDBValue

    /** The named argument with `name`, or `null`. */
    fun getNamedParameter(name: String): DuckDBValue?

    /** Adds a result column. */
    fun addResultColumn(name: String, type: DuckDBType): Unit

    /** Stores bind data for the init and main callbacks. */
    fun setBindData(bindData: JsAny): Unit

    /** Declares the estimated cardinality of the scan. */
    fun setCardinality(cardinality: Double, isExact: Boolean): Unit

    /** Reports an error. */
    fun setError(error: String): Unit
}

/** Upstream `class DuckDBTableFunctionInitInfo`: what the init callbacks receive. */
external interface DuckDBTableFunctionInitInfo {
    /** The extra info passed to `create`. */
    val extraInfo: JsAny?

    /** The extra info passed to `create`. */
    fun getExtraInfo(): JsAny?

    /** The bind data set by the bind callback. */
    val bindData: JsAny?

    /** The bind data set by the bind callback. */
    fun getBindData(): JsAny?

    /** The number of projected columns the scan was asked for. */
    val columnCount: Double

    /** The number of projected columns the scan was asked for. */
    fun getColumnCount(): Double

    /** The bound-column index of the projected column at `columnIndex`. */
    fun getColumnIndex(columnIndex: Double): Double

    /** Every projected column index, in order. */
    fun getColumnIndexes(): Array<Double>

    /** Stores init data for the main callback. */
    fun setInitData(initData: JsAny): Unit

    /** Limits the scan to `maxThreads` threads. */
    fun setMaxThreads(maxThreads: Double): Unit

    /** Reports an error. */
    fun setError(error: String): Unit
}
