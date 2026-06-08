package com.android.systemui.screencapture.domain.interactor;

import com.android.systemui.screencapture.common.ScreenCaptureComponent;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ScreenCaptureComponentInteractor$initializeForType$5$$ExternalSyntheticLambda0 implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        CoroutineScope coroutineScope;
        ScreenCaptureComponent screenCaptureComponent = (ScreenCaptureComponent) obj;
        if (screenCaptureComponent != null && (coroutineScope = screenCaptureComponent.coroutineScope()) != null) {
            CoroutineScopeKt.cancel(coroutineScope, null);
        }
        return null;
    }
}
