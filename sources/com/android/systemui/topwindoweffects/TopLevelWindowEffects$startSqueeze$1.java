package com.android.systemui.topwindoweffects;

import androidx.constraintlayout.widget.ConstraintSet;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class TopLevelWindowEffects$startSqueeze$1 extends ContinuationImpl {
    long J$0;
    long J$1;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TopLevelWindowEffects this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TopLevelWindowEffects$startSqueeze$1(TopLevelWindowEffects topLevelWindowEffects, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = topLevelWindowEffects;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
        return TopLevelWindowEffects.access$startSqueeze(this.this$0, false, this);
    }
}
