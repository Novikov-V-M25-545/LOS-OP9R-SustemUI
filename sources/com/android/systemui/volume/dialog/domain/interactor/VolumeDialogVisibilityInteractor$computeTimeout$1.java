package com.android.systemui.volume.dialog.domain.interactor;

import androidx.constraintlayout.widget.ConstraintSet;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class VolumeDialogVisibilityInteractor$computeTimeout$1 extends ContinuationImpl {
    long J$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ VolumeDialogVisibilityInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VolumeDialogVisibilityInteractor$computeTimeout$1(VolumeDialogVisibilityInteractor volumeDialogVisibilityInteractor, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = volumeDialogVisibilityInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
        return VolumeDialogVisibilityInteractor.m2601access$computeTimeout5sfh64U(this.this$0, this);
    }
}
