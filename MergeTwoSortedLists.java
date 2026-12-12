// LEETCODE 21: Merge Two Sorted Lists

//LOGIC:
//1. Create a dummy node to act as the starting point of the merged linked list.
//2. Create a current pointer pointing to the dummy node.
//3. Compare the values of the current nodes of list1 and list2.
//4. If list1 has the smaller value (or equal), attach that node to current and move list1 forward.
//5. Otherwise, attach the node from list2 and move list2 forward.
//6. Move the current pointer to the newly attached node.
//7. Repeat steps 3–6 until either list becomes empty.
//8. Attach all remaining nodes from the non-empty list.
//9. Return dummy.next as the head of the merged sorted list.

//Approach:Two Pointer Approach with Dummy Node.

//TIME COMPLEXITY : O(n+m) where n and m are the lengths of the two lists.
//SPACE COMPLEXITY :O(1) since we are using a constant amount of space for the dummy node and current pointer.

//Important point to remember: Compare → Attach smaller node → Move pointer → Repeat.

//CODE:

class Solution {
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode dummy = new ListNode(-1);
        ListNode current = dummy;
        while (list1 != null && list2 != null) {
            if (list1.val <= list2.val) {
                current.next = list1;
                list1 = list1.next;
            } 
            else {
                current.next = list2;
                list2 = list2.next;
            }
            current = current.next;
        }
        if (list1 != null) {
            current.next = list1;
        } 
        else {
            current.next = list2;
        }
        return dummy.next;
    }
}
