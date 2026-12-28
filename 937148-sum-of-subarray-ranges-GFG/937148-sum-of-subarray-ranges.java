class Solution {
  public int subarrayRanges(int[] arr) {
    int n = arr.length;
    long sumMax = 0;
    long sumMin = 0;

    Stack<Integer> st = new Stack<>();

    for (int i = 0; i <= n; i++) {
      while (!st.isEmpty() && (i == n || arr[st.peek()] < arr[i])) {
        int mid = st.pop();
        int left = st.isEmpty() ? -1 : st.peek();
        int right = i;

        sumMax += (long)arr[mid] * (mid - left) * (right - mid);
      }
      st.push(i);
    }

    st.clear();

    for (int i = 0; i <= n; i++) {
      while (!st.isEmpty() && (i == n || arr[st.peek()] > arr[i])) {
        int mid = st.pop();
        int left = st.isEmpty() ? -1 : st.peek();
        int right = i;

        sumMin += (long)arr[mid] * (mid - left) * (right - mid);
      }
      st.push(i);
    }

    return (int)(sumMax - sumMin);
  }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna