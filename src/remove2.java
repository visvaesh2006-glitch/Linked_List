public class remove2 {

    static void main(String[] args) {

        int[] nums= {2};
        System.out.println(removeDuplicates(nums));
    }

    public static int removeDuplicates(int[] nums) {

       int count = 1;
       int start = 0;
       int end = start + 1;
       int copy = 0;
       int cpycnt = 0;


       while(end < nums.length){

           if(nums[start] == nums[end]){
               copy = nums[end];
               cpycnt+=1;
               end+=1;
           }

           else if(cpycnt>0 && nums[end] > copy){
               // copy update
               copy = nums[end];
               //swap
               int temp = nums[start+1];
               nums[start+1] = nums[end];
               nums[end] = temp;

               start+=1;
               count+=1;
               end+=1;
           }

           else{
               start+=1;
               count+=1;
               end+=1;
           }
       }
       return count;
    }

}
