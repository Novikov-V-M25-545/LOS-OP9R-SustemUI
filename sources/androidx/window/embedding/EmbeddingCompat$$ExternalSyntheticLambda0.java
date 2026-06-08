package androidx.window.embedding;

import androidx.core.app.NotificationCompat$Builder$$ExternalSyntheticOutline0;
import androidx.window.embedding.ExtensionEmbeddingBackend;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class EmbeddingCompat$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ ExtensionEmbeddingBackend.EmbeddingCallbackImpl f$0;
    public /* synthetic */ EmbeddingCompat f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ExtensionEmbeddingBackend.EmbeddingCallbackImpl embeddingCallbackImpl = this.f$0;
        EmbeddingCompat embeddingCompat = this.f$1;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : (List) obj) {
            if (obj2 instanceof androidx.window.extensions.embedding.SplitInfo) {
                arrayList.add(obj2);
            }
        }
        embeddingCompat.adapter.translate(arrayList);
        Iterator it = embeddingCallbackImpl.this$0.splitChangeCallbacks.iterator();
        if (it.hasNext()) {
            throw NotificationCompat$Builder$$ExternalSyntheticOutline0.m(it);
        }
        return Unit.INSTANCE;
    }
}
