class Solution {
    public int minimumBuckets(String hamsters) {
        char[] ham = hamsters.toCharArray();
        int n = ham.length;

        int i = 0;
        int count = 0;
        while(i < n)
        {
            if(ham[i] == 'H')
            {
                if(i < n-1 && ham[i+1] == '.') // right side
                {
                    count++;
                    i += 3;
                }

                else if(i > 0 && ham[i-1] == '.') // left side
                {
                    count++;
                    i += 1;
                }

                else return -1;
            }

            else i++;
        }

        return count;
    }
}