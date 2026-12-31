package io.github.shijianjs.ktjs.duckdb.node

import io.github.shijianjs.ktjs.duckdb.node.vectors.DuckDBVector
import kotlin.js.JsAny

/** Upstream `type DuckDBScalarBindFunction`: runs once per bind, before execution. */
typealias DuckDBScalarBindFunction = (bindInfo: DuckDBScalarFunctionBindInfo) -> Unit

/** Upstream `type DuckDBScalarInitFunction`: runs once per query init. */
typealias DuckDBScalarInitFunction = (initInfo: DuckDBScalarFunctionInitInfo) -> Unit

/** Upstream `type DuckDBScalarMainFunction`: computes the output vector for one chunk. */
typealias DuckDBScalarMainFunction = (
    functionInfo: DuckDBScalarFunctionInfo,
    inputDataChunk: DuckDBDataChunk,
    outputVector: DuckDBVector,
) -> Unit

/** Upstream `interface DuckDBScalarFunctionOptions`: the `DuckDBScalarFunction.create` options object. */
external interface DuckDBScalarFunctionOptions {
    /** The SQL name of the function. */
    var name: String

    /** Optional bind callback. */
    var bindFunction: DuckDBScalarBindFunction?

    /** Optional init callback. */
    var initFunction: DuckDBScalarInitFunction?

    /** The main callback that writes each output chunk. */
    var mainFunction: DuckDBScalarMainFunction

    /** The return type. */
    var returnType: DuckDBType

    /** The positional parameter types. */
    var parameterTypes: Array<DuckDBType>?

    /** The type of trailing variadic arguments, if any. */
    var varArgsType: DuckDBType?

    /** Whether to enable DuckDB's special handling. */
    var specialHandling: Boolean?

    /** Whether the function is volatile (re-evaluated per row). */
    var volatile: Boolean?

    /** Extra info passed to the callbacks. */
    var extraInfo: JsAny?
}

/** Upstream `class DuckDBScalarFunction`: a user-defined scalar function. */
external interface DuckDBScalarFunction {
    /** Frees the function synchronously. */
    fun destroySync(): Unit

    /** Sets the SQL name. */
    fun setName(name: String): Unit

    /** Sets the bind callback. */
    fun setBindFunction(bindFunction: DuckDBScalarBindFunction): Unit

    /** Sets the init callback. */
    fun setInitFunction(initFunction: DuckDBScalarInitFunction): Unit

    /** Sets the main callback. */
    fun setMainFunction(mainFunction: DuckDBScalarMainFunction): Unit

    /** Sets the return type. */
    fun setReturnType(returnType: DuckDBType): Unit

    /** Appends one positional parameter type. */
    fun addParameter(parameterType: DuckDBType): Unit

    /** Sets the variadic parameter type. */
    fun setVarArgs(varArgsType: DuckDBType): Unit

    /** Enables DuckDB's special handling. */
    fun setSpecialHandling(): Unit

    /** Marks the function volatile. */
    fun setVolatile(): Unit

    /** Sets the extra info passed to the callbacks. */
    fun setExtraInfo(extraInfo: JsAny): Unit
}

/** The static side of upstream `class DuckDBScalarFunction`. */
external interface DuckDBScalarFunctionStatics {
    /** Creates a scalar function from its options. */
    fun create(options: DuckDBScalarFunctionOptions): DuckDBScalarFunction
}

/** Upstream `class DuckDBScalarFunctionInfo`: the per-invocation state of a scalar function. */
external interface DuckDBScalarFunctionInfo {
    /** The bind data set by the bind callback. */
    val bindData: JsAny?

    /** The bind data set by the bind callback. */
    fun getBindData(): JsAny?

    /** The extra info passed to `create`. */
    val extraInfo: JsAny?

    /** The extra info passed to `create`. */
    fun getExtraInfo(): JsAny?

    /** The state set by the init callback. */
    val state: JsAny?

    /** The state set by the init callback. */
    fun getState(): JsAny?

    /** Reports an error. */
    fun setError(error: String): Unit
}

/** Upstream `class DuckDBScalarFunctionBindInfo`: what the bind callback receives. */
external interface DuckDBScalarFunctionBindInfo {
    /** The client context of the connection running the query. */
    val clientContext: DuckDBClientContext

    /** The client context of the connection running the query. */
    fun getClientContext(): DuckDBClientContext

    /** The extra info passed to `create`. */
    val extraInfo: JsAny?

    /** The extra info passed to `create`. */
    fun getExtraInfo(): JsAny?

    /** Stores bind data for the main callback. */
    fun setBindData(bindData: JsAny): Unit

    /** Reports an error. */
    fun setError(error: String): Unit
}

/** Upstream `class DuckDBScalarFunctionInitInfo`: what the init callback receives. */
external interface DuckDBScalarFunctionInitInfo {
    /** The client context of the connection running the query. */
    val clientContext: DuckDBClientContext

    /** The client context of the connection running the query. */
    fun getClientContext(): DuckDBClientContext

    /** The extra info passed to `create`. */
    val extraInfo: JsAny?

    /** The extra info passed to `create`. */
    fun getExtraInfo(): JsAny?

    /** The bind data set by the bind callback. */
    val bindData: JsAny?

    /** The bind data set by the bind callback. */
    fun getBindData(): JsAny?

    /** Stores state for the main callback. */
    fun setState(state: JsAny): Unit

    /** Reports an error. */
    fun setError(error: String): Unit
}
