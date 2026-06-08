package com.android.systemui.keyboard.docking.ui.viewmodel;

import android.R;
import android.content.Context;
import android.graphics.Rect;
import android.view.WindowManager;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.settingslib.Utils;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractorImpl;
import com.android.systemui.keyboard.docking.domain.interactor.KeyboardDockingIndicationInteractor;
import com.android.systemui.surfaceeffects.glowboxeffect.GlowBoxConfig;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyboardDockingIndicationViewModel {
    public final StateFlowImpl _edgeGlow;
    public final Context context;
    public final ReadonlyStateFlow edgeGlow;
    public final Flow keyboardConnected;
    public final WindowManager windowManager;

    /* JADX INFO: renamed from: com.android.systemui.keyboard.docking.ui.viewmodel.KeyboardDockingIndicationViewModel$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ ConfigurationInteractor $configurationInteractor;
        int label;
        final /* synthetic */ KeyboardDockingIndicationViewModel this$0;

        /* JADX INFO: renamed from: com.android.systemui.keyboard.docking.ui.viewmodel.KeyboardDockingIndicationViewModel$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class C01391 implements FlowCollector {
            public /* synthetic */ KeyboardDockingIndicationViewModel this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                KeyboardDockingIndicationViewModel keyboardDockingIndicationViewModel = this.this$0;
                StateFlowImpl stateFlowImpl = keyboardDockingIndicationViewModel._edgeGlow;
                GlowBoxConfig glowBoxConfigCreateEffectConfig = keyboardDockingIndicationViewModel.createEffectConfig();
                stateFlowImpl.getClass();
                stateFlowImpl.updateState(null, glowBoxConfigCreateEffectConfig);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ConfigurationInteractor configurationInteractor, KeyboardDockingIndicationViewModel keyboardDockingIndicationViewModel, Continuation continuation) {
            super(2, continuation);
            this.$configurationInteractor = configurationInteractor;
            this.this$0 = keyboardDockingIndicationViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$configurationInteractor, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 = ((ConfigurationInteractorImpl) this.$configurationInteractor).onAnyConfigurationChange;
                KeyboardDockingIndicationViewModel keyboardDockingIndicationViewModel = this.this$0;
                C01391 c01391 = new C01391();
                c01391.this$0 = keyboardDockingIndicationViewModel;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1.collect(c01391, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public KeyboardDockingIndicationViewModel(WindowManager windowManager, Context context, KeyboardDockingIndicationInteractor keyboardDockingIndicationInteractor, ConfigurationInteractor configurationInteractor, CoroutineScope coroutineScope) {
        this.windowManager = windowManager;
        this.context = context;
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(createEffectConfig());
        this._edgeGlow = stateFlowImplMutableStateFlow;
        this.edgeGlow = new ReadonlyStateFlow(stateFlowImplMutableStateFlow);
        this.keyboardConnected = keyboardDockingIndicationInteractor.onKeyboardConnected;
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass1(configurationInteractor, this, null), 7);
    }

    public final GlowBoxConfig createEffectConfig() {
        float f;
        float f2;
        float f3;
        Rect bounds = this.windowManager.getCurrentWindowMetrics().getBounds();
        float fWidth = bounds.width();
        float fHeight = bounds.height();
        int rotation = this.context.getDisplay().getRotation();
        float f4 = 20.0f;
        if (rotation != 0) {
            f2 = -300.0f;
            if (rotation == 1) {
                f3 = fWidth;
                fWidth = 0.5f * fWidth;
                fHeight = 0.0f;
                f = -300.0f;
                f2 = fWidth;
            } else if (rotation != 2) {
                if (rotation == 3) {
                    f2 = fWidth * 0.5f;
                    f = fHeight + 300.0f;
                    f3 = fWidth;
                    fWidth = f2;
                }
                f = fHeight * 0.5f;
                f2 = fWidth + 300.0f;
                f3 = 20.0f;
                f4 = fHeight;
                fHeight = f;
            } else {
                f = 0.5f * fHeight;
                f3 = 20.0f;
                fWidth = 0.0f;
                f4 = fHeight;
                fHeight = f;
            }
        } else {
            f = fHeight * 0.5f;
            f2 = fWidth + 300.0f;
            f3 = 20.0f;
            f4 = fHeight;
            fHeight = f;
        }
        int defaultColor = Utils.getColorAttr(R.attr.colorAccent, this.context).getDefaultColor();
        GlowBoxConfig glowBoxConfig = new GlowBoxConfig();
        glowBoxConfig.startCenterX = f2;
        glowBoxConfig.startCenterY = f;
        glowBoxConfig.endCenterX = fWidth;
        glowBoxConfig.endCenterY = fHeight;
        glowBoxConfig.width = f3;
        glowBoxConfig.height = f4;
        glowBoxConfig.color = defaultColor;
        VarHandle.storeStoreFence();
        return glowBoxConfig;
    }
}
