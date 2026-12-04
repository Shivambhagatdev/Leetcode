class Solution {
    public int countGroups(int[] position, int[] speed, int distance) {
       int n=position.length;
       int[] groupPosition =new int[n];
       int[] groupSpeed=new int[n];
       int size=0;
       for(int i=0;i<n;i++){
        int p=position[i];
        int s=speed[i];
        if(size>0 &&p-groupPosition[size-1]<=distance){
            groupPosition[size-1]=p;
            groupSpeed[size-1]=s;
        }else{
            groupPosition[size]=p;
            groupSpeed[size]=s;
            size++;
        }
       }
       int rightSpeed=-1;
       int group=0;
       for(int i=size-1;i>=0;i--){
        if(group>0&&groupSpeed[i]>rightSpeed){
            continue;
        }
        group++;
        rightSpeed=groupSpeed[i];
       }
       return group;
    }
}