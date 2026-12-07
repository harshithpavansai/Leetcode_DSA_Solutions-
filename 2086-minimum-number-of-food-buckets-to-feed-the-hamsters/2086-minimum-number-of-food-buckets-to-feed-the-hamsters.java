class Solution {
    public int minimumBuckets(String hamsters) {
        char h[] = hamsters.toCharArray();
        int cnt=0;
        int i=0;
        if(h.length==1 && h[0]=='.'){
            return 0;
        }
        if(h.length==1){
            return -1;
        }
        while(i<h.length){
            if(h[i]=='.'){
                i++;
                continue;
            }
            
            if(h[i]=='H'){
                if(i==0 && h[i+1]!='.'){
                    return -1;
                }
                if(i==h.length-1 && h[i-1]!='.'){
                return -1;
                }
                // if(i<h.length){
                    if(i==h.length-1){
                        cnt++;
                        break;
                    }
                    if(h[i+1]=='.'){
                        cnt++;
                        i+=3;
                    }
                    else if(h[i-1]=='.'){
                        cnt++;
                        i++;
                    }
                    else{
                        return -1;
                    }
                // }
            }
        }
        return cnt;
    }
}