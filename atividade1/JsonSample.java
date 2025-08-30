import java.io.*;

public class JsonSample {
    // Definição dos tokens
    public static final int LBRACE = 301;
    public static final int RBRACE = 302;
    public static final int LBRACKET = 303;
    public static final int RBRACKET = 304;
    public static final int COLON = 305;
    public static final int COMMA = 306;
    public static final int STRING = 307;
    public static final int NUMBER = 308;

    private Yylex lexer;
    public ParserVal yylval;
    private static int laToken;
    private boolean debug = true;

    public JsonSample(Reader r) {
        lexer = new Yylex(r, this);
    }

    private int yylex() {
        int retVal = -1;
        try {
            yylval = new ParserVal(0);
            retVal = lexer.yylex();
        } catch (IOException e) {
            System.err.println("IO Error:" + e);
        }
        return retVal;
    }

    private void verifica(int expected) {
        if (laToken == expected)
            laToken = this.yylex();
        else
            yyerror("Esperado token: " + tokenName(expected) + ", encontrado: " + tokenName(laToken));
    }

    private String tokenName(int token) {
        switch (token) {
            case LBRACE: return "{";
            case RBRACE: return "}";
            case LBRACKET: return "[";
            case RBRACKET: return "]";
            case COLON: return ":";
            case COMMA: return ",";
            case STRING: return "STRING";
            case NUMBER: return "NUMBER";
            default: return "" + (char)token;
        }
    }

    // --------- Métodos do ASDR para JSON ---------
    private void JSON() {
        if (laToken == LBRACE) {
            OBJECT();
        } else if (laToken == LBRACKET) {
            ARRAY();
        } else {
            yyerror("Esperado { ou [ no início do JSON");
        }
    }

    private void OBJECT() {
        verifica(LBRACE);
        if (laToken == STRING) {
            MEMBERS();
        }
        verifica(RBRACE);
    }

    private void MEMBERS() {
        verifica(STRING);
        verifica(COLON);
        VALUE();
        if (laToken == COMMA) {
            verifica(COMMA);
            MEMBERS();
        }
    }

    private void ARRAY() {
        verifica(LBRACKET);
        if (laToken != RBRACKET) {
            ELEMENTS();
        }
        verifica(RBRACKET);
    }

    private void ELEMENTS() {
        VALUE();
        if (laToken == COMMA) {
            verifica(COMMA);
            ELEMENTS();
        }
    }

    private void VALUE() {
        if (laToken == STRING) {
            verifica(STRING);
        } else if (laToken == NUMBER) {
            verifica(NUMBER);
        } else if (laToken == LBRACE) {
            OBJECT();
        } else if (laToken == LBRACKET) {
            ARRAY();
        } else {
            yyerror("Esperado valor JSON");
        }
    }

    // --------- Tratamento de erro ---------
    public void yyerror(String msg) {
        System.err.println("Erro: " + msg);
        System.exit(1);
    }

    // --------- Main para rodar o parser ---------
    public static void main(String[] args) {
        JsonSample parser = null;
        try {
            if (args.length == 0)
                parser = new JsonSample(new InputStreamReader(System.in));
            else
                parser = new JsonSample(new FileReader(args[0]));

            laToken = parser.yylex();
            parser.JSON();

            System.out.println("Sucesso!");
        } catch (Exception e) {
            System.err.println("Erro fatal: " + e.getMessage());
        }
    }
}