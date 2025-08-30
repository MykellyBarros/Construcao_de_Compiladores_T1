import java.io.*;

public class AvaliacaoSample {
    // Definição dos tokens
    public static final int NEWLINE = 301;
    public static final int COMMA = 302;
    public static final int LPAREN = 303;
    public static final int RPAREN = 304;
    public static final int OP = 305;
    public static final int NUMBER = 306;
    public static final int IDENT = 307;

    private Yylex lexer;
    public ParserVal yylval;
    private static int laToken;

    public AvaliacaoSample(Reader r) {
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
            case NEWLINE: return "NEWLINE";
            case COMMA: return ",";
            case LPAREN: return "(";
            case RPAREN: return ")";
            case OP: return "OP";
            case NUMBER: return "NUMBER";
            case IDENT: return "IDENT";
            default: return "" + (char)token;
        }
    }

    // --------- Métodos do ASDR ---------
    // Arq --> Lid NEWLINE Formula NEWLINE TipoSubstituicao NEWLINE Substituicao
    private void Arq() {
        Lid();
        verifica(NEWLINE);
        Formula();
        verifica(NEWLINE);
        TipoSubstituicao();
        verifica(NEWLINE);
        Substituicao();
    }

    // Lid --> ident , Lid | ident
    private void Lid() {
        verifica(IDENT);
        if (laToken == COMMA) {
            verifica(COMMA);
            Lid();
        }
    }

    // Formula --> ( Formula operador Formula ) | numero | ident
    private void Formula() {
        if (laToken == LPAREN) {
            verifica(LPAREN);
            Formula();
            verifica(OP);
            Formula();
            verifica(RPAREN);
        } else if (laToken == NUMBER) {
            verifica(NUMBER);
        } else if (laToken == IDENT) {
            verifica(IDENT);
        } else {
            yyerror("Esperado formula: (, número ou identificador");
        }
    }

    // TipoSubstituicao --> numero
    private void TipoSubstituicao() {
        verifica(NUMBER);
    }

    // Substituicao --> ident
    private void Substituicao() {
        verifica(IDENT);
    }

    // --------- Tratamento de erro ---------
    public void yyerror(String msg) {
        System.err.println("Erro: " + msg);
        System.exit(1);
    }

    // --------- Main para rodar o parser ---------
    public static void main(String[] args) {
        AvaliacaoSample parser = null;
        try {
            if (args.length == 0)
                parser = new AvaliacaoSample(new InputStreamReader(System.in));
            else
                parser = new AvaliacaoSample(new FileReader(args[0]));

            laToken = parser.yylex();
            parser.Arq();

            System.out.println("Sucesso!");
        } catch (Exception e) {
            System.err.println("Erro fatal: " + e.getMessage());
        }
    }
}