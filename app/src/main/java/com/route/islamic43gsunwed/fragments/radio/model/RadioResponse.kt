package com.route.islamic43gsunwed.fragments.radio.model

import com.google.gson.annotations.SerializedName

data class RadioResponse(
    @SerializedName("radios") val radios: List<RadioDM>
)