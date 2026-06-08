package com.android.systemui.qs.panels.ui.viewmodel.toolbar;

import com.android.systemui.qs.QSEditEvent;
import com.android.systemui.qs.panels.ui.viewmodel.EditModeViewModel;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class EditModeButtonViewModel$onButtonClick$1 implements Runnable {
    public /* synthetic */ EditModeButtonViewModel this$0;

    @Override // java.lang.Runnable
    public final void run() {
        EditModeViewModel editModeViewModel = this.this$0.editModeViewModel;
        if (!((Boolean) editModeViewModel.isEditing.$$delegate_0.getValue()).booleanValue()) {
            editModeViewModel.uiEventLogger.log(QSEditEvent.QS_EDIT_OPEN);
        }
        StateFlowImpl stateFlowImpl = editModeViewModel._isEditing;
        Boolean bool = Boolean.TRUE;
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, bool);
    }
}
