package top.college.persons

import androidx.lifecycle.LiveData
import androidx.room.*

@Dao
interface UserDao {
    @Insert
    fun insert(user: User)

    @Query("SELECT * FROM table_users")
    fun getAll(): LiveData<List<User>>

    @Query("DELETE FROM table_users WHERE id = :id")
    fun delete(id:Int)
}