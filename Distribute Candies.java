class Solution {
    public int typesOfCandies(int[] candyType){
        HashSet<Integer> result=new HashSet<>();
        for(int i=0;i<candyType.length;i++){
            result.add(candyType[i]);
        }
        return result.size();
    }
    public int distributeCandies(int[] candyType) {
      int length=candyType.length/2;
      int type=typesOfCandies(candyType);
      if(type>length){
        return length;
      }  
      return type;
    }
}
