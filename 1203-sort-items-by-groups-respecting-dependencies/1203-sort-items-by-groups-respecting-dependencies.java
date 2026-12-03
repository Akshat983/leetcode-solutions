
class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        for(int i=0;i<n;i++){
            if(group[i]==-1) group[i]=m++;
        }
        List<List<Integer>> ig=new ArrayList<>(),gg=new ArrayList<>();
        for(int i=0;i<n;i++) ig.add(new ArrayList<>());
        for(int i=0;i<m;i++) gg.add(new ArrayList<>());
        int[] ii=new int[n],gi=new int[m];
        for(int i=0;i<n;i++){
            for(int x:beforeItems.get(i)){
                if(group[x]==group[i]){
                    ig.get(x).add(i); ii[i]++;
                }else{
                    gg.get(group[x]).add(group[i]); gi[group[i]]++;
                }
            }
        }
        Queue<Integer> q=new LinkedList<>();
        List<Integer> go=new ArrayList<>();
        for(int i=0;i<m;i++) if(gi[i]==0) q.offer(i);
        while(!q.isEmpty()){
            int x=q.poll(); go.add(x);
            for(int y:gg.get(x)){
                gi[y]--;
                if(gi[y]==0) q.offer(y);
            }
        }
        if(go.size()!=m) return new int[0];
        List<List<Integer>> a=new ArrayList<>();
        for(int i=0;i<m;i++) a.add(new ArrayList<>());
        for(int i=0;i<n;i++) a.get(group[i]).add(i);
        List<Integer> ans=new ArrayList<>();
        for(int g:go){
            q=new LinkedList<>();
            int c=0;
            for(int x:a.get(g)) if(ii[x]==0) q.offer(x);
            while(!q.isEmpty()){
                int x=q.poll(); ans.add(x); c++;
                for(int y:ig.get(x)){
                    ii[y]--;
                    if(ii[y]==0) q.offer(y);
                }
            }
            if(c!=a.get(g).size()) return new int[0];
        }
        int[] res=new int[n];
        for(int i=0;i<n;i++) res[i]=ans.get(i);
        return res;
    }
}
