import static org.junit.jupiter.api.Assertions.*;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.junit.jupiter.api.Test;

/**
 * 課題 12-3 GuildCard クラス 拡張機能（isValidId / getInviteCode）単体テスト
 * 
 * @version (20261204)
 */
public class GuildCardTest {

    /**
     * 課題 12-1 の基本機能（rawId / getFormattedId / getMaskedId）が維持されているかの検証
     */
    @Test
    public void testBaseFeaturesPreserved() {
        try {
            Field rawId = GuildCard.class.getDeclaredField("rawId");
            assertEquals(String.class, rawId.getType(),
                "GuildCardクラスのフィールド rawId の型は String にしてください!");

            Method getFormattedId = GuildCard.class.getMethod("getFormattedId");
            Method getMaskedId = GuildCard.class.getMethod("getMaskedId");

            GuildCard card = new GuildCard();
            assertEquals("", rawId.get(card),
                "GuildCardクラスのフィールド rawId の初期値は空文字列 \"\" にしてください!");

            rawId.set(card, "ab-12cd-3456");
            assertEquals("AB12CD3456", getFormattedId.invoke(card),
                "課題 12-1 で実装した getFormattedId() の動作が壊れています!");
            assertEquals("******3456", getMaskedId.invoke(card),
                "課題 12-1 で実装した getMaskedId() の動作が壊れています!");
        } catch (NoSuchFieldException e) {
            fail("GuildCardクラスにフィールド rawId が定義されていません!");
        } catch (NoSuchMethodException e) {
            fail("課題 12-1 のメソッド（getFormattedId / getMaskedId）が見つかりません!");
        } catch (IllegalAccessException e) {
            fail("GuildCardクラスのメンバにアクセスできません（private になっていないか確認してください）!");
        } catch (InvocationTargetException e) {
            fail("既存メソッドの実行中に例外が発生しました: " + e.getCause());
        }
    }

    /**
     * public boolean isValidId() の正常系（有効なIDパターン）および rawId 不変性の検証
     */
    @Test
    public void testIsValidIdTrueCases() {
        try {
            Field rawId = GuildCard.class.getDeclaredField("rawId");
            Method isValidId = GuildCard.class.getMethod("isValidId");
            assertEquals(boolean.class, isValidId.getReturnType(),
                "isValidId() の戻り値型は boolean にしてください!");

            GuildCard card = new GuildCard();

            // ハイフン・小文字混在の有効ID（整形後: AB12CD3456）
            rawId.set(card, "ab-12cd-3456");
            assertEquals(true, isValidId.invoke(card),
                "\"ab-12cd-3456\"（整形後 \"AB12CD3456\"）は有効なIDのため true を返す必要があります!");
            assertEquals("ab-12cd-3456", rawId.get(card),
                "isValidId() の呼び出しによって元のフィールド rawId が変更されています!");

            // ハイフンなし・すべて英大文字の有効ID（10文字）
            rawId.set(card, "ZZ99999999");
            assertEquals(true, isValidId.invoke(card),
                "\"ZZ99999999\" は有効なIDのため true を返す必要があります!");

            // すべて英字10文字の有効ID
            rawId.set(card, "abcdefghij");
            assertEquals(true, isValidId.invoke(card),
                "\"abcdefghij\"（整形後 \"ABCDEFGHIJ\"）は有効なIDのため true を返す必要があります!");
        } catch (NoSuchFieldException e) {
            fail("GuildCardクラスにフィールド rawId が定義されていません!");
        } catch (NoSuchMethodException e) {
            fail("GuildCardクラスに public boolean isValidId() が定義されていません!");
        } catch (IllegalAccessException e) {
            fail("GuildCardクラスのメンバにアクセスできません!");
        } catch (InvocationTargetException e) {
            fail("isValidId() の実行中に例外が発生しました: " + e.getCause());
        }
    }

