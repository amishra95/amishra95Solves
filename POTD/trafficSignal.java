class Solution {
    public String trafficSignal(int timer) {
        
    StringBuilder sb = new StringBuilder();

    if(timer == 0){
      return  sb.append("Green").toString();
    }
    if(timer == 30){
        return sb.append("Orange").toString();
        
    }
   while((timer > 30) && (timer <= 90)) {
        return sb.append("Red").toString();
    }
    return sb.append("Invalid").toString();
        
    }
}
