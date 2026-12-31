public static int removeDuplicates[int[] num,int k]{
        int k = 1;
        for(int j=1;j<nums.lenght;j++){
            if(nums[j] != nums[j-1]){
                nums[k] = nums[j];
                k = k+1;
        }
        }
        return k;
        public static void main(String[] args){
            int[] input = {0,0,1,1,1,2,2,3,3,3};
            int count = 1;
            result[] = removeDuplicates[input,count];
            for(int i=0;i<=result.length;i++){
                System.put.println(result[i]);
            }
        }
        }