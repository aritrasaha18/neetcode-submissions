class Solution:
    def twoSum(self, nums: List[int], target: int) -> List[int]:
        sumCount = {}
        for idx,val in enumerate(nums):
            diff = target-val
            if diff in sumCount:
                return [sumCount[diff],idx]
            sumCount[val] = idx