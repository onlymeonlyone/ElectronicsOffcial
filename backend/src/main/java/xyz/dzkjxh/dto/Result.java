package xyz.dzkjxh.dto;

public class Result {
    private int code;
    private String message;
    private Object data;

    private Result() {}   // 不让外部直接 new

    public static Result success(Object data) {
        Result result = new Result();
        result.code = 200;
        result.message = "ok";
        result.data = data;
        return result;
    }

    public static Result error(String message) {
        // 返回 code=400, message=传入的message, data=null
        Result result = new Result();
        result.code = 400;
        result.message = message;
        result.data = null;
        return result;
    }

    // getter/setter
    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Object getData() {
        return data;
    }

    public void setData(Object data) {
        this.data = data;
    }
}