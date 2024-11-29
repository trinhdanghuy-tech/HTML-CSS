package csfit;

import java.util.ArrayList;

public class Program {
    public static void main(String[] args) {
        MyBST myBST = new MyBST();
        myBST.insertNode(8);
        myBST.insertNode(3);
        myBST.insertNode(10);
        myBST.insertNode(1);
        System.out.println(myBST.root);
    }

}
