class Solution:
    def sortedSquares(self, nums: list[int]) -> list[int]:
        n = len(nums)
        square = [0] * n
        left, right = 0, n - 1
        
        for i in range(n - 1, -1, -1):
            left_square = nums[left] * nums[left]
            right_square = nums[right] * nums[right]
            
            if left_square > right_square:
                square[i] = left_square
                left += 1
            else:
                square[i] = right_square
                right -= 1
                
        return square
