/*
question , given trip of n people from a restarant from , to and an restarant id on what place they went to 
we need to find hub(where people meet at a time) and find the largest hub ad return the product of the 2 biggest order in that hub

input 
List<Integer> from
List<Integer> to
List<Integer> id

output is an Integer

sample input
from -[1,2,3,4,5]
to -[3,5,2,4,4]
id -[50,50,50,51,50]

sample output
20

explanation
50 : 1 -> 2 -> 3 -> 4 ->  5
51 : 4
*/
import java.util.*;

public class UberGraph {  
  public static void main(String[] args) {
    List<Integer> from = Arrays.asList(1, 2, 3, 4, 5);
    List<Integer> to   = Arrays.asList(3, 5, 2, 4, 4);
    List<Integer> id   = Arrays.asList(50, 50, 50, 51, 50);

    System.out.println(solveUber(from , to , id));
  }

  public static int solveUber(List<Integer> from , List<Integer> to , List<Integer> id) {
    int sol = 0;
    boolean[] visited = new boolean[from.size()];
    Arrays.fill(visited, false);
    ArrayList<Set<Integer>> hubs = new ArrayList<>();
    for(int i = 0 ; i < from.size() ; i++) {
      if(!visited[i]) {
        Set<Integer> set = new HashSet<>();
        traverse(set , from , to , i , id.get(i) , id , visited);
        hubs.add(set);
      }
    }

    Collections.sort(hubs , (a , b) -> a.size() - b.size());
    Set<Integer> hubSet = hubs.get(hubs.size() - 1);
    int[] solArray = hubSet.stream().mapToInt(Integer::intValue).toArray();
    Arrays.sort(solArray);
    sol = solArray[solArray.length-1] * solArray[solArray.length - 2];
    return sol;
  }

  public static void traverse(Set<Integer> cur , List<Integer> from , List<Integer> to , int ind , int id , List<Integer> idLookup , boolean[] visited) {
    if(ind >= from.size()) return;
    if(id == idLookup.get(ind)) {
      visited[ind] = true;
      cur.add(from.get(ind));
      cur.add(to.get(ind));
    }
    traverse(cur, from, to, ind+1, id, idLookup, visited);
  }
}
