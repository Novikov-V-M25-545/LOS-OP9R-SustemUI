package com.android.systemui.communal.widgets;

import com.android.systemui.plugins.ActivityStarter;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class EditWidgetsActivityStarterImpl$startActivity$2 implements ActivityStarter.Callback {
    public /* synthetic */ EditWidgetsActivityStarterImpl this$0;

    @Override // com.android.systemui.plugins.ActivityStarter.Callback
    public final void onActivityStarted(int i) {
        if (i == -96) {
            this.this$0.communalSceneInteractor._editModeState.setValue(null);
        }
    }
}
