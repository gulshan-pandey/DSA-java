package DSA.linkedlist;
public class MergeLists {
    public static void main(String[] args) {
    }
}
/*
NOTES & INTUITION (GFG merge two sorted linked lists - collect + sort + rebuild):
- Dump all values of both lists into an ArrayList, Collections.sort it, then build
  a brand-new linked list from the sorted values (h keeps the head).
- Works but ignores that both lists are already sorted; creates new nodes instead
  of relinking existing ones. `p` and counting n, m are unused/redundant (l.size()).
- Edge: both lists empty -> l.get(0) throws; GFG guarantees non-empty input.
- Better: two-pointer merge with a dummy node -> O(n+m) time, O(1) extra space.
- This approach: Time O((n+m) log(n+m)), Space O(n+m).
*/
    // class LinkedList
    // {
    //     //Function to merge two sorted linked list.
    //     Node sortedMerge(Node head1, Node head2) {
    //      // This is a "method-only" submission. 
    //      // You only need to complete this method
    //        Node t1 =head1;
    //     Node t2 = head2;
    //     int n=0,m=0;
    //     List<Integer> l = new ArrayList<Integer>();
    //     while(t1!=null)
    //     {
    //         l.add(t1.data);
    //         n++;
    //         t1=t1.next;
    //     }
    //     while(t2!=null)
    //     {
    //         l.add(t2.data);
    //         m++;
    //         t2=t2.next;
    //     }
    //     Collections.sort(l);
    //     List<Integer> p = new ArrayList<Integer>();
    //     Node head =new Node(l.get(0));
    //     Node h = head;
    //     for(int i=1;i<m+n;i++)
    //     {
    //             Node k = new Node(l.get(i));
    //             k.next=null;
    //             head.next=k;
    //             head=head.next;
            
    //     }
    //     return h;
       
         
    //    } 
    // }
    