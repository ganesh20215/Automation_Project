package constant;

public enum Browsers {

    CHROME("chrome"),
    EDGE("edge"),
    FIREFOX("firefox");

    String code;

    Browsers(String code) {
        this.code = code;
    }

    public String getCode(){
        return code;
    }
}
