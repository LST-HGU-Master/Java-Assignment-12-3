# 課題 12-3: 文字列の検証と組み立て（GuildCard クラスの拡張）

### 課題の説明
課題 12-1 で作成した `GuildCard` クラスに、会員IDの**形式チェック（バリデーション）**を行うメソッドと、**招待コードを生成する**メソッドの2つを追加しなさい。

`ProgC3.main()` を実行したとき、実行結果のようになるように `GuildCard.java` を拡張しなさい。
なお、どのメソッドを呼び出しても、**元の `rawId` フィールドの値は変更しない**ようにすること。

---

### GuildCard クラスに追加するメンバ

（※課題 12-1 で作成したフィールド `rawId` およびメソッド `getFormattedId()`・`getMaskedId()` はそのまま残すこと）

| メソッド名 | 引数のリスト | 戻り値 | アクセス修飾子 | 処理内容 |
| :--- | :--- | :--- | :--- | :--- |
| `isValidId` | なし | `boolean` | `public` | `getFormattedId()` で整形した文字列が、**「先頭2文字が半角英大文字（`A`〜`Z`）、続く8文字が半角英大文字または数字（`A`〜`Z`, `0`〜`9`）の合計10文字」**という正しいID形式を満たしていれば `true`、そうでなければ `false` を返す。 |
| `getInviteCode` | なし | `String` | `public` | `isValidId()` が `true` の場合は、`getFormattedId()` で整形した文字列を**逆順（反転）**にし、その先頭に `"INV-"` を連結した文字列（例：`"INV-6543DC21BA"`）を返す。`isValidId()` が `false` の場合は、不正なIDであることを示す `"INVALID"` を返す。 |

> **【実装のヒント】**
> * **正規表現による判定（`isValidId`）**：
>   文字列が特定のパターンに一致するか調べるには `String` クラスの `matches(正規表現)` メソッドを使います。
>   「半角英大文字2文字＋半角英数字8文字」を表す正規表現は `"[A-Z]{2}[A-Z0-9]{8}"` です。
> * **文字列の反転と連結（`getInviteCode`）**：
>   `getFormattedId()` で取得した文字列 `id` を後ろのインデックス（`id.length() - 1`）から `0` まで `for` 文で1文字ずつ取り出し、文字列変数に連結していくことで逆順の文字列を作れます。
>   最後に先頭へ `"INV-"` を連結（`"INV-" + rev`）して返しましょう（教科書にある `StringBuilder` を使って反転させても構いません）。

---

### 提出・編集対象ファイル

| ファイル名 | 扱い | 内容 |
| :--- | :--- | :--- |
| `GuildCard.java` | **編集・提出対象** | 課題 12-1 のコードに `isValidId()` と `getInviteCode()` を追加する。 |
| `ProgC3.java` | **変更・提出不要** | 下記のコードをそのまま使用する。 |

---

### ProgC3.java（変更・提出不要）
```java
public class ProgC3 {
    public static void main(String[] args) {
        String[] sampleIds = {
            "ab-12cd-3456",   // 有効なID（整形後: AB12CD3456）
            "12-abcd-3456",   // 無効なID（先頭2文字が数字）
            "ab-123"          // 無効なID（文字数不足）
        };

        for (String id : sampleIds) {
            GuildCard card = new GuildCard();
            card.rawId = id;

            System.out.println("元のID    : " + card.rawId);
            System.out.println("有効判定  : " + card.isValidId());
            System.out.println("招待コード: " + card.getInviteCode());
            System.out.println("---");
        }
    }
}
```

---

### ProgC3.main()の実行結果
```
元のID    : ab-12cd-3456
有効判定  : true
招待コード: INV-6543DC21BA
---
元のID    : 12-abcd-3456
有効判定  : false
招待コード: INVALID
---
元のID    : ab-123
有効判定  : false
招待コード: INVALID
---
```
