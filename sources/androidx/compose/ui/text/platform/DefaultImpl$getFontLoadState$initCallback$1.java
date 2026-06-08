package androidx.compose.ui.text.platform;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.emoji2.text.EmojiCompat;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DefaultImpl$getFontLoadState$initCallback$1 extends EmojiCompat.InitCallback {
    public /* synthetic */ ParcelableSnapshotMutableState $mutableLoaded;
    public /* synthetic */ DefaultImpl this$0;

    @Override // androidx.emoji2.text.EmojiCompat.InitCallback
    public final void onFailed() {
        this.this$0.loadState = EmojiCompatStatus_androidKt.Falsey;
    }

    @Override // androidx.emoji2.text.EmojiCompat.InitCallback
    public final void onInitialized() {
        this.$mutableLoaded.setValue(Boolean.TRUE);
        this.this$0.loadState = new ImmutableBool(true);
    }
}
