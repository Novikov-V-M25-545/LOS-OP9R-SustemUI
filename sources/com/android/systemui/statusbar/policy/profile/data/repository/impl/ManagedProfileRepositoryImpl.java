package com.android.systemui.statusbar.policy.profile.data.repository.impl;

import android.app.IActivityTaskManager;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.os.UserManager;
import com.android.systemui.assist.ui.InvocationLightsView$$ExternalSyntheticOutline0;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.policy.profile.shared.model.ProfileInfo;
import com.android.systemui.user.data.repository.UserRepositoryImpl;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ManagedProfileRepositoryImpl {
    public final FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 appTransitionTrigger;
    public final ReadonlyStateFlow currentProfileInfo;
    public final FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 profileChangeTrigger;
    public final UserManager userManager;

    public ManagedProfileRepositoryImpl(CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, BroadcastDispatcher broadcastDispatcher, UserManager userManager, CommandQueue commandQueue, IActivityTaskManager iActivityTaskManager, UserRepositoryImpl userRepositoryImpl) {
        this.userManager = userManager;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.MANAGED_PROFILE_AVAILABLE");
        intentFilter.addAction("android.intent.action.MANAGED_PROFILE_UNAVAILABLE");
        intentFilter.addAction("android.intent.action.PROFILE_REMOVED");
        intentFilter.addAction("android.intent.action.PROFILE_ACCESSIBLE");
        intentFilter.addAction("android.intent.action.PROFILE_INACCESSIBLE");
        FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart = FlowKt.onStart(BroadcastDispatcher.broadcastFlow$default(broadcastDispatcher, intentFilter, null, 14), new ManagedProfileRepositoryImpl$profileChangeTrigger$2(2, null));
        this.profileChangeTrigger = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart;
        FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart2 = FlowKt.onStart(FlowConflatedKt.conflatedCallbackFlow(new ManagedProfileRepositoryImpl$appTransitionTrigger$1(commandQueue, null)), new ManagedProfileRepositoryImpl$appTransitionTrigger$2(2, null));
        this.appTransitionTrigger = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart2;
        this.currentProfileInfo = FlowKt.stateIn(FlowKt.flowOn(FlowKt.combine(flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart2, flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart, userRepositoryImpl.userInfos, new ManagedProfileRepositoryImpl$currentProfileInfo$1(this, iActivityTaskManager, null)), coroutineDispatcher), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), null);
    }

    public static final ProfileInfo access$getProfileInfo(ManagedProfileRepositoryImpl managedProfileRepositoryImpl, int i) {
        int userStatusBarIconResId = managedProfileRepositoryImpl.userManager.getUserStatusBarIconResId(i);
        String profileAccessibilityString = null;
        if (!managedProfileRepositoryImpl.userManager.isProfile(i) || userStatusBarIconResId == 0) {
            return null;
        }
        try {
            profileAccessibilityString = managedProfileRepositoryImpl.userManager.getProfileAccessibilityString(i);
        } catch (Resources.NotFoundException unused) {
            InvocationLightsView$$ExternalSyntheticOutline0.m(i, "Accessibility string not found for userId: ", "ManagedProfileRepository");
        }
        ProfileInfo profileInfo = new ProfileInfo();
        profileInfo.userId = i;
        profileInfo.iconResId = userStatusBarIconResId;
        profileInfo.contentDescription = profileAccessibilityString;
        VarHandle.storeStoreFence();
        return profileInfo;
    }
}
