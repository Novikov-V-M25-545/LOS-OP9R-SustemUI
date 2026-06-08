package androidx.emoji2.text;

import androidx.emoji2.text.EmojiCompat;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class EmojiCompat$InitWithExecutor$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ EmojiCompat.InitWithExecutor f$0;
    public /* synthetic */ Throwable f$1;

    @Override // java.lang.Runnable
    public final void run() {
        this.f$0.mInitCallback.onFailed();
    }
}
