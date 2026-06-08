package com.android.systemui.qs.panels.domain.interactor;

import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.qs.panels.data.repository.IconAndNameCustomRepository;
import com.android.systemui.qs.panels.data.repository.StockTilesRepository;
import com.android.systemui.qs.tiles.base.shared.model.QSTileConfigProviderImpl;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class EditTilesListInteractor {
    public final IconAndNameCustomRepository iconAndNameCustomRepository;
    public final QSTileConfigProviderImpl qsTileConfigProvider;
    public final StockTilesRepository stockTilesRepository;

    /* JADX INFO: renamed from: com.android.systemui.qs.panels.domain.interactor.EditTilesListInteractor$getTilesToEdit$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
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
            return EditTilesListInteractor.this.getTilesToEdit(this);
        }
    }

    public EditTilesListInteractor(StockTilesRepository stockTilesRepository, QSTileConfigProviderImpl qSTileConfigProviderImpl, IconAndNameCustomRepository iconAndNameCustomRepository) {
        this.stockTilesRepository = stockTilesRepository;
        this.qsTileConfigProvider = qSTileConfigProviderImpl;
        this.iconAndNameCustomRepository = iconAndNameCustomRepository;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object getTilesToEdit(kotlin.coroutines.jvm.internal.ContinuationImpl r13) {
        /*
            Method dump skipped, instruction units count: 224
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.domain.interactor.EditTilesListInteractor.getTilesToEdit(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
