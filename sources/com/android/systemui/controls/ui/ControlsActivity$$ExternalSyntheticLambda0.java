package com.android.systemui.controls.ui;

import android.view.ViewGroup;
import com.android.systemui.controls.ui.ControlsActivity;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ControlsActivity$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ ControlsActivity f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ControlsActivity controlsActivity = this.f$0;
        ControlsUiController controlsUiController = controlsActivity.uiController;
        ViewGroup viewGroup = controlsActivity.parent;
        if (viewGroup == null) {
            viewGroup = null;
        }
        ControlsActivity.AnonymousClass2 anonymousClass2 = new ControlsActivity.AnonymousClass2(1);
        anonymousClass2.this$0 = controlsActivity;
        VarHandle.storeStoreFence();
        ((ControlsUiControllerImpl) controlsUiController).show(viewGroup, anonymousClass2, controlsActivity);
        return Unit.INSTANCE;
    }
}
