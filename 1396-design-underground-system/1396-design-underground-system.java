class pair {
    String strtStation;
    String endStation;
    int time;

    pair(String strtStation, String endStation) {
        this.strtStation = strtStation;
        this.endStation = endStation;
    }

    pair(String strtStation, int time) {
        this.strtStation = strtStation;
        this.time = time;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        pair p = (pair) o;
        return Objects.equals(strtStation, p.strtStation)
            && Objects.equals(endStation, p.endStation);
    }

    @Override
    public int hashCode() {
        return Objects.hash(strtStation, endStation);
    }
}
class UndergroundSystem {
    HashMap<Integer,pair> strtDetails;
    HashMap<pair,List> travellingTime;
    public UndergroundSystem() {
        strtDetails=new HashMap<>();
        travellingTime=new HashMap<>();
    }
    public void checkIn(int id, String stationName, int t) {
        strtDetails.put(id,new pair(stationName,t));
    }
    
    public void checkOut(int id, String stationName, int t) {
        pair strt=strtDetails.remove(id);
        String strtStation=strt.strtStation;
        int totalTime=t-strt.time;
        pair details=new pair(strtStation,stationName);
        if(travellingTime.containsKey(details)){
            List<Integer> arr=travellingTime.get(details);
            arr.add(totalTime);
            travellingTime.put(details,arr);
        }
        else{
           List<Integer> arr=new ArrayList<>();
           arr.add(totalTime);
           travellingTime.put(details,arr);
        }
    }
    public double getAverageTime(String startStation, String endStation) {
        List<Integer> details=travellingTime.get(new pair(startStation,endStation));
        int totalTime=0;
        for(int el:details) totalTime+=el;
        return (double)totalTime/details.size();
    }
}

/**
 * Your UndergroundSystem object will be instantiated and called as such:
 * UndergroundSystem obj = new UndergroundSystem();
 * obj.checkIn(id,stationName,t);
 * obj.checkOut(id,stationName,t);
 * double param_3 = obj.getAverageTime(startStation,endStation);
 */