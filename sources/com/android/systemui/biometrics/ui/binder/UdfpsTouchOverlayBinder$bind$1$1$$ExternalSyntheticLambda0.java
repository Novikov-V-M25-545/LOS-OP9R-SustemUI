package com.android.systemui.biometrics.ui.binder;

import android.util.Log;
import com.android.systemui.biometrics.domain.interactor.UdfpsOverlayInteractor;
import com.android.systemui.biometrics.ui.view.UdfpsTouchOverlay;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class UdfpsTouchOverlayBinder$bind$1$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ UdfpsOverlayInteractor f$0;
    public /* synthetic */ UdfpsTouchOverlay f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        UdfpsOverlayInteractor udfpsOverlayInteractor = this.f$0;
        UdfpsTouchOverlay udfpsTouchOverlay = this.f$1;
        if (udfpsOverlayInteractor != null) {
            Log.d("UdfpsTouchOverlayBinder", "[" + udfpsTouchOverlay + "-detached]: update shouldHandleTouches=false");
            udfpsOverlayInteractor.setHandleTouches(false);
        }
        return Unit.INSTANCE;
    }
}
