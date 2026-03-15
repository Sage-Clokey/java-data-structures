package cis233.a1;
// AvlTree class
//
// CONSTRUCTION: with no initializer
//
// ******************PUBLIC OPERATIONS*********************
// void insert( x )       --> Insert x
// void remove( x )       --> Remove x (unimplemented)
// boolean contains( x )  --> Return true if x is present
// boolean remove( x )    --> Return true if x was present
// Comparable findMin( )  --> Return smallest item
// Comparable findMax( )  --> Return largest item
// boolean isEmpty( )     --> Return true if empty; else false
// void makeEmpty( )      --> Remove all items
// void printTree( )      --> Print tree in sorted order
// ******************ERRORS********************************
// Throws UnderflowException as appropriate

import java.awt.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Random;

/**
 * Implements an AVL tree.
 * Note that all "matching" is based on the compareTo method.
 * @author Mark Allen Weiss
 */
public class A1233SCloAVL<AnyType extends Comparable<? super AnyType>>
{
    /**
     * Construct the tree.
     */
    public A1233SCloAVL( )
    {
        root = null;
    }

    /**
     * Insert into the tree; duplicates are ignored.
     * @param x the item to insert.
     */
    public void insert( AnyType x )
    {
        root = insert( x, root );
    }

    /**
     * Remove from the tree. Nothing is done if x is not found.
     * @param x the item to remove.
     */
    private void remove( AnyType x )
    {
        root = remove( x, root );
    }


    /**
     * Internal method to remove from a subtree.
     * @param x the item to remove.
     * @param t the node that roots the subtree.
     * @return the new root of the subtree.
     */
    private A1233SCloAvlNode<AnyType> remove( AnyType x, A1233SCloAvlNode<AnyType> t )
    {
        if( t == null )
            return t;   // Item not found; do nothing

        int compareResult = x.compareTo( t.element );

        if( compareResult < 0 )
            t.left = remove( x, t.left );
        else if( compareResult > 0 )
            t.right = remove( x, t.right );
        else if( t.left != null && t.right != null ) // Two children
        {
            t.element = findMin( t.right ).element;
            t.right = remove( t.element, t.right );
        }
        else
            t = ( t.left != null ) ? t.left : t.right;
        return balance( t );
    }
    public void removeAll(AnyType x )
    {
        removeAll( x, root );
    }


    /**
     * Internal method to remove from a subtree.
     * @param x the item to remove.
     * @param t the node that roots the subtree.
     * @return the new root of the subtree.
     */
    private boolean removeAll(AnyType x, A1233SCloAvlNode<AnyType> t )
    {
        if( t == null )
            return false;   // Item not found

        int compareResult = x.compareTo( t.element );

        if( compareResult < 0 )
            return removeAll( x, t.left );
        else if( compareResult > 0 )
            return removeAll( x, t.right );
        else // Found the node to be removed
        {
            t.deleted = true;
            return true;
        }
    }

    public  String author(){return "Sage Clokey";}

    /**
     * Find the smallest item in the tree.
     * @return smallest item or null if empty.
     */
    public AnyType findMin( ) throws UnderflowException {
        if( isEmpty( ) )
            throw new UnderflowException( );
        return findMin( root ).element;
    }

    /**
     * Find the largest item in the tree.
     * @return the largest item of null if empty.
     */
    public AnyType findMax( ) throws UnderflowException {
        if( isEmpty( ) )
            throw new UnderflowException( );
        return findMax( root ).element;
    }

    /**
     * Find an item in the tree.
     * @param x the item to search for.
     * @return true if x is found.
     */

    private boolean contains( AnyType x )
    {
        if (findNode( x, root ) != null){
            return true;
        }
        return false;
    }


    /**
     * Make the tree logically empty.
     */
    public void makeEmpty( )
    {
        root = null;
    }

    /**
     * Test if the tree is logically empty.
     * @return true if empty, false otherwise.
     */
    public boolean isEmpty( )
    {
        return root == null;
    }

    /**
     * Print the tree contents in sorted order.
     */


    private static final int ALLOWED_IMBALANCE = 1;

    // Assume t is either balanced or within one of being balanced
    private A1233SCloAvlNode<AnyType> balance(A1233SCloAvlNode<AnyType> t )
    {
        if( t == null )
            return t;

        if( height( t.left ) - height( t.right ) > ALLOWED_IMBALANCE )
            if( height( t.left.left ) >= height( t.left.right ) )
                t = rotateWithLeftChild( t );
            else
                t = doubleWithLeftChild( t );
        else
        if( height( t.right ) - height( t.left ) > ALLOWED_IMBALANCE )
            if( height( t.right.right ) >= height( t.right.left ) )
                t = rotateWithRightChild( t );
            else
                t = doubleWithRightChild( t );

        t.height = Math.max( height( t.left ), height( t.right ) ) + 1;
        return t;
    }

