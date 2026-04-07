

import java.util.HashMap;

/**
 * @author Srikant L Peresandra
 */

class Item<K, T> {
    T info;
    K key;
    public Item<K, T> next;

    public Item(K key, T info) {
        this.info = info;
        this.key = key;
    }

    @Override
    public String toString() {
        return "%s %d".formatted(key, info);
    }
}


class LinkedList<K, T> {

    Item<K, T> headItem;
    Item<K, T> tailItem;

    public void insert(Item<K, T> nodeItem) {
        nodeItem.next = null;
        if (headItem == null) {
            headItem = nodeItem;
            tailItem = nodeItem;
            return;
        }
        tailItem.next = nodeItem;
        tailItem = nodeItem;
    }

    public Item<K, T> deleteFirstNode() {
        if (headItem != null) {
            Item<K, T> headItemRef = headItem;
            headItem = headItemRef.next;
            headItemRef.next = null;
            return headItemRef;
        }
        return null;
    }

    public void moveNodeToLast(Item<K, T> contextNode) {
        Item<K, T> contextNodeCopy = newNode(contextNode.key, contextNode.info);

        if (contextNode != null && contextNode.next != null) {
            Item<K, T> nextNode = contextNode.next;
            contextNode.info = nextNode.info;
            contextNode.key=nextNode.key;
            contextNode.next = nextNode.next;
            nextNode.next = null;
            insert(contextNodeCopy);
        }
    }

    public Item<K, T> newNode(K key, T value) {
        Item<K, T> newPageItem = new Item<>(key, value);
        newPageItem.next = null;
        return newPageItem;
    }
}

class LRUHandler<T> {

    public static final int MAX_SIZE = 4;

    private HashMap<String, Item<String, T>> pagesMap = new HashMap<>();
    private LinkedList<String, T> list = new LinkedList<>();

    private boolean isHit(String key) {
        return pagesMap.containsKey(key);
    }

    public void handleItem(String key, T value) {

        if (isHit(key)) {
            list.moveNodeToLast(pagesMap.get(key));
            pagesMap.put(key, list.tailItem);
            System.out.println("Page hit moved item to last");
            return;
        }

        if (pagesMap.size() < MAX_SIZE) {
            handleNewPageInsert(key, value, false);
            System.out.println("Inserting to the pages new item");
            return;
        }
        // perform replacement of Least frequently used
        System.out.println("Replacing Least recently used item");
        handleNewPageInsert(key, value, true);
        

    }

    public HashMap<String, Item<String, T>> getPagesMap() {
        return pagesMap;
    }

    public LinkedList<String, T> getList() {
        return list;
    }

    public void setPagesMap(HashMap<String, Item<String, T>> pagesMap) {
        this.pagesMap = pagesMap;
    }

    public void setList(LinkedList<String, T> list) {
        this.list = list;
    }

    private void handleNewPageInsert(String key,
            T value,
            boolean deleteLeastRecentlyUsedItem) {

        Item<String, T> newPageItem = list.newNode(key, value);

        pagesMap.putIfAbsent(key, newPageItem);

        list.insert(newPageItem);

        if (deleteLeastRecentlyUsedItem) {
            Item<String, T> itemDeleted = list.deleteFirstNode();
            if (itemDeleted != null) {
                pagesMap.remove(itemDeleted.key);
            }
        }
    }

}

public class LRU {
    public static void main(String[] args) {
        LRUHandler<Integer> lruHandler = new LRUHandler<>();
        lruHandler.handleItem("k1", 1);
        lruHandler.handleItem("k2", 2);
        lruHandler.handleItem("k3", 3);
        lruHandler.handleItem("k4", 4);
        lruHandler.handleItem("k3", 3);
        lruHandler.handleItem("k1", 1);
        lruHandler.handleItem("k5", 5);
        System.out.println("Pages=" + lruHandler.getPagesMap());
        System.out.println("List=" + lruHandler.getList().headItem);

    }
}
