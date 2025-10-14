package datastructuresassignment;
/**
 *
 * @author Wed Badahdah
 */
public class DataStructuresAssignment {
    
    public static void main(String[] args) {
        //Array
        System.out.println("Array:");
        int[] array = {1,2,3,4,5};
        System.out.print("The array elements: ");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }
        System.out.println("\nThe third element in the array: " + array[2]);
        array = arrayAddFirst(array, 0);
        array = arrayAddLast(array, 6);
        array = arrayDeleteElement(array, 3);
        System.out.print("The array elements: ");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }
        System.out.println("\n-----------------------------------------------------------------");
        //linked list
        System.out.println("Linked List:");
        DLL<Integer> linkedList = new DLL();
        linkedList.addLast(1);
        linkedList.addLast(2);
        linkedList.addLast(3);
        linkedList.ForwardTraversal();
        linkedList.addFirst(0);
        System.out.println("Element 0 has been added to the linked list successfully");
        linkedList.deleteNode(2);
        linkedList.ForwardTraversal();
    }
    
    public static int[] arrayAddFirst(int[] array, int value) {
        int[] newArray = new int[array.length + 1];
        newArray[0] = value;
        for (int i = 0; i < array.length; i++) {
            newArray[i+1] = array[i];
        }
        System.out.println("Element " + value + " has been added to the First of the array successfully");
        return newArray;
    }

    public static int[] arrayAddLast(int[] array, int value) {
        int[] newArray = new int[array.length + 1];
        System.arraycopy(array, 0, newArray, 0, array.length);
        for (int i = 0; i < array.length; i++) {
            newArray[i] = array[i];
        }
        newArray[array.length] = value;
        System.out.println("Element " + value + " has been added to the Last of the array successfully");
        return newArray;
    }

    public static int[] arrayDeleteElement(int[] array, int value) {
        int index = -1;
        for (int i = 0; i < array.length; i++) {
            if (array[i] == value) {
                index = i;
                break;
            }
        }
        if (index == -1){
            System.out.println("Element not found");
            return array;
        }

        int[] newArray = new int[array.length - 1];
        for (int i = 0, j = 0; i < array.length; i++) {
            if (i != index) {
                newArray[j++] = array[i];
            }
       }
        System.out.println("Element " + value + " has been delete from the array successfully");
        return newArray;
   }
}