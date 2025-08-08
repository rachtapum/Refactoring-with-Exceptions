package Lib;
/*
* จะโยน exceptions ก็ต่อเมื่อคืนค่าสำเร็จ
*/
public class ProductNotFoundException extends Exception{

    public ProductNotFoundException(String message ) {
        super(message);
    }
    
}

