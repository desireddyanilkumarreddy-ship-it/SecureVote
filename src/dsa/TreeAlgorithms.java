package dsa;

import model.Voter;

public class TreeAlgorithms {

    class AVLNode {
        Voter voter;
        AVLNode left;
        AVLNode right;
        int height;

        AVLNode(Voter voter) {
            this.voter = voter;
            this.height = 1;
        }
    }

    private AVLNode root;

    private int height(AVLNode node) {
        return (node == null) ? 0 : node.height;
    }

    private int getBalance(AVLNode node) {
        return (node == null) ? 0 :
                height(node.left) - height(node.right);
    }

    private AVLNode rightRotate(AVLNode y) {

        AVLNode x = y.left;
        AVLNode t2 = x.right;

        x.right = y;
        y.left = t2;

        y.height = Math.max(height(y.left),
                height(y.right)) + 1;

        x.height = Math.max(height(x.left),
                height(x.right)) + 1;

        return x;
    }

    private AVLNode leftRotate(AVLNode x) {

        AVLNode y = x.right;
        AVLNode t2 = y.left;

        y.left = x;
        x.right = t2;

        x.height = Math.max(height(x.left),
                height(x.right)) + 1;

        y.height = Math.max(height(y.left),
                height(y.right)) + 1;

        return y;
    }

    public void insert(Voter voter) {
        root = insertNode(root, voter);
    }

    private AVLNode insertNode(AVLNode node,
                               Voter voter) {

        if (node == null)
            return new AVLNode(voter);

        if (voter.getVoterId() < node.voter.getVoterId())
            node.left = insertNode(node.left, voter);

        else if (voter.getVoterId() >
                node.voter.getVoterId())
            node.right = insertNode(node.right, voter);

        else
            return node;

        node.height =
                1 + Math.max(height(node.left),
                        height(node.right));

        int balance = getBalance(node);

        if (balance > 1 &&
                voter.getVoterId()
                        < node.left.voter.getVoterId())
            return rightRotate(node);

        if (balance < -1 &&
                voter.getVoterId()
                        > node.right.voter.getVoterId())
            return leftRotate(node);

        if (balance > 1 &&
                voter.getVoterId()
                        > node.left.voter.getVoterId()) {

            node.left = leftRotate(node.left);
            return rightRotate(node);
        }

        if (balance < -1 &&
                voter.getVoterId()
                        < node.right.voter.getVoterId()) {

            node.right = rightRotate(node.right);
            return leftRotate(node);
        }

        return node;
    }

    public Voter search(int voterId) {

        AVLNode current = root;

        while (current != null) {

            if (voterId ==
                    current.voter.getVoterId()) {
                return current.voter;
            }

            if (voterId <
                    current.voter.getVoterId()) {
                current = current.left;
            } else {
                current = current.right;
            }
        }

        return null;
    }
}