import java.util.Iterator;
public class Range {
    private final int start,stop,step;

          public Range(int start , int stop , int step){
            if(step==0) {
                throw new IllegalArgumentException("Enter number except zero");
            }
        this.start=start;
        this.stop=stop;
        this.step=step;
}
        public int getStart(){      return start;    }
        public int getStop(){       return stop;     }
        public int getStep(){       return step;     }
        //Calculating Length
        public int Length(){
            if(step>0){
                return Math.max(0 , (stop - start + step -1 )/step);
            }else if(step<0){
                return Math.max(0,(start - stop - step -1)/(-step));
            }else{
                throw new IllegalArgumentException("Step cannot be zero");
            }
        }
        //Method to get the value at any index
        public int get(int index){
        if(index<0 || index>=Length()){
            throw new ArrayIndexOutOfBoundsException("index value must be greater than zero and less than the original length");
        }
        return start + index * step;
    }
    @Override
    //To print sequence of range
    public String toString() {
        StringBuilder rangeList = new StringBuilder("[");

        for(int i=0; i<Length(); i++){
            rangeList.append(get(i));   // har index ka value string me add karo

            if(i < Length()-1){
                rangeList.append(","); // beech me comma lagao
            }
        }

        rangeList.append("]");        //range close

        return rangeList.toString()     //toString() ek special method hai jo StringBuilder ko normal String me convert karta hai
                + "---- Start:" + getStart()
                + " Stop:" + getStop()
                + " Step :" + getStep() + " ----";
    }




}
