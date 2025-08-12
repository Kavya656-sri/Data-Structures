package nonLinear;
class ANode {

	int data, height;

	ANode right, left;



	public ANode(int data) {//

		this.data = data;

		height = 1;

		left = right = null;

	}

}



public class Avl {

	static ANode root;//50



	static ANode createNode(int data) {

		return new ANode(data);

	}



	static int height(ANode root) {

		return root == null ? 0 : root.height;

	}



	public static int balance(ANode root) {

		return root == null ? 0 : height(root.left) - height(root.right);

	}



	public static ANode rightRotate(ANode y) {

		ANode x = y.left;

		ANode t2 = x.right;



		x.right = y;

		y.left = t2;

		y.height = Math.max(height(y.left), height(y.right)) + 1;

		x.height = Math.max(height(x.left), height(x.right)) + 1;

		return x;

	}



	public static ANode leftRotate(ANode x) {

		ANode y = x.right;

		ANode t2 = y.left;



		y.left = x;

		x.right = t2;



		x.height = Math.max(height(x.left), height(x.right)) + 1;

		y.height = Math.max(height(y.left), height(y.right)) + 1;
return x;
	}
public static ANode insert(ANode root, int data) {//null 50 40//null 40

		if (root == null)//true

			return createNode(data);

		if (data < root.data) {//40<50

			root.left = insert(root.left, data);//null,40//2000 30//null 30

		} else if (data > root.data) {

			root.right = insert(root.right, data);

		} else

			return root;



		root.height = 1 + Math.max(height(root.left), height(root.right));//check heg

		int bal = balance(root);

		// LL

		if (bal > 1 && data < root.left.data) {

			return rightRotate(root);

		}

		// RR

		if (bal < -1 && data > root.right.data) {

			return rightRotate(root);

		}

		// LR

		if (bal > 1 && data > root.left.data) {

			root.left = leftRotate(root.left);

			return rightRotate(root);

		}

		// RL

		if (bal < -1 && data < root.right.data) {

			root.right = leftRotate(root.right);

			return leftRotate(root);

		}

		return root;

	}



	public static void postOrder(ANode root) {

		if (root != null) {

			postOrder(root.left);

			postOrder(root.right);

			System.out.print(root.data + " ");

		}

	}



	public static void preOrder(ANode root) {

		if (root != null) {

			System.out.print(root.data + " ");

			preOrder(root.left);

			preOrder(root.right);

		}

	}

	

	public static void inOrder(ANode root) {

		if (root != null) {

			inOrder(root.left);

			System.out.print(root.data + " ");

			inOrder(root.right);

		}

	}

	public static  ANode search(ANode root,int data) {

		ANode current=root;

		while(current!=null){

			if(current.data==data) { 

				return current;

			}

			else if(data<current.data) {

				current=current.left;

			}

			

			else {

				current=current.right;

			}

		}

		return null;	

	}

	public static void insertANode(int data) {//2.40

		root = insert(root, data);//insert(null,50) 1000 40  1000 30

	}



	public static void main(String[] args) {

		insertANode(50);//calls the method

		insertANode(40);

		insertANode(30);

		System.out.println("postorder");

		postOrder(root);

		System.out.println();

		System.out.println("preorder");

		preOrder(root);

		System.out.println();

		System.out.println("inorder");
		inOrder(root);
		System.out.println();
		if(search(root,11)!=null) {
			 System.out.println(true);
		 }
		 else {
			 System.out.println(false);
		 }
	}

}