package ValidPalindrome

object ValidPalindrome {
  def isPalindrome(s: String): Boolean = {
    var i = 0
    var j = s.length - 1

    while (i < j) {
      while (i < j && !s.charAt(i).isLetterOrDigit) i += 1
      while (i < j && !s.charAt(j).isLetterOrDigit) j -= 1

      if (i < j && s.charAt(i).toLower != s.charAt(j).toLower) return false

      i += 1
      j -= 1
    }

    true
  }
}

