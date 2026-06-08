package androidx.compose.foundation.gestures;

import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ScrollableNode$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ ScrollableNode f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ScrollableNode scrollableNode = this.f$0;
        BuildersKt.launch$default(scrollableNode.getCoroutineScope(), null, null, new ScrollableNode$setScrollSemanticsActions$1$1(scrollableNode, ((Float) obj).floatValue(), ((Float) obj2).floatValue(), null), 3);
        return Boolean.TRUE;
    }
}
