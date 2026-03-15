/*
    Sage Clokey / Sage_Clokey@my.Cuesta.edu
    cis 232 / Scovil
    Assignment 1
 */
package cis232.a1;
import weiss.util.*;
/**
 * The ArrayList implements a growable array.
 * Insertions are always done at the end.
 */
public class A1232SClo <AnyType extends Comparable<? super AnyType>>
        extends AbstractCollection<AnyType> implements List<AnyType>
{
    /**
     * Construct an empty ArrayList.
     */

    public A1232SClo()
    {
        clear();
    }
    /**
     * Construct an ArrayList with same items as another Collection.
     * Adjust the constructor that takes a Collection parameter so that it creates the
     * Whatever with the same size as the Collection passed to it.  The constructor
     * still initializes the Whatever with the contents of the Collection parameter.
     */
    public A1232SClo(Collection<? extends AnyType> other) {
        clear();
        for (AnyType obj : other) {
            add(obj);
        }
        theSize = other.size();
        modCount = 0;
    }
    /*
    * Add another constructor that takes in a lone integer parameter.  The Whatever is
initially created to this size rather than the default size.
    * */
    public A1232SClo( int initialSize )
    {
        clear(initialSize);
    }
    /**
     * Returns the number of items in this collection.
     * @return the number of items in this collection.
     */
    public int size( )
    {
        return theSize;
    }

    /**
     * Returns the item at position idx.
     * @param idx the index to search in.
     * @throws ArrayIndexOutOfBoundsException if index is out of range.
     */
    public AnyType get( int idx )
    {
        if( idx < 0 || idx >= size( ) )
            throw new ArrayIndexOutOfBoundsException( "Index " + idx + "; size " + size( ) );
        return theItems[ idx ];
    }
    public static <AnyType extends Comparable<? super AnyType>> int compare(AnyType x, AnyType y) {
        if (x == null && y == null) {
            return 0;
        } else if (x == null) {
            return -1;
        } else if (y == null) {
            return 1;
        } else {
            return x.compareTo(y);
        }
    }

    public void sort(){
        // Ensure list remains sorted in ascending order
        for (int j = 1; j < theSize; j++) {
            //if (theItems[j] == null) {theSize--;}

            while (compare(theItems[j], theItems[j-1]) < 0 ) {
                // Swap elements if they're out of order
                AnyType temp = theItems[j];
                theItems[j] = theItems[j - 1];
                theItems[j - 1] = temp;
                j--;
                if(j <= 0){break;}
            }
        }
    }

    public void sort(int idx) {
        if (idx < 0 || idx >= size()) {
            throw new IndexOutOfBoundsException("Index " + idx + "; size " + size());
        }

        // Save the element to be moved
        AnyType element = theItems[idx];

        // Shift all elements that are greater than the element to be moved
        int j = idx;
        while (j > 0 && compare(theItems[j - 1], element) > 0) {
            theItems[j] = theItems[j - 1];
            j--;
        }

        // Insert the element at its correct position
        theItems[j] = element;
    }

    /**
     * Changes the item at position idx.
     * @param idx the index to change.
     * @param newVal the new value.
     * @return the old value.
     * @throws ArrayIndexOutOfBoundsException if index is out of range.
     */
    /*
    *Modify the set() method so that it replaces and returns the item at the specified
index while putting the new item in its correct location in the list as with addAt().
    * */
    public AnyType set(int idx, AnyType newVal) {
        if (idx < 0 || idx >= size())
            throw new ArrayIndexOutOfBoundsException("Index " + idx + "; size " + size());
        if (newVal == null) {
            remove(theItems[idx]);
            return null;
        } else {


        AnyType old = theItems[idx];
        theItems[idx] = newVal; // Set old value to new value
        modCount++;
            // Ensure list remains sorted in ascending order
            this.sort(idx);

            return old;
        }
    }
    /**
     * Tests if some item is in this collection.
     * @param x any object.
     * @return true if this collection contains an item equal to x.
     */
    public boolean contains( Object x )
    {
        return findPos( x ) != NOT_FOUND;
    }

    /**
     * Returns the position of first item matching x in this collection,
     * or NOT_FOUND if not found.
     * @param x any object.
     * @return the position of first item matching x in this collection,
     * or NOT_FOUND if not found.
     */
    private int findPos( Object x )
    {
        for( int i = 0; i < size( ); i++ )
            if( x == null )
            {
                if( theItems[ i ] == null )
                    return i;
            }
            else if( x.equals( theItems[ i ] ) )
                return i;

        return NOT_FOUND;

    }
    /**
     * Adds an item to this collection, at the end.
     * @param x any object.
     * @return true.
     */
    public boolean add(AnyType x) {
        if (x == null) {
            return false;
        }
        if (theSize == size()) {
            AnyType[] old = theItems;
            theItems = (AnyType[]) new Comparable[theSize * 2 + 1];
            for (int i = 0; i < size(); i++)
                theItems[i] = old[i];
        }

        theItems[ theSize++ ] = x;
        sort();
        modCount++;
        return true;
    }

    public boolean addAt(AnyType x,int index) {
        if (x == null) {
            return false;
        }
        else if(isEmpty()){
            theItems[0] = x;
            theSize++;
            modCount++;
        }
        else if (index < 0 || index > size()) {
            throw new IndexOutOfBoundsException("Invalid index: " + index + ">" + size());
        }
        else {
            // Add the element at the given index
            if (theItems.length == size()) {
                AnyType[] old = theItems;
                theItems = (AnyType[]) new Comparable[theItems.length * 2 + 1];
                for (int i = 0; i < size(); i++) {
                    theItems[i] = old[i];
                }
            }

            for (int i = size(); i > index; i--) {
                theItems[i] = theItems[i - 1];
            }

            theItems[index] = x;
            theSize++;
            modCount++;
            // Ensure list remains sorted in ascending order
            this.sort(index);
        }
        return true;

    }
    public void printList() {
        for (int i = 0; i < size(); i++) {
            System.out.print(theItems[i] + " ");
            if (i % 1 == 0){
                System.out.println();
            }
            System.out.printf("% 5d ", theItems[i]);

            i++;
        }
        System.out.println();
    }
    public void printList(int width) {
        for (int i = 0; i < size(); i++) {

            if (i % width == 0){
                System.out.println();
            }
            System.out.printf("% 5d ", theItems[i]);


        }
        System.out.println();
    }
    public Result<AnyType> getMode() {
        if (isEmpty()) {
            return null;
        }

            int index = 0;
            AnyType mode = get(index);
            int modeCount = 1;
            AnyType checkMode = get(index);
            int checkModeCount = 1;
            index++;


            for (int i = 1; i < theSize; i++) {
                if(get(index) == null){}
                else if (checkMode.equals(get(index))) {
                    checkModeCount += 1;
                } else if (checkModeCount > modeCount) {
                    modeCount = checkModeCount;
                    mode = checkMode;
                    checkModeCount = 1;
                    checkMode = get(index);
                } else {
                    checkModeCount = 1;
                    checkMode = get(index);
                }
                index++;
            }
        // Check the last value in the list
        if (checkModeCount > modeCount) {
            mode = checkMode;
            modeCount = checkModeCount;
        }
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

    }








    /*

    Add a generic static method that takes in a (your) A1232SClo and performs a
binary search on it.  The method takes exactly two parameters:  a A1232SClo, and
the item to search for.  The type of the second parameter needs to reflect what could
possibly be in the A1232SClo instance.  This method returns an int that is the index
in the list where the item resides, or –1 if not found.  The method header will look
similar (same name but you need to revise it to make it use generics) to: public static int binSearch(A1232SClo list, AnyType item)
     */

    public static <AnyType extends Comparable<? super AnyType>> int binSearch(A1232SClo<AnyType> list, AnyType item) {
        int low = 0;
        int high = list.size() - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            int cmp = 1;
            if(list.get(mid) != null){
                cmp = compare(item, list.get(mid));
            }


            if (cmp < 0)
                high = mid - 1;
            else if (cmp > 0)
                low = mid + 1;
            else
                return mid;
        }
        return -1; // Not found
    }


    public <AnyType extends Comparable<? super AnyType>> void showMode(A1232SClo<AnyType> theList) {
        // call the getMode() method to get the mode and count of the mode
        Result<AnyType> result = theList.getMode();
        if (!isEmpty()  || result != null) {
            // display the mode and count of the mode
            System.out.println("Mode: " + result.mode());
            System.out.println("Count: " + result.count());
            }
        else{
            System.out.print("");
        }
    }

    /**
         * Removes an item from this collection.
         * @param x any object.
         * @return true if this item was removed from the collection.
         */
        public boolean remove( Object x )
        {
            int pos = findPos( x );

            if( pos == NOT_FOUND )
                return false;
            else
            {
                remove( pos );
                return true;
            }
        }

        /**
         * Removes an item from this collection.
         * @param idx the index of the object.
         * @return the item was removed from the collection.
         */
        public AnyType remove( int idx )
        {
            AnyType removedItem = theItems[ idx ];

            for( int i = idx; i < size( ) - 1; i++ )
                theItems[ i ] = theItems[ i + 1 ];
            theSize--;

            modCount++;
            return removedItem;
        }

        /**
         * Change the size of this collection to zero.
         */
        public void clear() {
            theSize = 0;
            theItems = (AnyType []) new Comparable[ DEFAULT_CAPACITY ];
            modCount++;
        }
    public void clear(int initialSize) {
        if (initialSize < 0) {
            throw new IllegalArgumentException("Initial size cannot be negative");
        }
        theSize = 0;
        theItems = (AnyType []) new Comparable[ initialSize ];
        modCount++;
    }
    /**
     * Obtains an Iterator object used to traverse the collection.
     * @return an iterator positioned prior to the first element.
     */
    public Iterator<AnyType> iterator( )
    {
        return new ArrayListIterator( 0 );
    }
    /**
     * Obtains a ListIterator object used to traverse the collection bidirectionally.
     * @return an iterator positioned prior to the requested element.
     * @param idx the index to start the iterator. Use size() to do complete
     * reverse traversal. Use 0 to do complete forward traversal.
     * @throws IndexOutOfBoundsException if idx is not between 0 and size(), inclusive.
     */
    public ListIterator<AnyType> listIterator( int idx )
    {
        return new ArrayListIterator( idx );
    }

    /**
     * This is the implementation of the ArrayListIterator.
     * It maintains a notion of a current position and of
     * course the implicit reference to the ArrayList.
     */
    private class ArrayListIterator implements ListIterator<AnyType>
    {
        private int current;
        private int expectedModCount = modCount;
        private boolean nextCompleted = false;
        private boolean prevCompleted = false;
        
        ArrayListIterator( int pos )
        {
            if( pos < 0 || pos > size( ) )
                throw new IndexOutOfBoundsException( );
            current = pos;
        }
        
        public boolean hasNext( )
        {
            if( expectedModCount != modCount )
                throw new ConcurrentModificationException( );
            return current < size( );
        }
        
        public boolean hasPrevious( )
        {
            if( expectedModCount != modCount )
                throw new ConcurrentModificationException( );
            return current > 0;
        }
        
        public AnyType next( )
        {
            if( !hasNext( ) ) 
                throw new NoSuchElementException( );   
            nextCompleted = true; 
            prevCompleted = false;   
            return theItems[ current++ ];
        }
        
        public AnyType previous( )
        {
            if( !hasPrevious( ) ) 
                throw new NoSuchElementException( );   
            prevCompleted = true;   
            nextCompleted = false; 
            return theItems[ --current ];
        }
        
        public void remove( )
        {
            if( expectedModCount != modCount )
                throw new ConcurrentModificationException( );
                
            if( nextCompleted )
                A1232SClo.this.remove( --current );
            else if( prevCompleted )
                A1232SClo.this.remove( current );
            else
                throw new IllegalStateException( );    

            prevCompleted = nextCompleted = false;
            expectedModCount++;
        }
    }

    private static final int DEFAULT_CAPACITY = 10;
    private static final int NOT_FOUND = -1;
    private AnyType [ ] theItems;
    private int theSize;
    private int modCount = 0;


    public static void main(String[] args) {
    }
    
}
