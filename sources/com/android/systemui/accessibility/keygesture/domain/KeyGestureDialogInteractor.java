package com.android.systemui.accessibility.keygesture.domain;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.UserHandle;
import com.android.systemui.accessibility.data.repository.AccessibilityShortcutsRepositoryImpl;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.settings.UserTrackerImpl;
import java.lang.invoke.VarHandle;
import java.util.Collections;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyGestureDialogInteractor {
    public final CoroutineDispatcher backgroundDispatcher;
    public final Context context;
    public final Handler handler;
    public final KeyGestureDialogInteractor$special$$inlined$map$1 keyGestureConfirmDialogRequest;
    public final AccessibilityShortcutsRepositoryImpl repository;

    public KeyGestureDialogInteractor(Context context, AccessibilityShortcutsRepositoryImpl accessibilityShortcutsRepositoryImpl, BroadcastDispatcher broadcastDispatcher, CoroutineDispatcher coroutineDispatcher, Handler handler) {
        this.context = context;
        this.repository = accessibilityShortcutsRepositoryImpl;
        this.backgroundDispatcher = coroutineDispatcher;
        this.handler = handler;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.android.systemui.action.LAUNCH_KEY_GESTURE_CONFIRM_DIALOG");
        Flow flowBroadcastFlow$default = BroadcastDispatcher.broadcastFlow$default(broadcastDispatcher, intentFilter, UserHandle.SYSTEM, new KeyGestureDialogInteractor$$ExternalSyntheticLambda0(), 8);
        KeyGestureDialogInteractor$special$$inlined$map$1 keyGestureDialogInteractor$special$$inlined$map$1 = new KeyGestureDialogInteractor$special$$inlined$map$1();
        keyGestureDialogInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = flowBroadcastFlow$default;
        keyGestureDialogInteractor$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.keyGestureConfirmDialogRequest = keyGestureDialogInteractor$special$$inlined$map$1;
    }

    public final void enableShortcutsForTargets(String str, boolean z) {
        AccessibilityShortcutsRepositoryImpl accessibilityShortcutsRepositoryImpl = this.repository;
        accessibilityShortcutsRepositoryImpl.accessibilityManager.enableShortcutsForTargets(z, 64, Collections.singleton(str), ((UserTrackerImpl) accessibilityShortcutsRepositoryImpl.userTracker).getUserId());
    }
}
