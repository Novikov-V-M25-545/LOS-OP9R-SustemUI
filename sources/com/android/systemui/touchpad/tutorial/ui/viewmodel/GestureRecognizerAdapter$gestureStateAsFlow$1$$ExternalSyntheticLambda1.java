package com.android.systemui.touchpad.tutorial.ui.viewmodel;

import com.android.systemui.touchpad.tutorial.ui.gesture.GestureRecognizer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class GestureRecognizerAdapter$gestureStateAsFlow$1$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ GestureRecognizer f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f$0.clearGestureStateCallback();
        return Unit.INSTANCE;
    }
}
