package androidx.compose.material3;

import androidx.compose.material3.SnackbarHostState;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CancellableContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SnackbarHostKt$FadeInFadeOutWithScale$1$1$$ExternalSyntheticLambda2 implements Function0 {
    public /* synthetic */ SnackbarData f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        CancellableContinuationImpl cancellableContinuationImpl = ((SnackbarHostState.SnackbarDataImpl) this.f$0).continuation;
        if (cancellableContinuationImpl.isActive()) {
            cancellableContinuationImpl.resumeWith(SnackbarResult.Dismissed);
        }
        return Boolean.TRUE;
    }
}
