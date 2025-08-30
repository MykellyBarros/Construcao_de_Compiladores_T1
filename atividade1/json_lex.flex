%%
%public
%class Yylex
%unicode
%line
%char

%{
  private JsonSample yyparser;
  public Yylex(java.io.Reader r, JsonSample yyparser) {
    this(r);
    this.yyparser = yyparser;
  }
%}

%integer

WHITE_SPACE=[ \t\r\n]+

%%

"{"         { return JsonSample.LBRACE; }
"}"         { return JsonSample.RBRACE; }
"["         { return JsonSample.LBRACKET; }
"]"         { return JsonSample.RBRACKET; }
":"         { return JsonSample.COLON; }
","         { return JsonSample.COMMA; }
\"([^\"\\]|\\.)*\"   { return JsonSample.STRING; }
[0-9]+(\.[0-9]+)?    { return JsonSample.NUMBER; }
{WHITE_SPACE}        { /* ignora */ }
. { System.out.println("Erro lexico: caracter invalido: <" + yytext() + ">"); }