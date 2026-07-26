package Exceptions.CategoryException;

public class CategoryAlreadyExistsException extends RuntimeException{

    public CategoryAlreadyExistsException(String name){
        super(name);
    }

}
