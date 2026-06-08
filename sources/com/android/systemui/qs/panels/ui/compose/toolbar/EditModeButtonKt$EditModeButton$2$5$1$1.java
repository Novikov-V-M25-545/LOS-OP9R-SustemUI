package com.android.systemui.qs.panels.ui.compose.toolbar;

import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.qs.panels.ui.viewmodel.toolbar.EditModeButtonViewModel;
import com.android.systemui.qs.panels.ui.viewmodel.toolbar.EditModeButtonViewModel$onButtonClick$1;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final /* synthetic */ class EditModeButtonKt$EditModeButton$2$5$1$1 extends FunctionReferenceImpl implements Function0 {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        EditModeButtonViewModel editModeButtonViewModel = (EditModeButtonViewModel) this.receiver;
        if (!editModeButtonViewModel.falsingInteractor.manager.isFalseTap(1)) {
            ActivityStarter activityStarter = editModeButtonViewModel.activityStarter;
            EditModeButtonViewModel$onButtonClick$1 editModeButtonViewModel$onButtonClick$1 = new EditModeButtonViewModel$onButtonClick$1();
            editModeButtonViewModel$onButtonClick$1.this$0 = editModeButtonViewModel;
            VarHandle.storeStoreFence();
            activityStarter.postQSRunnableDismissingKeyguard(editModeButtonViewModel$onButtonClick$1);
        }
        return Unit.INSTANCE;
    }
}