    /**
     * public boolean isValidId() の異常系（無効なIDパターン）の検証
     */
    @Test
    public void testIsValidIdFalseCases() {
        try {
            Field rawId = GuildCard.class.getDeclaredField("rawId");
            Method isValidId = GuildCard.class.getMethod("isValidId");

            GuildCard card = new GuildCard();

            // 1. 先頭2文字に数字が含まれる（整形後: 12ABCD3456）
            rawId.set(card, "12-abcd-3456");
            assertEquals(false, isValidId.invoke(card),
                "先頭2文字が英字でない \"12-abcd-3456\" は false を返す必要があります!");

            // 2. 2文字目が数字（整形後: A1BCDE2345）
            rawId.set(card, "A1BCDE2345");
            assertEquals(false, isValidId.invoke(card),
                "2文字目が数字の \"A1BCDE2345\" は false を返す必要があります!");

            // 3. 文字数不足（9文字: AB1234567）
            rawId.set(card, "ab-123-4567");
            assertEquals(false, isValidId.invoke(card),
                "整形後9文字の \"ab-123-4567\" は false を返す必要があります!");

            // 4. 文字数超過（11文字: AB123456789）
            rawId.set(card, "ab-1234-56789");
            assertEquals(false, isValidId.invoke(card),
                "整形後11文字の \"ab-1234-56789\" は false を返す必要があります!");

            // 5. 記号・スペース混入（整形後: AB12_34567）
            rawId.set(card, "ab-12_34-567");
            assertEquals(false, isValidId.invoke(card),
                "英数字以外の記号を含む \"ab-12_34-567\" は false を返す必要があります!");

            // 6. 空文字列
            rawId.set(card, "");
            assertEquals(false, isValidId.invoke(card),
                "空文字列 \"\" のときは false を返す必要があります!");
        } catch (NoSuchFieldException e) {
            fail("GuildCardクラスにフィールド rawId が定義されていません!");
        } catch (NoSuchMethodException e) {
            fail("GuildCardクラスに public boolean isValidId() が定義されていません!");
        } catch (IllegalAccessException e) {
            fail("GuildCardクラスのメンバにアクセスできません!");
        } catch (InvocationTargetException e) {
            fail("isValidId() の実行中に例外が発生しました: " + e.getCause());
        }
    }

    /**
     * public String getInviteCode() の検証（有効ID時の反転＋接頭辞付与、無効ID時の "INVALID"）
     */
    @Test
    public void testGetInviteCode() {
        try {
            Field rawId = GuildCard.class.getDeclaredField("rawId");
            Method getInviteCode = GuildCard.class.getMethod("getInviteCode");
            assertEquals(String.class, getInviteCode.getReturnType(),
                "getInviteCode() の戻り値型は String にしてください!");

            GuildCard card = new GuildCard();

            // 1. 有効なID（"ab-12cd-3456" -> 整形後 "AB12CD3456" -> 反転 "6543DC21BA" -> "INV-6543DC21BA"）
            rawId.set(card, "ab-12cd-3456");
            assertEquals("INV-6543DC21BA", getInviteCode.invoke(card),
                "有効なID \"ab-12cd-3456\" に対する getInviteCode() は \"INV-6543DC21BA\" を返す必要があります!");
            assertEquals("ab-12cd-3456", rawId.get(card),
                "getInviteCode() の呼び出しによって元のフィールド rawId が変更されています!");

            // 2. 別の有効なID（"gh-0001-xy99" -> 整形後 "GH0001XY99" -> "INV-99YX1000HG"）
            rawId.set(card, "gh-0001-xy99");
            assertEquals("INV-99YX1000HG", getInviteCode.invoke(card),
                "有効なID \"gh-0001-xy99\" に対する getInviteCode() の結果が不正です!");

            // 3. 無効なID（先頭数字）
            rawId.set(card, "12-abcd-3456");
            assertEquals("INVALID", getInviteCode.invoke(card),
                "無効なID \"12-abcd-3456\" に対する getInviteCode() は \"INVALID\" を返す必要があります!");

            // 4. 無効なID（文字数不足）
            rawId.set(card, "ab-123");
            assertEquals("INVALID", getInviteCode.invoke(card),
                "無効なID \"ab-123\" に対する getInviteCode() は \"INVALID\" を返す必要があります!");
        } catch (NoSuchFieldException e) {
            fail("GuildCardクラスにフィールド rawId が定義されていません!");
        } catch (NoSuchMethodException e) {
            fail("GuildCardクラスに public String getInviteCode() が定義されていません!");
        } catch (IllegalAccessException e) {
            fail("GuildCardクラスのメンバにアクセスできません!");
        } catch (InvocationTargetException e) {
            fail("getInviteCode() の実行中に例外が発生しました: " + e.getCause());
        }
    }
}