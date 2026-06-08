package androidx.compose.material3;

import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeOwner;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SnackbarHostKt$FadeInFadeOutWithScale$1$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ SnackbarData f$0;
    public /* synthetic */ FadeInFadeOutState f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        RecomposeScopeOwner recomposeScopeOwner;
        SnackbarData snackbarData = this.f$0;
        FadeInFadeOutState fadeInFadeOutState = this.f$1;
        if (!Intrinsics.areEqual(snackbarData, fadeInFadeOutState.current)) {
            List list = fadeInFadeOutState.items;
            SnackbarHostKt$FadeInFadeOutWithScale$1$1$$ExternalSyntheticLambda3 snackbarHostKt$FadeInFadeOutWithScale$1$1$$ExternalSyntheticLambda3 = new SnackbarHostKt$FadeInFadeOutWithScale$1$1$$ExternalSyntheticLambda3();
            snackbarHostKt$FadeInFadeOutWithScale$1$1$$ExternalSyntheticLambda3.f$0 = snackbarData;
            VarHandle.storeStoreFence();
            CollectionsKt__MutableCollectionsKt.removeAll(list, snackbarHostKt$FadeInFadeOutWithScale$1$1$$ExternalSyntheticLambda3);
            RecomposeScopeImpl recomposeScopeImpl = fadeInFadeOutState.scope;
            if (recomposeScopeImpl != null && (recomposeScopeOwner = recomposeScopeImpl.owner) != null) {
                recomposeScopeOwner.invalidate(recomposeScopeImpl, null);
            }
        }
        return Unit.INSTANCE;
    }
}
