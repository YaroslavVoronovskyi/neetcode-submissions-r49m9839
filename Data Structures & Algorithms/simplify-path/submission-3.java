class Solution {
    public String simplifyPath(String path) {
        Stack<String> stack = new Stack<>();
        StringBuilder builder = new StringBuilder();

        for (char character : (path + "/").toCharArray()) {
            if (character == '/') {
                if (builder.toString().equals("..")) {
                    if (!stack.isEmpty()) {
                        stack.pop();
                    }
                } else if (!builder.toString().equals("") && !builder.toString().equals(".")) {
                    stack.push(builder.toString());
                }
                builder.setLength(0);
            } else {
                builder.append(character);
            }
        }
        return "/" + String.join("/", stack);
    }
}