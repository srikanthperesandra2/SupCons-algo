import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author Srikanth L Peresandra
 * Priority queu using max heap with
 * heapify done on every insert using
 * top to dowm apprach.
 * (max(left,right)).priority>parent.priority
 * swap(parent, maxIndex) and repeat for parent until
 * you reach top of the tree.
 **/

class Item<Integer,T> {
    Integer priority;
    T data;
    public Item(T data, Integer priority) {
        this.priority = priority;
        this.data = data;
    }
}

class Queue<T> {
    private List<Item<Integer, T>> queueItems;

    public Queue() {
        queueItems = new ArrayList<>();
    }

    private void  heapify(Integer currentItemIndex) {
        if(currentItemIndex==0) {
            return;
        }
        int parent = currentItemIndex%2==0?
                        (currentItemIndex/2)-1:
                            currentItemIndex/2;

        int maxIndex = max(2*parent+1,2*parent+2);

        if(queueItems.get(maxIndex).priority>queueItems.get(parent).priority) {
            swap(parent, maxIndex);
        }
        heapify(parent);
    }
    private void swap(Integer idx1, Integer idx2) {
        Item<Integer,T> temp=queueItems.get(idx1);
        queueItems.set(idx1, queueItems.get(idx2));
        queueItems.set(idx2, temp);
    }
    private Integer max(Integer left, Integer right) {
       if(left<queueItems.size() && right<queueItems.size()) {
           return queueItems.get(left).priority>=
                   queueItems.get(right).priority?left:right;
       }
       if( right>=queueItems.size()) {
           return left;
       }
       return right;
    }
    public void insert(T data, Integer priority) {
        queueItems.add(new Item<>(data, priority));
        heapify(queueItems.size()-1);
    }
    public List<Item<Integer, T>> getQueueItems () {
        return queueItems;
    }

}
public class PriorityQueue {

    public static void main(String[] args) {
        Queue<Integer> queue = new Queue<>();
        queue.insert(1,1);
        queue.insert(2,2);
        queue.insert(3,4);
        queue.insert(4,3);

        System.out.println(queue
                            .getQueueItems()
                            .stream()
                            .map(item->item.data)
                            .collect(Collectors.toList())
        );
    }
}
