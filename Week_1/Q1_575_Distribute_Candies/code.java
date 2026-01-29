import java.util.HashSet;
class code {
    public int distributeCandies(int[] candyType) {
        int n = candyType.length;
        int e = 0;
        HashSet<Integer> set = new HashSet<>();

        for(int x:candyType){
            set.add(x);
        }

        for(int i=0;i<set.size();i++){
            if(e<n/2)
            e++;
        }

        return e;
    }
}