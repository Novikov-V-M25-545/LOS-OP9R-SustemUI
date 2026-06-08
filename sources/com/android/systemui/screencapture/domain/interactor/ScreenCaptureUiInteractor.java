package com.android.systemui.screencapture.domain.interactor;

import android.content.res.Resources;
import com.android.systemui.screencapture.common.shared.model.ScreenCaptureType;
import com.android.systemui.screencapture.common.shared.model.ScreenCaptureUiState;
import com.android.systemui.screencapture.data.repository.ScreenCaptureUiRepository;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.ConfigurationControllerExtKt;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.internal.ContextScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenCaptureUiInteractor {
    public final ReadonlyStateFlow isLargeScreen;
    public final ScreenCaptureUiRepository repository;
    public final Resources resources;
    public final ContextScope scope;

    public ScreenCaptureUiInteractor(Resources resources, ContextScope contextScope, ConfigurationController configurationController, ScreenCaptureUiRepository screenCaptureUiRepository) {
        this.resources = resources;
        this.scope = contextScope;
        this.repository = screenCaptureUiRepository;
        FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart = FlowKt.onStart(ConfigurationControllerExtKt.getOnConfigChanged(configurationController), new ScreenCaptureUiInteractor$isLargeScreen$1(this, null));
        ScreenCaptureUiInteractor$special$$inlined$map$1 screenCaptureUiInteractor$special$$inlined$map$1 = new ScreenCaptureUiInteractor$special$$inlined$map$1();
        screenCaptureUiInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart;
        screenCaptureUiInteractor$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.isLargeScreen = FlowKt.stateIn(screenCaptureUiInteractor$special$$inlined$map$1, contextScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), null);
    }

    public final void hide(ScreenCaptureType screenCaptureType) {
        Object value;
        Object obj;
        MutableStateFlow mutableStateFlowObtainState = this.repository.obtainState(screenCaptureType);
        do {
            value = mutableStateFlowObtainState.getValue();
            obj = (ScreenCaptureUiState) value;
            if (!(obj instanceof ScreenCaptureUiState.Invisible)) {
                obj = ScreenCaptureUiState.Invisible.INSTANCE;
            }
        } while (!mutableStateFlowObtainState.compareAndSet(value, obj));
    }
}
