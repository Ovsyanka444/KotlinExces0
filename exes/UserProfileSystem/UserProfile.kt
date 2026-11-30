package exes.UserProfileSystem

data class UserProfile(private val email: String? = null, private val phone: String? = null, private val city: String? = null) {

    fun getInfo(): String = "Email: ${email?: "Empty"} | Phone: ${phone?: "Empty"}| City: ${city?: "Empty"}"
}