package com.android.systemui.qs.pipeline.domain.upgrade;

import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractor;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RemoveAlreadyRemovedTiles {
    public final CurrentTilesInteractor currentTilesInteractor;

    /* JADX INFO: renamed from: com.android.systemui.qs.pipeline.domain.upgrade.RemoveAlreadyRemovedTiles$upgradeForUser$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return RemoveAlreadyRemovedTiles.this.upgradeForUser(null, 0, this);
        }
    }

    public RemoveAlreadyRemovedTiles(CurrentTilesInteractor currentTilesInteractor) {
        this.currentTilesInteractor = currentTilesInteractor;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object upgradeForUser(com.android.systemui.qs.pipeline.data.repository.CustomTileAddedRepository r7, int r8, kotlin.coroutines.jvm.internal.ContinuationImpl r9) {
        /*
            Method dump skipped, instruction units count: 357
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.pipeline.domain.upgrade.RemoveAlreadyRemovedTiles.upgradeForUser(com.android.systemui.qs.pipeline.data.repository.CustomTileAddedRepository, int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
