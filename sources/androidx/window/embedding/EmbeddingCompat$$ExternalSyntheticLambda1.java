package androidx.window.embedding;

import androidx.core.app.NotificationCompat$Builder$$ExternalSyntheticOutline0;
import androidx.window.embedding.ExtensionEmbeddingBackend;
import androidx.window.reflection.Consumer2;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class EmbeddingCompat$$ExternalSyntheticLambda1 implements Consumer2 {
    public /* synthetic */ ExtensionEmbeddingBackend.EmbeddingCallbackImpl f$0;
    public /* synthetic */ EmbeddingCompat f$1;

    @Override // androidx.window.reflection.Consumer2
    public final void accept(Object obj) {
        ExtensionEmbeddingBackend.EmbeddingCallbackImpl embeddingCallbackImpl = this.f$0;
        this.f$1.adapter.translate((List) obj);
        Iterator it = embeddingCallbackImpl.this$0.splitChangeCallbacks.iterator();
        if (it.hasNext()) {
            throw NotificationCompat$Builder$$ExternalSyntheticOutline0.m(it);
        }
    }
}
