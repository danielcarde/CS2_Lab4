import java.io.File;
import java.util.Scanner;

public class Runner {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
       
        File file = pickFile();
        ArtistList artistList = linkedList(file);
     

        boolean exit = false;

        while(!exit){
            printMenu();
            int choice = input.nextInt();
            System.out.println();
            switch(choice){//gives user choice to pick and if its not in the range it loops it untiol exit
                case 1:
                    artistList.printList();
                    break;
                case 2:
                    artistList.search();
                    break;
                case 3:
                    artistList.insert();
                    break;
                case 4:
                    artistList.swap();
                    break;
                case 5:
                    artistList.remove();
                    break;
                case 6:
                    artistList.specTal();
                    break;
                case 7:
                    artistList.export();
                    break;
                case 8:
                    System.out.println("Exiting Program");
                    exit = true;
                    break;
                default:
                    System.out.println("Error: Invalid Input");
					input.nextLine();
					System.out.println();
            }
        }

    }
    public static File pickFile(){//runs to pick file
        Scanner input = new Scanner(System.in);
        System.out.print("Input File Name: ");
        String fileName = input.nextLine();
        File file = new File(fileName);
        return file;
    }
    public static int amountLines(File fileName){//determins how long the iArr is going to be
    	int amountLines = 0;	
        try{
			Scanner fileReader = new Scanner(fileName);
			while(fileReader.hasNextLine()){//counts how long the i array needs to be by counting the amount of lines in the txt file
				amountLines++;
				fileReader.nextLine();
			}
		}
		catch (Exception e){
			e.printStackTrace();
		}
       return amountLines;
    }
    public static ArtistList linkedList(File fileName){
        ArtistList artistList = new ArtistList();
        try{
            Scanner fileReader = new Scanner(fileName);
            for(int j =0;j<(amountLines(fileName)/4);j++){//loops through the entire file
                Artist currArtist = new Artist();
                for(int i=0;i<=3;i++){//for every three lines it sets the values
                    if(i==0){
                        String idS = fileReader.nextLine();
                        long id = Long.parseLong(idS);
                        currArtist.setID(id);
                    }
                    if(i==1){
                        String name = fileReader.nextLine();
                        currArtist.setName(name);
                    }
                    if(i==2){
                        String ageInt = fileReader.nextLine();
                        double age = Double.parseDouble(ageInt);
                        currArtist.setAge(age);
                    }
                    if(i==3){
                        String talent = fileReader.nextLine();
                        currArtist.setTalent(talent);
                    }
                }
                artistList.add(currArtist);
            }
        }
        catch(Exception e){
            e.printStackTrace();
        }
        return artistList;
    }
    public static void printMenu(){//prints the menu
        System.out.println("Choose Operation");

        System.out.println("1. Print list material");
        System.out.println("2. Search for person");
        System.out.println("3. Insert new person");
        System.out.println("4. Swap people location");
        System.out.println("5. Remove artist");
        System.out.println("6. List by talent");
        System.out.println("7. Export");
        System.out.println("8. exit");
    }
    
}
