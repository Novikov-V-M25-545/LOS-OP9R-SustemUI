package com.android.systemui.screencapture.domain.interactor;

import com.android.systemui.coroutines.TracingKt;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.screencapture.common.ScreenCaptureComponent;
import com.android.systemui.screencapture.common.shared.model.ScreenCaptureType;
import com.android.systemui.screencapture.common.shared.model.ScreenCaptureUiState;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ScreenCaptureComponentInteractor$initializeForType$2$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ ScreenCaptureComponentInteractor f$0;
    public /* synthetic */ ScreenCaptureType f$1;
    public /* synthetic */ ScreenCaptureUiState f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ScreenCaptureComponentInteractor screenCaptureComponentInteractor = this.f$0;
        ScreenCaptureType screenCaptureType = this.f$1;
        ScreenCaptureUiState screenCaptureUiState = this.f$2;
        ScreenCaptureComponent screenCaptureComponent = (ScreenCaptureComponent) obj;
        if (screenCaptureComponent != null) {
            return screenCaptureComponent;
        }
        DaggerReferenceGlobalRootComponent.ScreenCaptureComponentBuilder screenCaptureComponentBuilder = screenCaptureComponentInteractor.componentBuilder;
        screenCaptureComponentBuilder.setScope = CoroutineScopeKt.CoroutineScope(screenCaptureComponentInteractor.dispatcherContext.plus(TracingKt.newTracingContext("ScreenCaptureScope_" + screenCaptureType)));
        screenCaptureComponentBuilder.setParameters = ((ScreenCaptureUiState.Visible) screenCaptureUiState).parameters;
        return screenCaptureComponentBuilder.build();
    }
}
