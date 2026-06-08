package androidx.compose.ui.text.platform;

import androidx.emoji2.text.EmojiCompat;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class EmojiCompatStatus {
    public static final EmojiCompatStatus INSTANCE = null;
    public static final DefaultImpl delegate;

    static {
        DefaultImpl defaultImpl = new DefaultImpl();
        defaultImpl.loadState = EmojiCompat.isConfigured() ? defaultImpl.getFontLoadState() : null;
        delegate = defaultImpl;
    }
}
