JFLEX  = jflex
JAVAC  = javac

# targets:

all: AvaliacaoSample.class

clean:
	rm -f *~ *.class Yylex.java

AvaliacaoSample.class: AvaliacaoSample.java Yylex.java
	$(JAVAC) AvaliacaoSample.java

Yylex.java: avaliacao_lex.flex
	$(JFLEX) avaliacao_lex.flex