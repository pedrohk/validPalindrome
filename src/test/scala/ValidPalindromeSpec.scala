import org.scalatest.flatspec.AnyFlatSpec
import org.scalatest.matchers.should.Matchers

class ValidPalindromeSpec extends AnyFlatSpec with Matchers {

  "ValidPalindrome.ValidPalindrome.isPalindrome" should "return true for simple palindromes" in {
    ValidPalindrome.ValidPalindrome.isPalindrome("A man, a plan, a canal: Panama") should be(true)
    ValidPalindrome.ValidPalindrome.isPalindrome("race a car") should be(false)

  }

  it should "return true for empty or blanks" in {
    ValidPalindrome.ValidPalindrome.isPalindrome("") should be(true)
    ValidPalindrome.ValidPalindrome.isPalindrome(" ") should be(true)
  }

  it should "handle numeric and alphanumeric" in {
    ValidPalindrome.ValidPalindrome.isPalindrome("0P") should be(false)
    ValidPalindrome.ValidPalindrome.isPalindrome("0 0") should be(true)
    ValidPalindrome.ValidPalindrome.isPalindrome("aba") should be(true)
  }

  it should "ignore punctuation and symbols" in {
    ValidPalindrome.ValidPalindrome.isPalindrome(".,") should be(true)
    ValidPalindrome.ValidPalindrome.isPalindrome("a.b,a") should be(true)
    ValidPalindrome.ValidPalindrome.isPalindrome("No 'x' in Nixon") should be(true)
  }
}
