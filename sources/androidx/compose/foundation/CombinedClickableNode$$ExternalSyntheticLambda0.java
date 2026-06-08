package androidx.compose.foundation;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CombinedClickableNode$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ CombinedClickableNode f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Function0 function0 = this.f$0.onLongClick;
        if (function0 != null) {
            function0.invoke();
        }
        return Boolean.TRUE;
    }
}
