import java.io.PrintWriter;
import java.util.Scanner;

public class ArtistList {
    public Node head;
    public Node tail;

    ArtistList(){
        this.head = null;
        this.tail = head;
    }


    public void add(Artist artist){
        Node newNode = new Node(artist);//i added the tail but only used it in this instance
        if(this.head == null){
            this.head = newNode;
            this.tail = newNode;
        }else{
            this.tail.setNext(newNode);
            this.tail = newNode;
        }
    }


    public void printList(){
        Node currentNode = this.head;
        while(currentNode!= null){//goes through the entire LL and prints info
            currentNode.getArtist().printArtistInfo();
            currentNode = currentNode.getNext();
        }
    }



    public void search(){
        Scanner input = new Scanner(System.in);
        System.out.println("Search by:\n1.Name\n2.ID");
        int choice = input.nextInt();
        System.out.println();
        input.nextLine();
        switch(choice){
            case 1:
                System.out.print("Input artist name: ");
                String name = input.nextLine();
                System.out.println();
                Node tempNode = this.head;
               
                while(tempNode != null){//goes through the linke dlis and checks the name
                    if(tempNode.getArtist().getName().toLowerCase().contains(name)){
                        tempNode.getArtist().printArtistInfo();
                        System.out.println();
                        tempNode = tempNode.getNext();
                    }else{
                        tempNode = tempNode.getNext();
                    }
                }
                break;
            case 2:
                System.out.print("Input ID: ");
                boolean correctInput = false;
                Long id = 0L;
                while(!correctInput){//checks if its a long value
                    try{
                        String ID = input.next();
                        id = Long.parseLong(ID);
                        correctInput = true;
                    }
                    catch(Exception e){
                        System.out.println("Incorrect Input. Please enter a valid LONG id.");
                        input.nextLine();
                    }
                }
                Node tempNodeID = this.head;
                while(tempNodeID != null){//goes thorugh the linkes list
                    if(tempNodeID.getArtist().getID()==id){
                        tempNodeID.getArtist().printArtistInfo();
                        System.out.println();
                        tempNodeID = tempNodeID.getNext();
                    }else{
                        tempNodeID = tempNodeID.getNext();
                    }
                }
                break;
            default:
                System.out.println("Error: Invalid Input");
                input.nextLine();
                System.out.println();
        }
    }


    public void insert(){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter new individual's details:");
        
        System.out.print("ID (long): ");
        long id = 0L;
        boolean validId = false;
        while(!validId){//checks if its a long correctly
            String idStr = input.next();
            try{
                id = Long.parseLong(idStr);
                validId = true;
            } catch(Exception e){
                System.out.println("Incorrect Input. Please enter a valid LONG id.");
                input.nextLine();
            }
        }
        input.nextLine();
        
        System.out.print("Name: ");
        String name = input.nextLine();
        
        System.out.print("Age (double): ");// ask for and makes sure its a double age
        double age = 0.0;
        boolean validAge = false;
        while(!validAge){
            String ageStr = input.next();
            try{
                age = Double.parseDouble(ageStr);
                validAge = true;
            } catch(Exception e){
                System.out.println("Incorrect Input. Please enter a valid double for age.");
                input.nextLine();
            }
        }
        input.nextLine();
        
        System.out.print("Talent Specialization: ");
        String talent = input.nextLine();
        
        System.out.print("Enter the index location to insert at: ");
        int index = input.nextInt();
        
        Artist newArtist = new Artist(id, name, age, talent);
        Node newNode = new Node(newArtist);
        
        if(index <= 0 || head == null){//sets new head
            newNode.setNext(head);
            head = newNode;
            if(tail == null){
                tail = newNode;
            }
        } else {
            Node current = head;
            int currentIndex = 0;
            while(current != null && currentIndex < index - 1){// goes to the node just before the insert index
                current = current.getNext();
                currentIndex++;
            }
            if(current == null){// If current is null then put at tail
                tail.setNext(newNode);
                tail = newNode;
            } else {
                newNode.setNext(current.getNext());
                current.setNext(newNode);
                if(current == tail){// Update tail if we inserted at the end.
                    tail = newNode;
                }
            }
        }
        System.out.println();
        System.out.println("inserted");
        System.out.println();
    }


    private Node getNodeAt(int index){// Helper method to get the node at a specific index
        Node current = head;
        int currentIndex = 0;
        
        while(current != null && currentIndex < index){
            current = current.getNext();
            currentIndex++;
        }
        
        return current; // Returns null if index is out of bounds
    }


    public void swap(){
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the first index to swap: ");
        int index1 = input.nextInt();
        
        System.out.print("Enter the second index to swap: ");
        int index2 = input.nextInt();

        Node node1 = getNodeAt(index1);
        Node node2 = getNodeAt(index2);
        
        if(node1 == null || node2 == null){//added because it would break if null
            System.out.println("One or both of the indices are out of bounds.");
            return;
        }
        Artist tempArtist = node1.getArtist();
        node1.setArtist(node2.getArtist());
        node2.setArtist(tempArtist);
        System.out.println();
        System.out.println("swapped");
        System.out.println();
    }


    public void remove(){
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the ID of the artist to remove: ");
        long id = 0L;
        boolean validId = false;
        while(!validId){//checks if it is a long correctly
            String idStr = input.next();
            try{
                id = Long.parseLong(idStr);
                validId = true;
            } catch(Exception e){
                System.out.println("Incorrect Input. Please enter a valid LONG id.");
                input.nextLine();
            }
        }

        if(this.head.getArtist().getID() == id){// If the head node is the one removed
            this.head = this.head.getNext();
            System.out.println();
            System.out.println("Artist removed successfully.");
            System.out.println();
            return;
        }

        Node currentNode = this.head;
        Node previousNode = null;
        while(currentNode != null){// goes through the list and finds the node to remove
            if(currentNode.getArtist().getID() == id){
                previousNode.setNext(currentNode.getNext());
                if(currentNode == this.tail){ // If it's the last node
                    this.tail = previousNode;
                }
                System.out.println();
                System.out.println("Artist removed successfully.");
                System.out.println();
                return;
            }
            previousNode = currentNode;
            currentNode = currentNode.getNext();
        }
        System.out.println();
        System.out.println("No artist found with the given ID.");// If the ID is not found
        System.out.println();
    }


    public void specTal(){
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the talent specialization:");
        String specialization = input.nextLine();
        System.out.println();

        Node currentNode = this.head;
        boolean found = false;
        
        while(currentNode != null){// go through the linked list and search for artists with the talent and prints them
            if(currentNode.getArtist().getTalent().equalsIgnoreCase(specialization)){
                currentNode.getArtist().printArtistInfo();
                System.out.println();
                found = true;
            }
            currentNode = currentNode.getNext();
        }
        
        if(!found){// If no artist with the specialization is found
            System.out.println();
            System.out.println("No artists found with this talent specialization");
            System.out.println();
        }
    }


    public void export(){
        try (PrintWriter writer = new PrintWriter("output.txt")) {//writes in a file
            Node currentNode = this.head;
            
            while (currentNode != null) {// Traverse the linked list while getting all artist info and in the same format
                Artist artist = currentNode.getArtist();
                writer.println(artist.getID());// Writing each artist's details (ID, Name, Age, Talent)
                writer.println(artist.getName()); 
                writer.println(artist.getAge()); 
                writer.println(artist.getTalent());  
                
                currentNode = currentNode.getNext();
            }
            System.out.println();
            System.out.println("exported");
            System.out.println();
        }catch (Exception e) {
            e.printStackTrace();
        }
    }
}