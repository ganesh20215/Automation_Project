package constant;

public enum Waits {

    IMPLICIT_WAIT(30),
    EXPLICIT_WAIT(30);

    public int code;

    Waits(int code){
        this.code = code;
    }

    public int getCode(){
        return code;
    }
}
