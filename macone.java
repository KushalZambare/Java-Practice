class macone{
    public int findmax(int[] arr){
        int count = 0;
        int max = 0;
        for(int i = 0; i < arr.length; i++){
            if(arr[i] ==1){
                count++;
                if(count > max){
                    max = count;
                }
            }
            else{
                count = 0;
            }          

        }
        return max;
    }
    public static void main(String[] args){
        macone m = new macone();
        int[] arr = {1,0,0,1,1,1,1,1};
        System.out.println(m.findmax(arr));
    }
}