# Last updated: 1/1/2027, 7:57:01 PM
class Solution(object):
    def numIslands(self, grid):
        """
        :type grid: List[List[str]]
        :rtype: int
        """
        n = len(grid)
        m = len(grid[0])

        def dfs(r,c):
            if r<0 or c<0 or r>=n or c>=m or grid[r][c] != '1':
                return

            grid[r][c] = '0'

            dfs(r+1,c)
            dfs(r-1,c)
            dfs(r,c+1)
            dfs(r,c-1)

        count = 0

        for i in range(n):
            for j in range(m):
                if grid[i][j] == '1':
                    count += 1
                    dfs(i,j)

        return count            



        