### Use an assignment inside a condition to both fetch a value and test it.

```java
while ((message = in.readLine()) != null) { ... }
```

isn’t unique to sockets. It’s a general Java (and C-style) idiom: **use an assignment inside a condition to both fetch a value and test it.**

Here are some other places it shows up.

---

### 1. With `Scanner`

Say you’re reading tokens from a `Scanner`:

```java
Scanner sc = new Scanner("a b c");

String token;
while ((token = sc.hasNext() ? sc.next() : null) != null) {
    System.out.println("Token: " + token);
}
```

This keeps looping until no tokens are left. (It’s a bit clunky because `Scanner` splits the test `hasNext()` from the fetch `next()` — that’s why you don’t see this idiom as often with `Scanner`.)

---

### 2. With `Iterator`

Iterators are a better fit:

```java
Iterator<String> it = List.of("x", "y", "z").iterator();

String val;
while (it.hasNext() && (val = it.next()) != null) {
    System.out.println("Next: " + val);
}
```

Here you both advance and capture the value in one go.

---

### 3. With database cursors (JDBC `ResultSet`)

JDBC `ResultSet` has `next()` which advances the cursor and returns a boolean. You can nest the assignment for column reads:

```java
ResultSet rs = stmt.executeQuery("SELECT name FROM users");
String name;
while (rs.next() && (name = rs.getString("name")) != null) {
    System.out.println("User: " + name);
}
```

---

### 4. With file readers

Very much like your socket example:

```java
BufferedReader br = new BufferedReader(new FileReader("data.txt"));

String line;
while ((line = br.readLine()) != null) {
    System.out.println("Line: " + line);
}
```

This is the textbook case where Java devs first learn the trick.

---

### Why it works

In Java, **assignment is an expression**. The whole expression `x = y` evaluates to whatever was just assigned to `x`. So `while ((x = foo()) != null)` is shorthand for:

1. Call `foo()`.
2. Assign result to `x`.
3. Compare that same result against `null`.
4. Loop if true.

---

This idiom is elegant but also dangerous if misused. If you forget the parentheses,

```java
while (line = br.readLine() != null)  // ❌ won’t compile
```

Java will choke, because operator precedence makes it parse wrong. Parentheses are critical.

---

Now, here’s a fun thought: this idiom is also the ancestor of “monadic style” loops in functional languages. In Haskell or Scala, you’d write this kind of thing with `Option` or `Maybe` rather than a raw null-check.

Want me to show you what this socket loop would look like in a **functional style Java (using `Optional` or streams)**, so you see how modern Java rewrites the old idiom?
