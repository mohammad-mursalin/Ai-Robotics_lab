from itertools import permutations

def tsp(graph):
    n = len(graph)
    best_cost, best_path = float('inf'), None
    
    for perm in permutations(range(1, n)):  # try all paths starting from 0
        path = (0,) + perm + (0,)  # start and end at node 0
        cost = sum(graph[path[i]][path[i+1]] for i in range(n))
        if cost < best_cost:
            best_cost, best_path = cost, path
    return best_path, best_cost

# Example graph (4 cities with distances)
graph = [
    [0, 10, 15, 20],
    [10, 0, 35, 25],
    [15, 35, 0, 30],
    [20, 25, 30, 0]
]

path, cost = tsp(graph)
print("Optimal Path:", [p+1 for p in path])  # +1 to make it 1-indexed
print("Minimum Cost:", cost)
for i in range(len(path)-1):
    print(f"From city {path[i]+1} to city {path[i+1]+1} with cost {graph[path[i]][path[i+1]]}")
