import java.io.*;
import java.util.*;

public class BST {
    static class Node
    {
        int data;
        Node left,right;
        Node(int data)
        {
            this.data=data;
            this.left=this.right=null;
        }
    }
    public static Node insert(Node root,int el)
    {
        if(root==null) return new Node(el);
        if(root.data<el) root.right=insert(root.right,el);
        else root.left=insert(root.left,el);
        return root;
    }
    public static void preorder(Node r)
    {
        if(r==null)  return ;
        System.out.print(r.data+" ");
        preorder(r.left);
        preorder(r.right);
    }
    
    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Main. */
        Scanner s=new Scanner(System.in);
        int t=s.nextInt();
        for(int z=0;z<t;z++)
        {
            int n=s.nextInt();
            Node root=null;
            for(int i=0;i<n;i++)
                root=insert(root,s.nextInt());
            preorder(root);
            System.out.println();
        }
    }
}
