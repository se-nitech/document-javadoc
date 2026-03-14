# Dockerでjavadocを利用

起動

```bash
docker compose build
docker compose up -d
```

コードのビルド

```bash
docker compose exec myjava javac Main.java Compute.java AddOrMult.java
```

加算（2 + 3 = 5）

```bash
docker compose exec myjava java Main 2 3 add
```

乗算（2 \* 3 = 6）

```bash
docker compose exec myjava java Main 2 3 mult
```

javadocでドキュメントのビルド

```bash
docker compose exec myjava javadoc -d docs Main.java Compute.java AddOrMult.java
```

停止

```bash
docker compose down
```
