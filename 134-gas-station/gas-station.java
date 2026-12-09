class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int tg=0; //totalGas
        int c=0; //totalCost
        int b=0; //currentTank
        int idx=0; //startIndex
        for (int i=0;i<gas.length;i++){
            tg+=gas[i];
            c+=cost[i];
            b+=gas[i]-cost[i];
            if(b<0){
                idx=i+1;
                b=0;
            }
        }
        return tg<c?-1:idx;
    }
}