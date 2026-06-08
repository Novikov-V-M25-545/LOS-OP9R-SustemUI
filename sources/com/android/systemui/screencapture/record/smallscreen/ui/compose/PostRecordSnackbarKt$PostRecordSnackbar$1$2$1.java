package com.android.systemui.screencapture.record.smallscreen.ui.compose;

import androidx.compose.material3.SnackbarData;
import androidx.compose.material3.SnackbarHostState;
import androidx.compose.material3.SnackbarResult;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.CancellableContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final /* synthetic */ class PostRecordSnackbarKt$PostRecordSnackbar$1$2$1 extends FunctionReferenceImpl implements Function0 {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        CancellableContinuationImpl cancellableContinuationImpl = ((SnackbarHostState.SnackbarDataImpl) ((SnackbarData) this.receiver)).continuation;
        if (cancellableContinuationImpl.isActive()) {
            cancellableContinuationImpl.resumeWith(SnackbarResult.ActionPerformed);
        }
        return Unit.INSTANCE;
    }
}
