def towerOfHanoi(n, s,h,d):
    if n == 1 :
        print(f"transfer disk {n} from {s} to {d}")
        return
    towerOfHanoi(n-1,s,d,h)
    print(f"transfer disk {n} from {s} to {d}")
    towerOfHanoi(n-1,h,s,d)

def execute():
    n=3
    towerOfHanoi(n,"S","H","D")

execute()