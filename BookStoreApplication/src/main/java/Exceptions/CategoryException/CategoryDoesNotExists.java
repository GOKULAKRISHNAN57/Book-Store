package Exceptions.CategoryException;

public class CategoryDoesNotExists extends RuntimeException{

    public CategoryDoesNotExists(String exception){
        super("Category Does Not Exists");
    }

}
