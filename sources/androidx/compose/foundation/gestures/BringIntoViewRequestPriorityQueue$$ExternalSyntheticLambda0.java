package androidx.compose.foundation.gestures;

import androidx.compose.foundation.gestures.ContentInViewNode;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BringIntoViewRequestPriorityQueue$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ BringIntoViewRequestPriorityQueue f$0;
    public /* synthetic */ ContentInViewNode.Request f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        BringIntoViewRequestPriorityQueue bringIntoViewRequestPriorityQueue = this.f$0;
        bringIntoViewRequestPriorityQueue.requests.remove(this.f$1);
        return Unit.INSTANCE;
    }
}
