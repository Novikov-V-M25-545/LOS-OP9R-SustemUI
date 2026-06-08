package androidx.compose.ui.text.platform;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.emoji2.text.EmojiCompat;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DefaultImpl {
    public State loadState;

    public final State getFontLoadState() {
        EmojiCompat emojiCompat = EmojiCompat.get();
        if (emojiCompat.getLoadState() == 1) {
            return new ImmutableBool(true);
        }
        ParcelableSnapshotMutableState parcelableSnapshotMutableStateMutableStateOf$default = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE);
        DefaultImpl$getFontLoadState$initCallback$1 defaultImpl$getFontLoadState$initCallback$1 = new DefaultImpl$getFontLoadState$initCallback$1();
        defaultImpl$getFontLoadState$initCallback$1.$mutableLoaded = parcelableSnapshotMutableStateMutableStateOf$default;
        defaultImpl$getFontLoadState$initCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        emojiCompat.registerInitCallback(defaultImpl$getFontLoadState$initCallback$1);
        return parcelableSnapshotMutableStateMutableStateOf$default;
    }
}
