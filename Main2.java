import java.util.*;

class Main2{
    public static void main(String[] args){
        

        List<Integer> al = Arrays.asList(10,1,2,3,3,4,5,6);

        al.stream()
        .sorted()
        .distinct()
        .map(n->n*n)
        .forEach(System.out::println);

        String[] str ={"Pratik","Pavan","Sarthak","Sahil","Ashish","Somesh","Vivek","Pratik", "Rushi"};
        
        Arrays.stream(str)
        .distinct()
        .sorted()
        // .filter((name)->{
        //     return name.startsWith("P");
            
        // })
        // .filter(name -> name.endsWith("h"))
        .filter(name->(name.length() ==6))
        .map(name ->name+" MCA")
        .forEach(System.out::println);


    }
}