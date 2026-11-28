class Solution {
    fun singleNumber(nums: IntArray): Int {
        val freq = HashMap<Int,Int>()
    for(num in nums){
        freq[num] = freq.getOrDefault(num,0) + 1
    }
    for((k,v) in freq){
        if(v == 1){
            return k
        }
    }
    return -1
    }
}