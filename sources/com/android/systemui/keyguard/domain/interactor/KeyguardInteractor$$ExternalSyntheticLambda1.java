package com.android.systemui.keyguard.domain.interactor;

import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.scene.shared.model.Scenes;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardInteractor$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ KeyguardInteractor f$0;

    public /* synthetic */ KeyguardInteractor$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        KeyguardInteractor keyguardInteractor = this.f$0;
        switch (i) {
            case 0:
                KeyguardTransitionInteractor keyguardTransitionInteractor = keyguardInteractor.keyguardTransitionInteractor;
                SceneKey sceneKey = Scenes.Communal;
                MutableSharedFlow transitionValueFlow = keyguardTransitionInteractor.getTransitionValueFlow(KeyguardState.GONE);
                KeyguardInteractor$special$$inlined$filter$5 keyguardInteractor$special$$inlined$filter$5 = new KeyguardInteractor$special$$inlined$filter$5(1);
                keyguardInteractor$special$$inlined$filter$5.$this_unsafeTransform$inlined = transitionValueFlow;
                VarHandle.storeStoreFence();
                return FlowKt.distinctUntilChanged(FlowKt.combineTransform(FlowKt.distinctUntilChanged(FlowKt.onStart(keyguardInteractor$special$$inlined$filter$5, new KeyguardInteractor$topClippingBounds$2$2(2, null))), keyguardInteractor.repository.topClippingBounds, new KeyguardInteractor$topClippingBounds$2$3(4, null)));
            default:
                return keyguardInteractor.repository.animateBottomAreaDozingTransitions;
        }
    }
}
