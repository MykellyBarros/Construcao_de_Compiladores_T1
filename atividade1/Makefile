JFLEX  = jflex
JAVAC  = javac

# targets:

all: JsonSample.class

clean:
	rm -f *~ *.class Yylex.java

JsonSample.class: JsonSample.java Yylex.java
	$(JAVAC) JsonSample.java

Yylex.java: json_lex.flex
	$(JFLEX) json_lex.flex