
package Lib;
/*
* จะโยน exceptions ก็ต่อเมื่อคืนค่าสำเร็จ
*/
public class InvalidOperationException extends Exception{
    
    public InvalidOperationException(String message) {
        super(message);
    }
}