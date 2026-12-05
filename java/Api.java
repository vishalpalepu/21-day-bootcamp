class ApiResponse<T>{
    private boolean suc;
    private T data;

    public ApiResponse(boolean suc, T data){
        this.suc = suc;
        this.data = data;
    }

    public T getdata(){
        return data;
    }
}

class Api{
    public static void main(String []args){
        ApiResponse<Integer> res = new ApiResponse<>(true , 12);
        System.out.println(res.getdata());
    }
}