package br.com.desafio.cadastro_pessoas.entities.enums;

public enum TipoContato {

    EMAIL(1),
    PHONE(2);

    private int code;

    private TipoContato(int code){
        this.code = code;
    }

    public int getCode(){
        return code;
    }

    public static TipoContato valueOf(int code){
        for (TipoContato value : TipoContato.values()){
            if (value.getCode() == code){
                return value;
            }
        }
        throw  new IllegalArgumentException("Invalid TipoContato code");
    }
}
