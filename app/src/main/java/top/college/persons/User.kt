package top.college.persons

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "table_users")
class User {
    @PrimaryKey(autoGenerate = true)
    var id: Int = 0
    var name: String? = null
    var age: Int? = null

    constructor() {}

    constructor(id: Int, name: String, age: Int) {
        this.id = id
        this.name = name
        this.age = age
    }
    constructor(name: String, age: Int) {
        this.name = name
        this.age = age
    }
}
