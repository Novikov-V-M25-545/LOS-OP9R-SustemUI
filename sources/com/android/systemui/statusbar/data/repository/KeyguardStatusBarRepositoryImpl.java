package com.android.systemui.statusbar.data.repository;

import android.content.Context;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.user.data.repository.UserSwitcherRepositoryImpl;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.internal.ChannelLimitedFlowMerge;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class KeyguardStatusBarRepositoryImpl {
    public final KeyguardStatusBarRepositoryImpl$special$$inlined$map$2 isKeyguardUserSwitcherConfigEnabled;
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 isKeyguardUserSwitcherEnabled;

    public KeyguardStatusBarRepositoryImpl(Context context, ConfigurationController configurationController, UserSwitcherRepositoryImpl userSwitcherRepositoryImpl) {
        Flow flowConflatedCallbackFlow = FlowConflatedKt.conflatedCallbackFlow(new KeyguardStatusBarRepositoryImpl$relevantConfigChanges$1(configurationController, null));
        Flow flow = userSwitcherRepositoryImpl.isEnabled;
        KeyguardStatusBarRepositoryImpl$special$$inlined$map$1 keyguardStatusBarRepositoryImpl$special$$inlined$map$1 = new KeyguardStatusBarRepositoryImpl$special$$inlined$map$1();
        keyguardStatusBarRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = flow;
        VarHandle.storeStoreFence();
        ChannelLimitedFlowMerge channelLimitedFlowMergeMerge = FlowKt.merge(keyguardStatusBarRepositoryImpl$special$$inlined$map$1, flowConflatedCallbackFlow);
        KeyguardStatusBarRepositoryImpl$special$$inlined$map$2 keyguardStatusBarRepositoryImpl$special$$inlined$map$2 = new KeyguardStatusBarRepositoryImpl$special$$inlined$map$2();
        keyguardStatusBarRepositoryImpl$special$$inlined$map$2.$this_unsafeTransform$inlined = channelLimitedFlowMergeMerge;
        keyguardStatusBarRepositoryImpl$special$$inlined$map$2.$context$inlined = context;
        VarHandle.storeStoreFence();
        this.isKeyguardUserSwitcherConfigEnabled = keyguardStatusBarRepositoryImpl$special$$inlined$map$2;
        this.isKeyguardUserSwitcherEnabled = FlowKt.flowCombine(userSwitcherRepositoryImpl.isEnabled, keyguardStatusBarRepositoryImpl$special$$inlined$map$2, new KeyguardStatusBarRepositoryImpl$isKeyguardUserSwitcherEnabled$1(3, null));
    }
}
