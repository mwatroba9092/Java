error id: file://<WORKSPACE>/rpnproject/src/test/java/RpnCalculatorTest.java
file://<WORKSPACE>/rpnproject/src/test/java/RpnCalculatorTest.java
### com.thoughtworks.qdox.parser.ParseException: syntax error @[1,1]

error in qdox parser
file content:
```java
offset: 1
uri: file://<WORKSPACE>/rpnproject/src/test/java/RpnCalculatorTest.java
text:
```scala
p@@ackage ;



class RpnCalculatorTest {

    private RpnCalculator calculator;

    @BeforeEach
    void setUp() {
        // Przed każdym testem tworzymy nowy, czysty kalkulator
        calculator = new RpnCalculator();
    }

    @Test
    void shouldEvaluateSingleNumber() {
        // Jeśli podamy tylko liczbę, kalkulator powinien po prostu ją zwrócić
        int result = calculator.evaluate("5");
        assertEquals(5, result, "Pojedyncza liczba powinna zwrócić samą siebie");
    }

    @Test
    void shouldEvaluateSimpleAddition() {
        // 2 3 + oznacza 2 + 3
        int result = calculator.evaluate("2 3 +");
        assertEquals(5, result, "2 3 + powinno dać 5");
    }

    @Test
    void shouldEvaluateSimpleSubtraction() {
        // W RPN kolejność ma znaczenie: 5 2 - oznacza 5 - 2
        int result = calculator.evaluate("5 2 -");
        assertEquals(3, result, "5 2 - powinno dać 3");
    }

    @Test
    void shouldEvaluateSimpleMultiplication() {
        // 4 3 * oznacza 4 * 3
        int result = calculator.evaluate("4 3 *");
        assertEquals(12, result, "4 3 * powinno dać 12");
    }

    @Test
    void shouldEvaluateComplexExpression() {
        // (2 + 3) * 5 w notacji RPN to: 2 3 + 5 *
        int result = calculator.evaluate("2 3 + 5 *");
        assertEquals(25, result, "2 3 + 5 * powinno dać 25");
    }

    @Test
    void shouldEvaluateSimpleDivision() {
        // 10 / 2 = 5
        assertEquals(5, calculator.evaluate("10 2 /"));
    }

    @Test
    void shouldThrowExceptionOnDivisionByZero() {
        assertThrows(ArithmeticException.class, () -> {
            calculator.evaluate("10 0 /");
        });
    }
}
```

```



#### Error stacktrace:

```
com.thoughtworks.qdox.parser.impl.Parser.yyerror(Parser.java:2025)
	com.thoughtworks.qdox.parser.impl.Parser.yyparse(Parser.java:2147)
	com.thoughtworks.qdox.parser.impl.Parser.parse(Parser.java:2006)
	com.thoughtworks.qdox.library.SourceLibrary.parse(SourceLibrary.java:232)
	com.thoughtworks.qdox.library.SourceLibrary.parse(SourceLibrary.java:190)
	com.thoughtworks.qdox.library.SourceLibrary.addSource(SourceLibrary.java:94)
	com.thoughtworks.qdox.library.SourceLibrary.addSource(SourceLibrary.java:89)
	com.thoughtworks.qdox.library.SortedClassLibraryBuilder.addSource(SortedClassLibraryBuilder.java:162)
	com.thoughtworks.qdox.JavaProjectBuilder.addSource(JavaProjectBuilder.java:174)
	scala.meta.internal.mtags.JavaMtags.indexRoot(JavaMtags.scala:49)
	scala.meta.internal.metals.SemanticdbDefinition$.foreachWithReturnMtags(SemanticdbDefinition.scala:99)
	scala.meta.internal.metals.Indexer.indexSourceFile(Indexer.scala:560)
	scala.meta.internal.metals.Indexer.$anonfun$reindexWorkspaceSources$3(Indexer.scala:691)
	scala.meta.internal.metals.Indexer.$anonfun$reindexWorkspaceSources$3$adapted(Indexer.scala:688)
	scala.collection.IterableOnceOps.foreach(IterableOnce.scala:630)
	scala.collection.IterableOnceOps.foreach$(IterableOnce.scala:628)
	scala.collection.AbstractIterator.foreach(Iterator.scala:1313)
	scala.meta.internal.metals.Indexer.reindexWorkspaceSources(Indexer.scala:688)
	scala.meta.internal.metals.MetalsLspService.$anonfun$onChange$2(MetalsLspService.scala:940)
	scala.runtime.java8.JFunction0$mcV$sp.apply(JFunction0$mcV$sp.scala:18)
	scala.concurrent.Future$.$anonfun$apply$1(Future.scala:691)
	scala.concurrent.impl.Promise$Transformation.run(Promise.scala:500)
	java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1144)
	java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:642)
	java.base/java.lang.Thread.run(Thread.java:1583)
```
#### Short summary: 

QDox parse error in file://<WORKSPACE>/rpnproject/src/test/java/RpnCalculatorTest.java