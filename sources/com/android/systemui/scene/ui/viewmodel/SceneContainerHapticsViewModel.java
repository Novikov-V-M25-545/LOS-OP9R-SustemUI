package com.android.systemui.scene.ui.viewmodel;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.lifecycle.ExclusiveActivatable;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractorImpl;
import com.google.android.msdl.domain.MSDLPlayer;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SceneContainerHapticsViewModel extends ExclusiveActivatable {
    public final Flow isShadePullHapticsRequired;
    public final MSDLPlayer msdlPlayer;

    /* JADX INFO: renamed from: com.android.systemui.scene.ui.viewmodel.SceneContainerHapticsViewModel$onActivated$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            SceneContainerHapticsViewModel.this.onActivated(this);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }
    }

    public SceneContainerHapticsViewModel(View view, SceneInteractor sceneInteractor, ShadeInteractor shadeInteractor, MSDLPlayer mSDLPlayer) {
        this.msdlPlayer = mSDLPlayer;
        this.isShadePullHapticsRequired = FlowKt.distinctUntilChanged(FlowKt.flowCombine(((ShadeInteractorImpl) shadeInteractor).isUserInteracting, sceneInteractor.transitionState, new SceneContainerHapticsViewModel$isShadePullHapticsRequired$1(this, null)));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.lifecycle.ExclusiveActivatable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object onActivated(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.android.systemui.scene.ui.viewmodel.SceneContainerHapticsViewModel.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.scene.ui.viewmodel.SceneContainerHapticsViewModel$onActivated$1 r0 = (com.android.systemui.scene.ui.viewmodel.SceneContainerHapticsViewModel.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L1a
        L13:
            com.android.systemui.scene.ui.viewmodel.SceneContainerHapticsViewModel$onActivated$1 r0 = new com.android.systemui.scene.ui.viewmodel.SceneContainerHapticsViewModel$onActivated$1
            kotlin.coroutines.jvm.internal.ContinuationImpl r6 = (kotlin.coroutines.jvm.internal.ContinuationImpl) r6
            r0.<init>(r6)
        L1a:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L39
            if (r2 == r4) goto L35
            if (r2 == r3) goto L30
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L30:
            kotlin.KotlinNothingValueException r5 = androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0.m(r6)
            throw r5
        L35:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L64
        L39:
            kotlin.ResultKt.throwOnFailure(r6)
            r0.label = r4
            com.android.systemui.scene.ui.viewmodel.SceneContainerHapticsViewModel$playShadePullHaptics$3 r6 = new com.android.systemui.scene.ui.viewmodel.SceneContainerHapticsViewModel$playShadePullHaptics$3
            r6.<init>()
            r6.this$0 = r5
            java.lang.invoke.VarHandle.storeStoreFence()
            com.android.systemui.scene.ui.viewmodel.SceneContainerHapticsViewModel$playShadePullHaptics$$inlined$filter$1$2 r2 = new com.android.systemui.scene.ui.viewmodel.SceneContainerHapticsViewModel$playShadePullHaptics$$inlined$filter$1$2
            r2.<init>()
            r2.$this_unsafeFlow = r6
            java.lang.invoke.VarHandle.storeStoreFence()
            kotlinx.coroutines.flow.Flow r5 = r5.isShadePullHapticsRequired
            java.lang.Object r5 = r5.collect(r2, r0)
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            if (r5 != r1) goto L5d
            goto L5e
        L5d:
            r5 = r6
        L5e:
            if (r5 != r1) goto L61
            r6 = r5
        L61:
            if (r6 != r1) goto L64
            return r1
        L64:
            r0.label = r3
            kotlinx.coroutines.DelayKt.awaitCancellation(r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.scene.ui.viewmodel.SceneContainerHapticsViewModel.onActivated(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
