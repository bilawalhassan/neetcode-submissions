class Solution {
    public int shipWithinDays(int[] weights, int days) {

        int right = 0;

        for(int weight : weights)
            right += weight;

        int left = Arrays.stream(weights).max().getAsInt();  

        int leastWeight = Integer.MAX_VALUE;

        //Arrays.sort(weights); 

        while(left <= right){

            int currentShipmentCapacity = left + (right-left)/2; //8
            int tempCurrentShipmentCapacity = currentShipmentCapacity;

            int daysNeeded = 0;
            //int packagesWeight = 0;

            for(int i=0; i<weights.length; i++){

               // packagesWeight += weights[i];

                if(tempCurrentShipmentCapacity >= weights[i]){
                    tempCurrentShipmentCapacity -= weights[i];

                    if(tempCurrentShipmentCapacity == 0 || i == (weights.length -1)){
                      daysNeeded++;
                      tempCurrentShipmentCapacity = currentShipmentCapacity;
                      //packagesWeight = 0;
                    }
                }
                else{
                        daysNeeded++;
                       // packagesWeight = 0;
                        tempCurrentShipmentCapacity = currentShipmentCapacity;
                        i--;

                }
          
            }

             if(daysNeeded<=days){
                    leastWeight = Math.min(leastWeight,currentShipmentCapacity );
                    right = currentShipmentCapacity-1;
                }
                else{
                    left = currentShipmentCapacity +1;
                }

      

        }
          return leastWeight;
    }
}