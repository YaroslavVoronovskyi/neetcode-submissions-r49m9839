class Solution {
    public String simplifyPath(String path) {
        Stack<String> stack = new Stack<>();
        String[] paths = path.split("/");

        for (String item : paths) {
            if (item.equals("..")) {
                if (!stack.isEmpty()) {
                    stack.pop();
                } 
            } else if (!item.equals("") && !item.equals(".")) {
                stack.push(item);
            }
        }
        return "/" + String.join("/", stack);
    }
}