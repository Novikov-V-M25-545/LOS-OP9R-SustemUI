package com.android.keyguard.mediator;

import com.android.systemui.unfold.SysUIUnfoldComponent;
import java.util.function.Function;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ScreenOnCoordinator$fullScreenLightRevealAnimations$1 implements Function {
    public static final ScreenOnCoordinator$fullScreenLightRevealAnimations$1 INSTANCE = new ScreenOnCoordinator$fullScreenLightRevealAnimations$1();

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return ((SysUIUnfoldComponent) obj).getFullScreenLightRevealAnimations();
    }
}
