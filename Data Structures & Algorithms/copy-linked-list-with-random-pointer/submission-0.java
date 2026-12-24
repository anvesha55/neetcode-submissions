/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        HashMap<Node , Node> mpp=new HashMap<>();
        Node temp=head;
        while(temp!=null){
            Node v=new Node(temp.val);
            mpp.put(temp,v);
            temp=temp.next;
        }

        for(Map.Entry<Node,Node> entry :mpp.entrySet()){
            Node org=entry.getKey();
            Node copy=entry.getValue();
            Node origNext=org.next;
            Node origRandom=org.random;
            Node copyNext = mpp.get(origNext);
            Node copyRandom = mpp.get(origRandom);
            copy.next=copyNext;
            copy.random=copyRandom;

        }
        return mpp.get(head);
        
    }
}
