package csfit;

public class MyBST {
    public MyNode root;
    public MyBST(){
        root = null;
    }
    //insert new node into the BST
    public void insertNode(int value){
        root = _insertNodeUsingLoop(root, value);
    }
    private MyNode _insertNode(MyNode root, int value){
        if(root==null){
            return new MyNode(value);
        }
        //cay da ton tai node root
        if(value<root.value){
            //chen node moi vao cay con ben trai
            root.left = _insertNode(root.left,value);
        }
        if(value>root.value){
            root.right = _insertNode(root.right,value);
        }
    return root;
    }
    //insert a newnode into the root of the tree
    private MyNode _insertNodeUsingLoop(MyNode root, int value){
        MyNode newNode = new MyNode(value);
        if(root==null){
            return newNode;
        }else{
            MyNode temp = root;
            while(true) {
                if (value < temp.value) {
                    if (temp.left == null) {
                        temp.left = newNode;
                        break;
                    } else {
                        temp = temp.left;
                    }
                } else {
                    if (temp.right == null) {
                        temp.right = newNode;
                        break;
                    } else {
                        temp = temp.right;
                    }
                }
            }
        }
        return  root;
    }
}
