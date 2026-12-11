package com.ubaya.nmp_esports.model

data class DetailTeam(
    var idTeam: Int,
    var teamName: String,
    var members: List<String>,
    var roles: List<String>
)
