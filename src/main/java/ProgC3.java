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