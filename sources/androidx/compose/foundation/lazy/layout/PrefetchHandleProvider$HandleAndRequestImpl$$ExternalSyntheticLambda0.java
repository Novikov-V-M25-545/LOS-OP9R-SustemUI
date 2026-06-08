package androidx.compose.foundation.lazy.layout;

import androidx.compose.ui.node.TraversableNode;
import androidx.compose.ui.node.TraversableNode$Companion$TraverseDescendantsAction;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class PrefetchHandleProvider$HandleAndRequestImpl$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Ref$ObjectRef f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Ref$ObjectRef ref$ObjectRef = this.f$0;
        LazyLayoutPrefetchState lazyLayoutPrefetchState = ((TraversablePrefetchStateNode) ((TraversableNode) obj)).prefetchState;
        List listMutableListOf = (List) ref$ObjectRef.element;
        if (listMutableListOf != null) {
            listMutableListOf.add(lazyLayoutPrefetchState);
        } else {
            listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(lazyLayoutPrefetchState);
        }
        ref$ObjectRef.element = listMutableListOf;
        return TraversableNode$Companion$TraverseDescendantsAction.SkipSubtreeAndContinueTraversal;
    }
}
