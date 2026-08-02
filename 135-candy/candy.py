class Solution:
    def candy(self, ratings: List[int]) -> int:
        a ={}
        b= {}
        r = sorted(range(len(ratings)), key=lambda i: ratings[i])
        for i in range(len(ratings)):
            p=1
            c = r[i]
            if(a.get(c-1) is not None):
                if(b[c-1]<ratings[c]):
                    p=a[c-1]+1
            if(a.get(c+1) is not None):
                if(p < a[c+1]+1):
                    if(b[c+1]<ratings[c]):
                        p=a[c+1]+1
            a[c]=p
            b[c]=ratings[c]
            ratings[c]=inf
        return sum(a.values())