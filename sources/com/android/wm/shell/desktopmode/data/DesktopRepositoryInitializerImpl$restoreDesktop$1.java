package com.android.wm.shell.desktopmode.data;

import androidx.constraintlayout.widget.ConstraintSet;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class DesktopRepositoryInitializerImpl$restoreDesktop$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    int I$4;
    int I$5;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    boolean Z$0;
    boolean Z$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DesktopRepositoryInitializerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DesktopRepositoryInitializerImpl$restoreDesktop$1(DesktopRepositoryInitializerImpl desktopRepositoryInitializerImpl, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = desktopRepositoryInitializerImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
        return DesktopRepositoryInitializerImpl.access$restoreDesktop(this.this$0, null, null, null, false, 0, null, false, this);
    }
}
