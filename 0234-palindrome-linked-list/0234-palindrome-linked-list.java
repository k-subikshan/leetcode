class Solution {
    public boolean isPalindrome(ListNode head) {
        Stack<Integer> stack = new Stack<>();
        ListNode temp = head;

        // Push all values
        while (temp != null) {
            stack.push(temp.val);
            temp = temp.next;
        }

        // Compare with reverse
        while (head != null) {
            if (head.val != stack.pop()) {
                return false;
            }
            head = head.next;
        }

        return true;
    }
}