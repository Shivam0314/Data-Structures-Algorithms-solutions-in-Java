# Linked List Operations Cheat Sheet (Java)

A complete visual tree and code reference for Singly Linked List operations in Java, with boxed operation titles and full methods.

---

## Visual Flowchart & Boxed Code Tree

```text
                                      ┌──────────────────────────────────┐
                                      │           LINKED LIST            │
                                      ├──────────────────────────────────┤
                                      │ class Node {                     │
                                      │     int data;                    │
                                      │     Node next;                   │
                                      │                                  │
                                      │     Node(int data) {             │
                                      │         this.data = data;        │
                                      │         this.next = null;        │
                                      │     }                            │
                                      │ }                                │
                                      └─────────────────┬────────────────┘
                                                        │
           ┌────────────────────────────────────────────┼────────────────────────────────────────────┐
           │                                            │                                            │
           ▼                                            ▼                                            ▼
┌────────────────────────────────────┐   ┌────────────────────────────────────┐   ┌────────────────────────────────────┐
│          INSERT AT START           │   │           INSERT AT END            │   │          INSERT IN MIDDLE          │
└─────────────────┬──────────────────┘   └─────────────────┬──────────────────┘   └─────────────────┬──────────────────┘
                  │                                        │                                        │
                  ▼                                        ▼                                        ▼
┌────────────────────────────────────┐   ┌────────────────────────────────────┐   ┌────────────────────────────────────┐
│ public static Node                 │   │ public static Node                 │   │ public static Node                 │
│ insertAtStart(Node head,           │   │ insertAtEnd(Node head,             │   │ insertAtPos(Node head,             │
│               int data) {          │   │             int data) {            │   │             int data, int pos) {   │
│   Node newNode =                   │   │   Node newNode =                   │   │   if (pos == 0)                    │
│       new Node(data);              │   │       new Node(data);              │   │     return insertAtStart(          │
│   newNode.next = head;             │   │   if (head == null)                │   │              head, data);          │
│   return newNode;                  │   │       return newNode;              │   │   Node newNode = new Node(data);   │
│ }                                  │   │   Node currNode = head;            │   │   Node currNode = head;            │
└─────────────────┬──────────────────┘   │   while (currNode.next != null) {  │   │   for (int i = 0; i < pos - 1;     │
                  │                      │       currNode = currNode.next;    │   │        i++) {                      │
                  │                      │   }                                │   │     currNode = currNode.next;      │
                  │                      │   currNode.next = newNode;         │   │   }                                │
                  │                      │   return head;                     │   │   newNode.next = currNode.next;    │
                  │                      │ }                                  │   │   currNode.next = newNode;         │
                  │                      └─────────────────┬──────────────────┘   │   return head;                     │
                  │                                        │                      │ }                                  │
                  │                                        │                      └─────────────────┬──────────────────┘
                  │                                        │                                        │
                  ▼                                        ▼                                        ▼
┌────────────────────────────────────┐   ┌────────────────────────────────────┐   ┌────────────────────────────────────┐
│          REMOVE AT START           │   │           REMOVE AT END            │   │          REMOVE IN MIDDLE          │
└─────────────────┬──────────────────┘   └─────────────────┬──────────────────┘   └─────────────────┬──────────────────┘
                  │                                        │                                        │
                  ▼                                        ▼                                        ▼
┌────────────────────────────────────┐   ┌────────────────────────────────────┐   ┌────────────────────────────────────┐
│ public static Node                 │   │ public static Node                 │   │ public static Node                 │
│ deleteAtStart(Node head) {         │   │ deleteAtEnd(Node head) {           │   │ deleteAtPos(Node head, int pos) {  │
│   if (head == null)                │   │   if (head == null ||              │   │   if (head == null) return null;   │
│       return null;                 │   │       head.next == null)           │   │   if (pos == 0) return head.next;  │
│   return head.next;                │   │       return null;                 │   │   Node currNode = head;            │
│ }                                  │   │   Node currNode = head;            │   │   for (int i = 0; i < pos - 1;     │
└────────────────────────────────────┘   │   while (currNode.next.next        │   │        i++) {                      │
                                         │          != null) {                │   │     currNode = currNode.next;      │
                                         │       currNode = currNode.next;    │   │   }                                │
                                         │   }                                │   │   currNode.next =                  │
                                         │   currNode.next = null;            │   │       currNode.next.next;          │
                                         │   return head;                     │   │   return head;                     │
                                         │ }                                  │   │ }                                  │
                                         └────────────────────────────────────┘   └────────────────────────────────────┘
```