    public void checkBalance( )
    {
        checkBalance( root );
    }

    private int checkBalance( A1233SCloAvlNode<AnyType> t )
    {
        if( t == null )
            return -1;

        else
        {
            int hl = checkBalance( t.left );
            int hr = checkBalance( t.right );
            if( Math.abs( height( t.left ) - height( t.right ) ) > 1 ||
                    height( t.left ) != hl || height( t.right ) != hr )
                System.out.println( "OOPS!!" );
        }

        return height( t );
    }


    /**
     * Internal method to insert into a subtree.
     * @param x the item to insert.
     * @param s the node that roots the subtree.
     * @return the new root of the subtree.
     */
    private A1233SCloAvlNode<AnyType> insert( AnyType x,A1233SCloAvlNode<AnyType> s )
    {
        if( s == null )
            return new A1233SCloAvlNode<>( x, null, null );

        int compareResult = x.compareTo( s.element );

        if( compareResult < 0 )
            s.left = insert( x, s.left );
        else if( compareResult > 0 )
            s.right = insert( x, s.right );
        else
            s.objectsWithSameKey.add(x);
        return balance( s  );
    }

    /**
     * Internal method to find the smallest item in a subtree.
     * @param t the node that roots the tree.
     * @return node containing the smallest item.
     */
    private A1233SCloAvlNode<AnyType> findMin(A1233SCloAvlNode<AnyType> t) {
        if (t == null) {
            return t;
        }

        A1233SCloAvlNode<AnyType> left = findMin(t.left);
        if (left != null && !left.deleted) {
            return left;
        }

        if (!t.deleted) {
            return t;
        }

        return findMin(t.right);
    }



    /**
     * Internal method to find the largest item in a subtree.
     * @param t the node that roots the tree.
     * @return node containing the largest item.
     */
    private A1233SCloAvlNode<AnyType> findMax(A1233SCloAvlNode<AnyType> t) {
        if (t == null) {
            return t;
        }

        A1233SCloAvlNode<AnyType> right = findMax(t.right);
        if (right != null && !right.deleted) {
            return right;
        }

        if (!t.deleted) {
            return t;
        }

        return findMax(t.right);
    }



    public Collection<AnyType> findAll(AnyType x) {
        A1233SCloAvlNode<AnyType> t;
        Collection<AnyType> matches = new ArrayList<>();
        t = findNode( x, root );
        for (AnyType obj : t.objectsWithSameKey) {
            matches.add(t.element);
        }
        return matches;
    }



    private A1233SCloAvlNode<AnyType> findNode( AnyType x, A1233SCloAvlNode<AnyType> t )
    {
        while( t != null )
        {
            int compareResult = x.compareTo( t.element );

            if( compareResult < 0 )
                t = t.left;
            else if( compareResult > 0 )
                t = t.right;
            else if (compareResult == 0 && t.deleted)
                return null; // Node found is marked as deleted, return null
            else
                return t; // Node found and not marked as deleted
        }

        return null; // Node not found
    }

    public void printTree( )
    {
        if( isEmpty( ) )
            System.out.println( "Empty tree" );
        else
            printTree( root );
    }
    /**
     * Internal method to print a subtree in sorted order.
     * @param t the node that roots the tree.
     */
    private void printTree( A1233SCloAvlNode<AnyType> t )
    {

        if( t != null )
        {
            printTree( t.left );
            if (!t.deleted ){
                for (AnyType obj : t.objectsWithSameKey) {

            System.out.println( t.element);}

            }
            printTree( t.right );
        }
    }

    private String status( A1233SCloAvlNode<AnyType> t){
        if(t.deleted){return "Inactive";}
        return "Active";
    }
    private int balanceVal( A1233SCloAvlNode<AnyType> t){
        if(t.left == null && t.right == null){return 0;}
        else if (t.right == null){return -1;}
        else if(t.left == null){return 1;}
        return 0;
    }

    private int getSize(A1233SCloAvlNode<AnyType> t) {
        if (t == null) {
            return 0;
        } else {
            return getSize(t.left) + getSize(t.right) + 1;
        }
    }

public void writeBalTree(boolean dir) {
    String[] print = showBalTree(dir);
    try (PrintWriter writer = new PrintWriter("A1233SCloAVLout.txt")) {
        for (String line : print) {
            writer.println(line);
        }
        writer.print("\n" + author());
        System.out.println("AVL tree written to file: A1233SCloAVLout.txt");
    } catch (FileNotFoundException e) {
        System.err.println("Error writing to file: " + e.getMessage());
    }

}
public void openFile(){
    // Open the file using the default application
    try {
        File file = new File("A1233SCloAVLout.txt");
        Desktop.getDesktop().open(file);
    } catch (IOException e) {
        System.err.println("Error opening file: " + e.getMessage());
    }
}

