package com.android.systemui.qs.panels.ui.viewmodel.toolbar;

import android.content.Context;
import com.android.systemui.animation.Expandable;
import com.android.systemui.qs.footer.domain.interactor.FooterActionsInteractorImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final /* synthetic */ class ToolbarViewModel$onActivated$2$3$1$1$1 extends FunctionReferenceImpl implements Function2 {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Context context = (Context) obj;
        Expandable expandable = (Expandable) obj2;
        ToolbarViewModel toolbarViewModel = (ToolbarViewModel) this.receiver;
        if (!toolbarViewModel.falsingInteractor.manager.isFalseTap(1)) {
            ((FooterActionsInteractorImpl) toolbarViewModel.footerActionsInteractor).showDeviceMonitoringDialog(context, expandable);
        }
        return Unit.INSTANCE;
    }
}