### Traverse / Print Box

```text
┌──────────────────────────────────────────────┐
│            TRAVERSE LINKED LIST              │
├──────────────────────────────────────────────┤
│ public static void printList(Node head) {    │
│     Node currNode = head;                    │
│     while (currNode != null) {               │
│         System.out.print(                    │
│             currNode.data + " -> ");         │
│         currNode = currNode.next;            │
│     }                                        │
│     System.out.println("null");              │
│ }                                            │
└──────────────────────────────────────────────┘
```

---

## Copy-Pasteable Java Code Blocks

### 1. Node Class Definition
```java
class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}
```

### 2. Traverse / Print List
```java
public static void printList(Node head) {
    Node currNode = head;
    while (currNode != null) {
        System.out.print(currNode.data + " -> ");
        currNode = currNode.next;
    }
    System.out.println("null");
}
```

### 3. Insert Operations

#### Insert at Start — `O(1)`
```java
public static Node insertAtStart(Node head, int data) {
    Node newNode = new Node(data);
    newNode.next = head;
    return newNode;
}
```

#### Insert at End — `O(N)`
```java
public static Node insertAtEnd(Node head, int data) {
    Node newNode = new Node(data);

    if (head == null) {
        return newNode;
    }

    Node currNode = head;
    while (currNode.next != null) {
        currNode = currNode.next;
    }

    currNode.next = newNode;
    return head;
}
```

#### Insert in Middle (0-indexed position) — `O(N)`
```java
public static Node insertAtPos(Node head, int data, int pos) {
    if (pos == 0) {
        return insertAtStart(head, data);
    }

    Node newNode = new Node(data);
    Node currNode = head;

    for (int i = 0; i < pos - 1 && currNode != null; i++) {
        currNode = currNode.next;
    }

    if (currNode == null) {
        return head;
    }

    newNode.next = currNode.next;
    currNode.next = newNode;
    return head;
}
```

### 4. Remove Operations

#### Remove at Start — `O(1)`
```java
public static Node deleteAtStart(Node head) {
    if (head == null) {
        return null;
    }
    return head.next;
}
```

#### Remove at End — `O(N)`
```java
public static Node deleteAtEnd(Node head) {
    if (head == null || head.next == null) {
        return null;
    }

    Node currNode = head;
    while (currNode.next.next != null) {
        currNode = currNode.next;
    }

    currNode.next = null;
    return head;
}
```

#### Remove in Middle (0-indexed position) — `O(N)`
```java
public static Node deleteAtPos(Node head, int pos) {
    if (head == null) {
        return null;
    }
    if (pos == 0) {
        return head.next;
    }

    Node currNode = head;
    for (int i = 0; i < pos - 1 && currNode.next != null; i++) {
        currNode = currNode.next;
    }

    if (currNode.next != null) {
        currNode.next = currNode.next.next;
    }
    return head;
}
```

---

## Quick Loop Condition Cheat Sheet

| Operation | Loop Condition | Where `currNode` Stops | Time |
| :--- | :--- | :--- | :---: |
| **Print List** | `while (currNode != null)` | Falls off the end (`null`) | `O(N)` |
| **Insert at Start** | *No loop needed* | Stays at `head` | `O(1)` |
| **Insert at End** | `while (currNode.next != null)` | **Last** node | `O(N)` |
| **Insert in Middle** | `for (int i = 0; i < pos - 1; i++)` | Node **before** target position | `O(N)` |
| **Remove at Start** | *No loop needed* | Moves `head` to `head.next` | `O(1)` |
| **Remove at End** | `while (currNode.next.next != null)` | **Second-to-last** node | `O(N)` |
| **Remove in Middle** | `for (int i = 0; i < pos - 1; i++)` | Node **before** target position | `O(N)` |
