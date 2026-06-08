package androidx.compose.ui.platform;

import android.view.Choreographer;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CancellableContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AndroidUiFrameClock$withFrameNanos$2$callback$1 implements Choreographer.FrameCallback {
    public /* synthetic */ CancellableContinuationImpl $co;
    public /* synthetic */ Function1 $onFrame;

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        Object objCreateFailure;
        CancellableContinuationImpl cancellableContinuationImpl = this.$co;
        try {
            objCreateFailure = this.$onFrame.invoke(Long.valueOf(j));
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        cancellableContinuationImpl.resumeWith(objCreateFailure);
    }
}