    public void printBalTree(boolean dir) {
    String[] tree = showBalTree(dir);
    for (String line : tree) {
        System.out.println(line);
    }
}

    public String[] showBalTree(boolean dir) {

        StringBuilder sb = new StringBuilder();
        if (isEmpty()) {
            sb.append("Tree is currently empty.");
        } else {
            showBalTree(root, dir, sb);
        }
        String[] result = sb.toString().split("\n");
        return result;
    }
    private <T> String stringData(A1233SCloAvlNode<AnyType> s) {
        AnyType r = s.element;
        return r.toString();
    }

    private void showBalTree(A1233SCloAvlNode<AnyType> s, boolean dir, StringBuilder sb) {
        if (s != null) {
            if(dir){
                showBalTree(s.left, dir, sb);
            }
            else{showBalTree(s.right, dir, sb);}

            for (AnyType obj : s.objectsWithSameKey) {
                sb.append(String.format("Data: %-5s Height: %-5s Balance: %-5d Status: %-5s\n", stringData(s), s.height, balanceVal(s), status(s)));

                A1233SCloAvlNode<AnyType> l = s.left;
                if (l == null) {
                    sb.append(String.format("     Left:  null\n"));
                } else {
                    sb.append(String.format("     Left:  Data: %-5s   Height: %-5d  Balance: %-5d Status: %-5s\n", stringData(l), l.height, balanceVal(l), status(l)));
                }

                A1233SCloAvlNode<AnyType> r = s.right;
                if (r == null) {
                    sb.append(String.format("     Right: null\n"));
                } else {
                    sb.append(String.format("     Right: Data: %-5s   Height: %-5d  Balance: %-5d Status: %-5s\n", stringData(r), r.height, balanceVal(r), status(r)));
                }

                sb.append("\n");
            }
            if (dir)
                showBalTree(s.right, dir, sb);
            else
                showBalTree(s.left, dir, sb);
        }
    }

    /**
     * Return the height of node t, or -1, if null.
     */
    private int height(A1233SCloAvlNode<AnyType> t )
    {
        return t == null ? -1 : t.height;
    }

    /**
     * Rotate binary tree node with left child.
     * For AVL trees, this is a single rotation for case 1.
     * Update heights, then return new root.
     */
    private A1233SCloAvlNode<AnyType> rotateWithLeftChild( A1233SCloAvlNode<AnyType> k2 )
    {
        A1233SCloAvlNode<AnyType> k1 = k2.left;
        k2.left = k1.right;
        k1.right = k2;
        k2.height = Math.max( height( k2.left ), height( k2.right ) ) + 1;
        k1.height = Math.max( height( k1.left ), k2.height ) + 1;
        return k1;
    }

    /**
     * Rotate binary tree node with right child.
     * For AVL trees, this is a single rotation for case 4.
     * Update heights, then return new root.
     */
    private A1233SCloAvlNode<AnyType> rotateWithRightChild( A1233SCloAvlNode<AnyType> k1 )
    {
        A1233SCloAvlNode<AnyType> k2 = k1.right;
        k1.right = k2.left;
        k2.left = k1;
        k1.height = Math.max( height( k1.left ), height( k1.right ) ) + 1;
        k2.height = Math.max( height( k2.right ), k1.height ) + 1;
        return k2;
    }

    /**
     * Double rotate binary tree node: first left child
     * with its right child; then node k3 with new left child.
     * For AVL trees, this is a double rotation for case 2.
     * Update heights, then return new root.
     */
    private A1233SCloAvlNode<AnyType> doubleWithLeftChild( A1233SCloAvlNode<AnyType> k3 )
    {
        k3.left = rotateWithRightChild( k3.left );
        return rotateWithLeftChild( k3 );
    }

    /**
     * Double rotate binary tree node: first right child
     * with its left child; then node k1 with new right child.
     * For AVL trees, this is a double rotation for case 3.
     * Update heights, then return new root.
     */
    private A1233SCloAvlNode<AnyType> doubleWithRightChild( A1233SCloAvlNode<AnyType> k1 )
    {
        k1.right = rotateWithLeftChild( k1.right );
        return rotateWithRightChild( k1 );
    }

    private static class A1233SCloAvlNode<AnyType>
    {
        public boolean deleted = false;

        // Constructorsf
        A1233SCloAvlNode( AnyType theElement )
        {
            this( theElement, null, null );
        }

