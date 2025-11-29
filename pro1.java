class Node{
    int data;
    Node left;
    Node right;
    Node(int data){
        this.data=data;
        left=right=null;
    }
}
class Binarytree{
    Node root;
    Binarytree(){
        this.root=null;
    }
    public void inorder(Node node){
        if(node==null){
            return;
        }
        inorder(node.left);
        System.out.print(node.data+" ");
        inorder(node.right);
    }
     public void preorder(Node node){
        if(node==null){
            return;
        }
        System.out.print(node.data+" ");
        preorder(node.left);
        preorder(node.right);
    }
     public void postorder(Node node){
        if(node==null){
            return;
        }
        System.out.print(node.data+" ");
        postorder(node.right);
        postorder(node.left);
    }
    public int count(Node node){
        if(node==null){
            return 0;
        }
        return 1+count(node.left)+count(node.right);
    } 
    public int findheight(Node node){
        if(node==null){
            return 0;
        }
        return 1+Math.max(findheight(node.left),findheight(node.right));
    }
    public int sumofnodedata(Node node){
        if(node==null){
            return 0;
        }
        return node.data+sumofnodedata(node.left)+sumofnodedata(node.right);
    }
public int sumofleafs(Node node){
    if(node==null){
            return 0;
        }
        if(node.left==null&&node.right==null){
            return 1;
        }
        return sumofleafs(node.left)+sumofleafs(node.right);
}
}
public class pro1{
    public static void main(String[] args){
        Binarytree bn=new Binarytree();
        bn.root=new Node(10);
        bn.root.left=new Node(20);
        bn.root.right=new Node(30);
        bn.root.left.left=new Node(40);
        bn.root.left.right=new Node(50);
        bn.root.right.left=new Node(60);
        bn.root.right.right=new Node(70);
        bn.inorder(bn.root);
        System.out.println(" ");
        bn.preorder(bn.root);
        System.out.println(" ");
        bn.postorder(bn.root);
        System.out.println(" ");
        System.out.println(bn.count(bn.root));
        System.out.println(bn.findheight(bn.root));
        System.out.println(bn.sumofnodedata(bn.root));
        System.out.println(bn.sumofleafs(bn.root));
    }
}