package androidx.window.embedding;

import androidx.window.embedding.ExtensionEmbeddingBackend;
import androidx.window.reflection.Consumer2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ActivityStackConsumer implements Consumer2 {
    public EmbeddingAdapter adapter;
    public ExtensionEmbeddingBackend.EmbeddingCallbackImpl callback;

    @Override // androidx.window.reflection.Consumer2
    public final void accept(Object obj) {
        List list = (List) obj;
        ExtensionEmbeddingBackend.EmbeddingCallbackImpl embeddingCallbackImpl = this.callback;
        EmbeddingAdapter embeddingAdapter = this.adapter;
        embeddingAdapter.getClass();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(embeddingAdapter.translate$window_release((androidx.window.extensions.embedding.ActivityStack) it.next()));
        }
        embeddingCallbackImpl.getClass();
    }
}
