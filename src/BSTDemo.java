// Name: Mavis Phaphol
// Class: CS3305/Section03
// Term: Spring 2025
// Instructor: Umama Tasnim
// Assignment: 6
import java.util.*;
class TreeNode{ //Implementing TreeNode class
    int key;
    TreeNode left;
    TreeNode right;
    TreeNode(int key){
        this.key=key;
        left=null;
        right=null;
    }
}
class BinarySearchTree { //Implementing BinarySearchTree class
    TreeNode root;

    void insert(int key) { //reference from YouTube video: https://youtu.be/M6lYob8STMI?si=fkeNer4ios03AShU
        TreeNode newValue = new TreeNode(key);
        TreeNode tempHolder;
        TreeNode parent;
        tempHolder = root; //this would hold the root
        parent=tempHolder;
        if (root == null) { //if there is no tree
            root = newValue; //key becomes root
        } else if (key < root.key) { //if new key is less than root's key (goes to left branch)
            //key is inserted to the left branch
            tempHolder = tempHolder.left; //stores left branch value
            if (tempHolder == null) { //if left branch is empty
                parent.left = newValue; //new key value is inserted to left branch of the parent
            }
            while (tempHolder != null) {//while the root is not empty, it traverses until it reaches the end
                parent=tempHolder;
                if(key == tempHolder.key){ //duplicates
                    return;
                }
                if (key < tempHolder.key) { //if the key is less than the tempHolder's current key
                    tempHolder = tempHolder.left; //moves to next left branch (if it is there)
                } else { //if the key is greater than the current left node
                    tempHolder = tempHolder.right; //it goes to the left node's right branch (right child)
                }
            } //after traversing through all the nodes

            //comparing key with the parent key
            if (key < parent.key) {
                parent.left = newValue;
            } else {
                parent.right = newValue;
            }
        }
        //repeat for the right side
        else if (key > root.key) { //if key is more than root
            //key is inserted to the right branch
            tempHolder = tempHolder.right; //stores right branch value
            if (tempHolder == null) { //if left branch is empty
                root.right = newValue; //new key value is inserted to left branch of the parent
            }
            while (tempHolder != null) {//while the root is not empty, it traverses until it reaches the end
                parent=tempHolder;
                if(key == tempHolder.key){ //duplicates
                    return;
                }
                else if (key > tempHolder.key) { //if the key is less than the tempHolder's current key
                    tempHolder = tempHolder.right; //moves to next right branch (if it is there)
                } else { //if the key is greater than the current left node
                    tempHolder = tempHolder.left; //it goes to the right node's left branch (left child)
                }
            } //after traversing through all the nodes

            //comparing key with the parent key
            if (key > parent.key) {
                parent.right = newValue;
            } else {
                parent.left = newValue;
            }
        }
    }

    boolean search(int key) { //reference from class slide
        TreeNode tempHolder;
        tempHolder = root;
        while (tempHolder != null) {//while the root is not empty, it continues into the tree until it reaches the end
            if (key == tempHolder.key) { //key was found
                return true;
            }
            else if(tempHolder.left==null && root.right==null){ //empty tree
                return false;
            }
            else if(key<tempHolder.key){ //if key is less than tree's current key
                tempHolder=tempHolder.left; //goes left
            }
            else{ //if key is greater than tree's current key
                tempHolder=tempHolder.right; //goes right
            }
        }
        return false; //if key is not found after going through the tree
    }

