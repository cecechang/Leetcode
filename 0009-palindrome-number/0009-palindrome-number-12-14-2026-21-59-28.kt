class Solution {
    fun isPalindrome(x: Int): Boolean = x.toString().isPalindrome()
}

fun String.isPalindrome(): Boolean {
    return this == this.reversed() 
}