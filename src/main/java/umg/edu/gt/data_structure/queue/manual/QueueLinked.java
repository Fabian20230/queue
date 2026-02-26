package umg.edu.gt.data_structure.queue.manual;

public class QueueLinked <T>{

    private Node<T> head; // seria esta la referencia al primero en salir
    private Node<T> tail; // esta seria la referencia de ultimo en entrar
    private int size;

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    //Método encolar o añadir.
    public void enqueue(T value) {
        Node<T> node = new Node<>(value);
        if (isEmpty()) {
            head = tail = node;
        } else {
            tail.next = node;
            tail = node;
        }
        size++;
    }

    //Método eliminar o desencolar
    public T dequeue() {
        if (isEmpty())  
            throw new IllegalStateException("La cola está vacia");
        
        T value = head.value;
        head = head.next;
        if (head == null) {
            tail = null;
        }
        size--;
        return value;
        
    }

    public T peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue underflow");
        }
        return head.value;
    }

}