        A1233SCloAvlNode( AnyType theElement, A1233SCloAvlNode<AnyType> lt, A1233SCloAvlNode<AnyType> rt )
        {
            element  = theElement;
            left     = lt;
            right    = rt;


            height   = 0;
            objectsWithSameKey = new ArrayList<>();
            objectsWithSameKey.add(theElement);
        }

        AnyType           element;      // The data in the node
        A1233SCloAvlNode<AnyType>  left;         // Left child
        A1233SCloAvlNode<AnyType>  right;        // Right child


        int               height;       // Height
        ArrayList<AnyType> objectsWithSameKey; // List of objects with the same key

    }

    /** The tree root. */
    private A1233SCloAvlNode<AnyType> root;

    private AnyType mode;
    private int modeCount;
    private int checkCount;



    private void getMode(A1233SCloAvlNode<AnyType> t){

        if (t != null) {
            getMode(t.left);


            checkCount = 0;

                for (AnyType obj : t.objectsWithSameKey) {
                    checkCount += 1;
                }

            //System.out.print( "\n   Data: " + t.element + "  | Count:"+ checkCount + "   Status: "  + status(t));
            if (checkCount > modeCount && !t.deleted ) {
                mode = t.element;
                modeCount = checkCount;
            }
            getMode(t.right);
        }

    }


    public Result<AnyType> getMode() {
        if (!isEmpty()) {


            getMode(root);


            AnyType finalMode = mode;
            int finalModeCount = modeCount;

            return new Result<AnyType>() {
                @Override
                public AnyType mode() {
                    return finalMode;
                }

                @Override
                public int count() {
                    return finalModeCount;
                }

            };
        } else {
            AnyType finalMode = null;
            int finalModeCount = 0;


            return new Result<AnyType>() {
                @Override
                public AnyType mode() {
                    return finalMode;
                }

                @Override
                public int count() {
                    return finalModeCount;
                }

            };
        }
    }

    public static <AnyType extends Comparable<? super AnyType>> void showMode(A1233SCloAVL<AnyType> tree) {
        // call the getMode() method to get the mode and count of the mode
        Result<AnyType> result = tree.getMode();

// display the mode and count of the mode
        System.out.println("\nMode: " + result.mode());
        System.out.println("Count: " + result.count());
    }

    // Test program
    public static <AnyType extends Comparable<? super AnyType>> void main( String [ ] args ) throws UnderflowException {

            A1233SCloAVL<Integer> t = new A1233SCloAVL<>( );
        A1233SCloAVL<Integer> x = new A1233SCloAVL<>( );
        A1233SCloAVL<Double> r = new A1233SCloAVL<>( );
            final int SMALL = 40;
            final int NUMS = 100;  // must be even
            final int GAP  =   1;
        Random random = new Random();
            for(int i = 0; i < 10; i++){
                Double rand = random.nextDouble(20)+1 ;
                System.out.println( "INSERT: " + rand);
              //  r.printTree();
                r.insert(rand);

            }
        //r.printBalTree(false);
        r.writeBalTree(false);
        r.printTree();
        r.openFile();
        showMode(r);

        for(int i = 0; i < 100; i++){
            Integer rand = random.nextInt(20)+1 ;
            System.out.println( "INSERT: " + rand);
            x.printTree();
            x.insert(rand);

        }
        x.printBalTree(false);
        x.writeBalTree(false);
        x.printTree();
        x.openFile();
        x.showMode(x);

            System.out.println( "Checking... (no more output means success)" );

            for( int i = GAP; i != 0; i = ( i + GAP ) % NUMS )
            {
               // System.out.println( "INSERT: " + i );
                t.insert( i );
                t.insert( i );
                t.insert(NUMS-SMALL);

                if( NUMS < SMALL )
                    t.checkBalance( );
            }

            for( int i = 1; i < NUMS; i+= 2 )
            {
               // System.out.println( "REMOVE: " + i );
                t.removeAll( i );
                t.removeAll( NUMS - SMALL );
                if( NUMS < SMALL )
                    t.checkBalance( );
            }
            System.out.println(t.findMin() + " | " + t.findMax());
            if( NUMS < SMALL )
                t.showBalTree(false);
            if( t.findMin( ) != 2 || t.findMax( ) != NUMS - 2 )
                System.out.println( "FindMin or FindMax error!" );

            for( int i = 2; i < NUMS; i+=2 )
                if( !t.contains( i ) )
                    System.out.println( "Find error1!" );

            for( int i = 1; i < NUMS; i+=2 )
            {
                if( t.contains( i ) )
                    System.out.println( "Find error2!" );
            }
          //  t.printTree();
        //t.printBalTree(false);
      //  t.writeBalTree(false);
      //  t.printTree();
      //  t.openFile();
      //  System.out.print(t.findAll(2));
      //  showMode(t);
        }

}

