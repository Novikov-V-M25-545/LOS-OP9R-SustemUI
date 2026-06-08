package com.android.systemui.globalactions;

import com.android.systemui.plugins.GlobalActions;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class GlobalActionsComponent$$ExternalSyntheticLambda1 implements Consumer {
    public /* synthetic */ GlobalActionsComponent f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        GlobalActionsComponent globalActionsComponent = this.f$0;
        GlobalActions globalActions = (GlobalActions) obj;
        GlobalActions globalActions2 = globalActionsComponent.mPlugin;
        if (globalActions2 != null) {
            globalActions2.destroy();
        }
        globalActionsComponent.mPlugin = globalActions;
    }
}
