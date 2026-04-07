import java.util.*;

/**
 * @author Srikanth L Peresandra
 *
 * BFS/DFS on Acyclic connected graph
 * with m-ary children.
 *
 * For production ready code use getters Setters
 * and modularise the code.
 **/

class QueueItem<T> {
    T data;
    QueueItem<T> next;
    public QueueItem(T data, QueueItem<T> next) {
        this.data = data;
        this.next = next;
    }
}
abstract class BaseStructure<T>{
    protected QueueItem<T> plist;

    public QueueItem<T> delete() {
        QueueItem<T> p=plist;
        if(p!=null) {
            plist=p.next;
        }
        return p;
    }

    protected QueueItem<T> top() {
        return plist;
    }

    protected boolean isEmpty() {
        return plist==null;
    }
    protected  void display() {
        for(QueueItem<T> p = plist;p!=null;p=p.next){
            System.out.print(((Node<T>)p.data).info+"->");
        }
        System.out.println("");
    }

    protected abstract void add(T add);
}

class Stack<T> extends BaseStructure<T>{

    public void add(T data) {
        if( plist == null) {
            plist = new QueueItem<>(data, null);
            return;
        }
        QueueItem<T> temp = new QueueItem<>(data, null);
        temp.next = plist;
        plist=temp;
    }
}
class FifoQueue<T> extends BaseStructure<T>{

    public void add(T data) {
        if(plist == null) {
            plist = new QueueItem<>(data, null);
            return;
        }

        QueueItem<T> p;

        for(p=plist;p.next!=null;p=p.next);

        p.next = new QueueItem<>(data,null);
    }
}
class Node<T> {

    T info;
    List<Node<T>> neighbours;

    public Node(T info, List<Node<T>> neighbours) {
        this.info = info;
        this.neighbours = neighbours;
    }
    public T getInfo() {
        return info;
    }

    public void setInfo(T info) {
        this.info = info;
    }

    public List<Node<T>> getNeighbours() {
        return neighbours;
    }

    public void setNeighbours(List<Node<T>> neighbours) {
        this.neighbours = neighbours;
    }
}

class Graph<T> {
    Node<T> root;

    public void addNode(T info, T adjacentNodeInfo) {
        if (root == null) {
            root = new Node<>(info, new ArrayList<>());
            return;
        }
        FifoQueue<Node<T>> queue = new FifoQueue<>();
        queue.add(root);
        boolean terminateLoop = false;
        while (!terminateLoop|| !queue.isEmpty()) {
            QueueItem<Node<T>> currentQNodeInContext = queue.top();
            Node<T> currentNodeInContext = currentQNodeInContext.data;
            if(currentNodeInContext.getInfo().equals(adjacentNodeInfo)) {
                currentNodeInContext.getNeighbours().add(new Node<>(info, new ArrayList<>()));
                terminateLoop = true;
            }else {
                for (Node<T> neighbour : currentNodeInContext.getNeighbours()) {
                    queue.add(neighbour);
                }
            }
            queue.delete();
        }
    }

    public List<T> traverseBFS() {
        List<T> graphData = new ArrayList<>();
        BaseStructure<Node<T>> queue = new FifoQueue<>();
        queue.add(root);
        while (!queue.isEmpty()) {
            Node<T> currentNodeInContext = queue.top().data;
            graphData.add(currentNodeInContext.info);
            for (Node<T> neighbour : currentNodeInContext.getNeighbours()) {
                queue.add(neighbour);
            }
            queue.delete();
        }
        return graphData;
    }
       public List<T> traverseDFS() {
        HashMap<T,Boolean> visited = new HashMap<>();
        List<T> graphData = new ArrayList<>();
        traverseDFSInternal(root, graphData,visited);
        return graphData;
    }

    private void traverseDFSInternal(Node<T> currentNode, List<T> result, HashMap<T,Boolean> visited) {
        BaseStructure<Node<T>> stack = new Stack<>();
        stack.add(currentNode);
        visited.put(currentNode.info, false);
        while (!stack.isEmpty()) {
            Node<T> currentNodeInContext = stack.top().data;
            if(!visited.get(currentNodeInContext.info) && currentNodeInContext.neighbours.size()==0) {
                visited.put(currentNodeInContext.info, true);
                result.add(currentNode.getInfo());
            }else{
                for(Node<T> neighbour: currentNodeInContext.neighbours){
                    traverseDFSInternal(neighbour, result, visited);
                }
            }
            stack.delete();
        }
     if(isAllNeighboursVisited(currentNode,visited)){
            visited.put(currentNode.info, true);
            result.add(currentNode.getInfo());
        }
    }

    private boolean isAllNeighboursVisited(Node<T> node, HashMap<T, Boolean> visited) {
        if(node.neighbours.size()==0) {
            return false;
        }
        boolean result = true;
        for(Node<T> neighbour: node.neighbours) {
            result = result && (visited.containsKey(neighbour.info) && visited.get(neighbour.info));
        }
        return  result;
    }

}
public class GraphTraversal {

    public static void main(String args[]) {
        Graph<Integer> graph = new Graph<>();
        graph.addNode(0, null);
        graph.addNode(2, 0);
        graph.addNode(3,0);
        graph.addNode(1, 0);
        graph.addNode(4, 2);
        graph.addNode(5, 4);
         graph.addNode(6, 5);
         graph.addNode(7, 5);

        System.out.println(graph.traverseBFS());

        Graph<Integer> graph2 = new Graph<>();
        graph2.addNode(0, null);
        graph2.addNode(2, 0);
        graph2.addNode(3,0);
        graph2.addNode(1, 0);
        graph2.addNode(4, 2);
        graph2.addNode(5, 4);
         graph2.addNode(6, 5);
         graph2.addNode(7, 5);
        System.out.println(graph2.traverseDFS());
    }
}
