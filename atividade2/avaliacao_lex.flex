%%
%public
%class Yylex
%unicode
%line
%char

%{
  private AvaliacaoSample yyparser;
  public Yylex(java.io.Reader r, AvaliacaoSample yyparser) {
    this(r);
    this.yyparser = yyparser;
  }
%}

%integer

WHITE_SPACE=[ \t\r]+

%%

\n                  { return AvaliacaoSample.NEWLINE; }
","                 { return AvaliacaoSample.COMMA; }
"("                 { return AvaliacaoSample.LPAREN; }
")"                 { return AvaliacaoSample.RPAREN; }
[\+\-\*/]           { return AvaliacaoSample.OP; }
[0-9]+              { return AvaliacaoSample.NUMBER; }
[A-Za-z][A-Za-z0-9]? { return AvaliacaoSample.IDENT; }
{WHITE_SPACE}       { /* ignora */ }
. { System.out.println("Erro lexico: caracter invalido: <" + yytext() + ">"); }