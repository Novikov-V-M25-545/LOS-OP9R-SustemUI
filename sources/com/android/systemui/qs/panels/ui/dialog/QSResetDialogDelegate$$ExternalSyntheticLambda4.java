package com.android.systemui.qs.panels.ui.dialog;

import com.android.systemui.qs.QSEditEvent;
import com.android.systemui.qs.panels.domain.interactor.IconTilesInteractor;
import com.android.systemui.qs.panels.domain.interactor.SizedTilesResetInteractor;
import com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractorImpl;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class QSResetDialogDelegate$$ExternalSyntheticLambda4 implements Function0 {
    public /* synthetic */ SystemUIDialog f$0;
    public /* synthetic */ QSResetDialogDelegate f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SystemUIDialog systemUIDialog = this.f$0;
        QSResetDialogDelegate qSResetDialogDelegate = this.f$1;
        systemUIDialog.dismiss();
        qSResetDialogDelegate.onReset.invoke();
        SizedTilesResetInteractor sizedTilesResetInteractor = qSResetDialogDelegate.resetInteractor;
        sizedTilesResetInteractor.uiEventLogger.log(QSEditEvent.QS_EDIT_RESET);
        ((CurrentTilesInteractorImpl) sizedTilesResetInteractor.currentTilesInteractor).resetTiles();
        IconTilesInteractor iconTilesInteractor = sizedTilesResetInteractor.iconTilesInteractor;
        iconTilesInteractor.preferencesInteractor.setLargeTilesSpecs(iconTilesInteractor.repo.defaultLargeTiles);
        return Unit.INSTANCE;
    }
}
