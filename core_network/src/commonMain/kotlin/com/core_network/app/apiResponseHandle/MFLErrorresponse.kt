package com.core_network.app.apiResponseHandle

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class MFLErrorResponse(
    @SerialName("status")
    var statusCode: Int = 0,

    @SerialName("title")
    var title: String? = null,

    @SerialName("detail")
    var errorMessage: String? = null,

    @SerialName("error")
    var error: String? = null,

    @SerialName("path")
    var urlPath: String? = null
)