    void delete(int key) { //reference from https://youtu.be/UcOxGmj45AA?si=PkRtp4sq-Hs9uqmV
        TreeNode tempHolder=root;
        TreeNode parent=root;
        boolean isLeft = false;
        while(tempHolder!=null&&key!=tempHolder.key){
            parent=tempHolder;
            if(key<tempHolder.key){//if key is less than current key
                tempHolder=tempHolder.left; //go left
                isLeft=true;
            }
            else{//if key is greater than current key
                tempHolder=tempHolder.right; //go right
                isLeft=false;
            }
        }
        if(tempHolder==null){//if the value doesn't exist
            return;
        }
        else if(tempHolder.left==null&&tempHolder.right==null){ //leaf case
            if(tempHolder==root){ //if the root is the only node in the tree
                root=null; //set root to null to delete
            }
            else if (isLeft){ //delete left child
                parent.left=null;
            }
            else{ //delete right child
                parent.right=null;
            }
        }
        else if(tempHolder.right==null){ //no right branch but has a left branch
            if(tempHolder==root){
                root=tempHolder.left;//changes the root from og value to it's left child
            }
            else if(isLeft){
                parent.left=tempHolder.left;
            }
            else{
                parent.right=tempHolder.left;
            }
        }
        else if(tempHolder.left==null){ //no left branch but has a right branch
            if(tempHolder==root){
                root=tempHolder.right;//changes the root from og value to it's right child
            }
            else if(isLeft){ //repeat from elif statement above
                parent.left=tempHolder.right;
            }
            else{
                parent.right=tempHolder.left;
            }
        }
        else{ //deals with nodes having children
            TreeNode newParent=tempHolder;
            TreeNode newParentChild=tempHolder.right; //goes to right branch to find the smallest value
            while(newParentChild.left!=null){ //in process of finding smallest value
                newParent=newParentChild;
                newParentChild=newParentChild.left;
            }
            tempHolder.key=newParentChild.key;
            if(newParent==tempHolder){ //removes og values with new values
                newParent.right=newParentChild.right;
            }
            else{
                newParent.left=newParentChild.right;
            }
        }
    }

    void inOrderTraversal() {//LVR
        inOrderTraversal(root);
    }
    private void inOrderTraversal(TreeNode currentTree){ //reference: https://www.w3schools.com/dsa/dsa_algo_binarytrees_inorder.php#:~:text=In%2Dorder%20Traversal%20of%20Binary%20Trees&text=In%2Dorder%20Traversal%20does%20a,returns%20values%20in%20ascending%20order.
        if(currentTree==null){ //if tree is empty
            return;
        }
        inOrderTraversal(currentTree.left); //goes left (L)
        System.out.print(currentTree.key+" "); //visits (V)
        inOrderTraversal(currentTree.right); //then goes right (R)
    }

    int height() {
        return height(root);
    }
    private int height(TreeNode tree){ //reference from https://stackoverflow.com/questions/2597637/finding-height-in-binary-search-tree
        int count=0;
        if(tree==null){ //if tree does not exist
            return count;
        }
        int left=height(tree.left);
        int right=height(tree.right);
        return 1+Math.max(left,right);
    }
}
public class BSTDemo {
    public static void main(String[]args){
        BinarySearchTree BST=new BinarySearchTree();
        Scanner scanner=new Scanner(System.in);
        int[] values;
        int options=0;
        while(options!=6) {
            System.out.print("\n---BST---\n" +
                    "1. Insert Values\n" +
                    "2. Inorder Traversal\n"+
                    "3. Search for a Value\n" +
                    "4. Delete a Value\n" +
                    "5. Get height of BST\n" +
                    "6. Exit Program\n" +
                    "Select Options: ");
            options=scanner.nextInt();
            scanner.nextLine();
            if(options==1) { //insert values
                System.out.print("Enter values: ");
                String userInput = scanner.nextLine();
                String[] converting = userInput.split(" ");
                values = new int[converting.length];
                for (int i = 0; i < converting.length; i++) { //converting String to int
                    values[i] = Integer.parseInt(converting[i]); //inserting converted value into array
                }
                System.out.print("Inserted: ");
                for (int i = 0; i < values.length; i++) { //uses insert method to add user's input into BST
                    BST.insert(values[i]);
                    System.out.print(values[i] + " ");
                }
            }
            else if(options==2) { //Inorder Traversal
                System.out.print("\nInorder Traversal: ");
                BST.inOrderTraversal();
            }
            else if(options==3) { //Searches for a value
                System.out.print("What value are you looking for? ");
                int searchingValue = scanner.nextInt();
                boolean foundValue = BST.search(searchingValue);
                if (foundValue) {
                    System.out.println("Search " + searchingValue + ": Found");
                } else {
                    System.out.println("Search " + searchingValue + ": Not Found");
                }
            }
            else if(options==4){//delete value from tree
                System.out.print("What value do you want to delete? ");
                int deletingValue=scanner.nextInt();
                boolean check=BST.search(deletingValue); //check if they have to value
                if(check){
                    BST.delete(deletingValue);
                    System.out.println("Deleting "+deletingValue+"...");
                }
                else{
                    System.out.println("Value is not in BST");
                }
            }
            else if (options == 5) {//getting height
                System.out.println("Height of BST: "+BST.height());
            }
        }
        System.out.println("---Exiting Program---");
    }
}