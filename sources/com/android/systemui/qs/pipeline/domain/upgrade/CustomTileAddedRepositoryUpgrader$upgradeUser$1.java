package com.android.systemui.qs.pipeline.domain.upgrade;

import androidx.constraintlayout.widget.ConstraintSet;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class CustomTileAddedRepositoryUpgrader$upgradeUser$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CustomTileAddedRepositoryUpgrader this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomTileAddedRepositoryUpgrader$upgradeUser$1(CustomTileAddedRepositoryUpgrader customTileAddedRepositoryUpgrader, Continuation continuation) {
        super(continuation);
        this.this$0 = customTileAddedRepositoryUpgrader;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
        return CustomTileAddedRepositoryUpgrader.access$upgradeUser(this.this$0, 0, this);
    }
}
