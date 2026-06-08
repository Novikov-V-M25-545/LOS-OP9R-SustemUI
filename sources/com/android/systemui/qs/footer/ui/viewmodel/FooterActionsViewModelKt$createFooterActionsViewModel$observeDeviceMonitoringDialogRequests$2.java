package com.android.systemui.qs.footer.ui.viewmodel;

import android.content.Context;
import com.android.systemui.qs.footer.domain.interactor.FooterActionsInteractor;
import com.android.systemui.qs.footer.domain.interactor.FooterActionsInteractorImpl;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FooterActionsViewModelKt$createFooterActionsViewModel$observeDeviceMonitoringDialogRequests$2 implements FlowCollector {
    public /* synthetic */ FooterActionsInteractor $footerActionsInteractor;
    public /* synthetic */ Context $quickSettingsContext;

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        ((FooterActionsInteractorImpl) this.$footerActionsInteractor).showDeviceMonitoringDialog(this.$quickSettingsContext, null);
        return Unit.INSTANCE;
    }
}
