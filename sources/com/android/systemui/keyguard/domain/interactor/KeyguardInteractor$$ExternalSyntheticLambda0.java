package com.android.systemui.keyguard.domain.interactor;

import com.android.systemui.common.shared.model.NotificationContainerBounds;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractorImpl;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.shade.data.repository.ShadeRepository;
import com.android.systemui.shade.data.repository.ShadeRepositoryImpl;
import com.android.wm.shell.R;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardInteractor$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ KeyguardInteractor f$0;
    public /* synthetic */ ShadeRepository f$1;
    public /* synthetic */ ConfigurationInteractor f$2;
    public /* synthetic */ CoroutineScope f$3;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        KeyguardInteractor keyguardInteractor = this.f$0;
        ShadeRepository shadeRepository = this.f$1;
        ConfigurationInteractor configurationInteractor = this.f$2;
        CoroutineScope coroutineScope = this.f$3;
        StateFlowImpl stateFlowImpl = keyguardInteractor._notificationPlaceholderBounds;
        KeyguardTransitionInteractor keyguardTransitionInteractor = keyguardInteractor.keyguardTransitionInteractor;
        Edge.Companion companion = Edge.Companion;
        Edge.StateToState stateToState = new Edge.StateToState(KeyguardState.LOCKSCREEN, KeyguardState.AOD);
        String str = KeyguardTransitionInteractor.TAG;
        return FlowKt.stateIn(FlowKt.combineTransform(stateFlowImpl, keyguardTransitionInteractor.isInTransition(stateToState, null), ((ShadeRepositoryImpl) shadeRepository).legacyUseSplitShade, ((ConfigurationInteractorImpl) configurationInteractor).dimensionPixelSize(R.dimen.keyguard_split_shade_top_margin), new KeyguardInteractor$notificationContainerBounds$2$1(null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), new NotificationContainerBounds());
    }
}
