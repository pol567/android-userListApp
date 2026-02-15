package com.example.userListApp.data.mapper

import com.example.userListApp.data.model.UserDto
import com.example.userListApp.domain.User

fun UserDto.toDomain(): User {
    return User(
        id = login.uuid,
        firstName = name.first,
        lastName = name.last,
        birthDate = dob.date,
        email = email,
        phone = phone
    )
}