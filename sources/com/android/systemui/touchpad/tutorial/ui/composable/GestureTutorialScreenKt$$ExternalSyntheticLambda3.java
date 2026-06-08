package com.android.systemui.touchpad.tutorial.ui.composable;

import android.view.MotionEvent;
import com.android.systemui.inputdevice.tutorial.ui.composable.TutorialActionState;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class GestureTutorialScreenKt$$ExternalSyntheticLambda3 implements Function1 {
    public /* synthetic */ TutorialActionState f$0;
    public /* synthetic */ Function1 f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return Boolean.valueOf(this.f$0 instanceof TutorialActionState.Finished ? false : ((Boolean) this.f$1.invoke((MotionEvent) obj)).booleanValue());
    }
}
