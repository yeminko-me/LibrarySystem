# 図書館システム (Library System)

Java Swing を使用した図書館の貸出・返却管理デスクトップアプリケーション。
MySQL をデータベースとして使用し、日本語のテーブル・カラム名で管理します。

## 機能

- **ログイン** — ユーザー名とパスワードでログイン。権限に応じて画面遷移
- **管理者画面 (AdminForm)**
  - ユーザー一覧の表示
  - ユーザー登録 (ユーザー名・パスワード・権限)
  - 図書一覧の表示 (貸出状況含む)
  - 図書登録 (図書名・作家名・出版年月日)
- **貸出・返却画面 (BorrowReturnForm)**
  - 図書一覧の表示
  - 貸出 (貸出中でない図書を選択して貸出)
  - 返却 (借りた本人のみ返却可能)

## 技術スタック

| 項目 | 使用技術 |
|------|----------|
| 言語 | Java 25 |
| GUI | Swing (JFrame, GroupLayout) |
| DB | MySQL 8.4 |
| JDBC | MySQL Connector/J 8.0.32 |
| ビルド | Maven |

## データベースセットアップ

1. MySQL を起動
2. `database_ddl.sql` を実行してデータベース・テーブル・サンプルデータを作成
   ```
   mysql -u root -p < database_ddl.sql
   ```

### DB 接続情報

- **データベース名**: `図書館システム`
- **ユーザー**: `root`
- **パスワード**: `C@s38vxuaj`
- **接続URL**: `jdbc:mysql://localhost:3306/図書館システム?characterEncoding=UTF-8`

### サンプルアカウント

| ユーザー名 | パスワード | 権限 |
|-----------|-----------|------|
| admin01 | admin123 | 管理者 |
| yamada | user123 | 一般ユーザー |
| tanaka | user456 | 一般ユーザー |

## ビルドと実行

```bash
# ビルド
mvn clean package -DskipTests

# 実行 (fat JAR)
java -jar target/LibrarySystem-1.0-SNAPSHOT-jar-with-dependencies.jar
```

または `run.bat` をダブルクリック。

## プロジェクト構成

```
LibrarySystem/
├── pom.xml
├── database_ddl.sql
├── run.bat
├── src/main/java/librarysystem/
│   ├── LibrarySystem.java          # エントリポイント
│   ├── model/
│   │   ├── User.java               # ユーザーエンティティ
│   │   └── BookManagement.java     # 図書エンティティ
│   ├── dao/
│   │   ├── UserDAO.java            # ユーザーDAO
│   │   └── BookManagementDAO.java  # 図書DAO
│   ├── ui/
│   │   ├── LoginForm.java          # ログイン画面
│   │   ├── AdminForm.java          # 管理者画面
│   │   └── BorrowReturnForm.java   # 貸出・返却画面
│   └── util/
│       └── DBConnection.java       # DB接続ユーティリティ
```

## 注意事項

- MySQL がローカルホストで動作している必要があります
- 日本語のデータベース名・テーブル名・カラム名を使用しているため、MySQL の文字コード設定が `utf8mb4` であることを確認してください
