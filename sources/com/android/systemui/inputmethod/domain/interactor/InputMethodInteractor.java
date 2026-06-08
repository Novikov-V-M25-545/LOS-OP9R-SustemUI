package com.android.systemui.inputmethod.domain.interactor;

import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.inputmethod.data.repository.InputMethodRepositoryImpl;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class InputMethodInteractor {
    public final InputMethodRepositoryImpl repository;

    /* JADX INFO: renamed from: com.android.systemui.inputmethod.domain.interactor.InputMethodInteractor$hasMultipleEnabledImesOrSubtypes$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return InputMethodInteractor.this.hasMultipleEnabledImesOrSubtypes(0, this);
        }
    }

    public InputMethodInteractor(InputMethodRepositoryImpl inputMethodRepositoryImpl) {
        this.repository = inputMethodRepositoryImpl;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x00bb, code lost:
    
        if (r12 == r1) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object hasMultipleEnabledImesOrSubtypes(int r11, kotlin.coroutines.jvm.internal.ContinuationImpl r12) {
        /*
            Method dump skipped, instruction units count: 204
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.inputmethod.domain.interactor.InputMethodInteractor.hasMultipleEnabledImesOrSubtypes(int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
