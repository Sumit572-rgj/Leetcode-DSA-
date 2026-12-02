class Solution:
    def mySqrt(self, x: int) -> int:
        if x < 2:
            return x

        z = x
        while z * z > x:
            z = (z + x // z) // 2

        return z