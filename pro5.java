class Node{
    int data;
    Node left;
    Node right;
    Node(int data){
        this.data=data;
        left=right=null;
    }
}
class binarysearchtree{
    Node root = null;
    public Node insert(Node root,int data){//insetion to the left or to the right
        if(root==null){
            return new Node(data);
        }
        if(root.data>data){
            root.left = insert(root.left,data);
        }else{
            root.right=insert(root.right,data);

        }
        return root;
    }
    public void mirror(Node root){
      if(root==null){
        Node temp=root.left;
        root.left=root.right;
        root.right=temp;
        mirror(root.left);
        mirror(root.right);
      }  
    }
    public void inOrder(Node root){
        if(root==null){
            return;
        }
        inOrder(root.left);
        System.out.print(root.data+" ");
        inOrder(root.right);
    }
    public void preOrder(Node root){
        if(root==null){
            return;
        }
        System.out.print(root.data+" ");
        preOrder(root.left);
        preOrder(root.right);
    }
    public void postOrder(Node root){
        if(root == null){
            return;
        }
        postOrder(root.left);
        postOrder(root.right);
        System.out.print(root.data+" ");
    }
}
public class pro5{
public static void main(String[] args){
    binarysearchtree bstm=new binarysearchtree();
        int[]arr={5,6,7,5,3,2,1,0};
        for(int i:arr){
            bstm.root=bstm.insert(bstm.root,i);
        }
        bstm.inOrder(bstm.root);
        System.out.println("");
        bstm.mirror(bstm.root);
        bstm.inOrder(bstm.root);
    }
        
}