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
    public String search(Node root,int value){
        if(root==null){
            return "no data";
        }
        if(root.data==value){
            return "found in data";
        }
        if(value<root.data){
            return search(root.left,value);
        }else{
            return search(root.right,value);
        }
    }
    public int findminvalue(Node root){
        if(root==null) return -1;
        while(root.left!=null){
            root=root.left;
        }
        return root.data;
    }
    public int findmaxvalue(Node root){
        if(root==null) return -1;
        while(root.right!=null){
            root=root.right;
        }
        return root.data;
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
    public void delete(){
       if(root==null){
          return;
       }
        root=null;
       }//(if we use this one it will delete whole data)
    public void deletebyvalue(Node root,int value){
        if(root==null){
            return;
        }
        if(root.data<value){
            return root.left=deletebyvalue(root.left,value);
        }else if{
            return root.right=deletebyvalue(root.right,value);        
        }else{
            if(root.left==null&&root.right==null){
                return null;
            }
            if(root.right==null) return root.left;
            if(root.left==null) return root.right;
        }

    }
}
public class pro4{
public static void main(String[] args){
    binarysearchtree bstm=new binarysearchtree();
        int[]arr={5,6,7,5,3,2,1,0};
        for(int i:arr){
            bstm.root=bstm.insert(bstm.root,i);
        }
        bstm.inOrder(bstm.root);
        System.out.println("");
        System.out.println(bstm.search(bstm.root,7));
        System.out.println("minvalue "+bstm.findminvalue(bstm.root));
        System.out.println("maxvalue "+bstm.findmaxvalue(bstm.root));
}
}