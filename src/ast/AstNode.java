package ast;

import java.util.ArrayList;
import java.util.List;

public abstract class AstNode {

    protected String nodeName;
    protected int lineNumber;

    protected List<AstNode> children;

    public AstNode(String nodeName, int lineNumber) {
        this.nodeName = nodeName;
        this.lineNumber = lineNumber;
        this.children = new ArrayList<>();
    }

    public void addChild(AstNode child) {
        if (child != null) {
            this.children.add(child);
        }
    }

    public List<AstNode> getChildren() {
        return children;
    }

    protected String getIndent(int level) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < level; i++) {
            sb.append("|-- ");
        }
        return sb.toString();
    }

    public void printTree(int level) {
        System.out.println(getIndent(level) + this.toString());

        for (AstNode child : children) {
            child.printTree(level + 1);
        }
    }

    @Override
    public abstract String toString();
}