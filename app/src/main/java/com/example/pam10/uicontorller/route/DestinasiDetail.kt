package com.example.pam10.uicontorller.route

import com.example.pam10.R

object DestinasiDetail: DestinasiNavigasi {
    override val route = "detail_siswa"

    override val titleRes = R.string.detail_siswa

    const val itemIdArg = "idSiswa"

    val routeWithArgs = "$route/{$itemIdArg}"
}