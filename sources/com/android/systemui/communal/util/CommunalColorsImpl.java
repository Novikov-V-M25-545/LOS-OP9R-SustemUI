package com.android.systemui.communal.util;

import android.R;
import android.content.Context;
import android.graphics.Color;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractorImpl;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CommunalColorsImpl {
    public final ReadonlyStateFlow backgroundColor;
    public final Context context;

    public CommunalColorsImpl(CoroutineScope coroutineScope, Context context, ConfigurationInteractor configurationInteractor) {
        this.context = context;
        FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 = ((ConfigurationInteractorImpl) configurationInteractor).onAnyConfigurationChange;
        CommunalColorsImpl$special$$inlined$map$1 communalColorsImpl$special$$inlined$map$1 = new CommunalColorsImpl$special$$inlined$map$1();
        communalColorsImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;
        communalColorsImpl$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.backgroundColor = FlowKt.stateIn(communalColorsImpl$special$$inlined$map$1, coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), Color.valueOf(context.getColor(R.color.materialColorSecondary)));
    }
}
