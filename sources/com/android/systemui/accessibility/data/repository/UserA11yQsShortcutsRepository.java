package com.android.systemui.accessibility.data.repository;

import com.android.systemui.util.settings.SecureSettings;
import com.android.systemui.util.settings.SettingsProxyExt;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlySharedFlow;
import kotlinx.coroutines.flow.SharingStarted;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class UserA11yQsShortcutsRepository {
    public final SecureSettings secureSettings;
    public final ReadonlySharedFlow targets;
    public final int userId;

    public UserA11yQsShortcutsRepository(int i, SecureSettings secureSettings, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher) {
        this.userId = i;
        this.secureSettings = secureSettings;
        FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart = FlowKt.onStart(SettingsProxyExt.observerFlow(secureSettings, i, "accessibility_qs_targets"), new UserA11yQsShortcutsRepository$targets$1(2, null));
        UserA11yQsShortcutsRepository$special$$inlined$map$1 userA11yQsShortcutsRepository$special$$inlined$map$1 = new UserA11yQsShortcutsRepository$special$$inlined$map$1();
        userA11yQsShortcutsRepository$special$$inlined$map$1.$this_unsafeTransform$inlined = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart;
        userA11yQsShortcutsRepository$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.targets = FlowKt.shareIn(FlowKt.flowOn(userA11yQsShortcutsRepository$special$$inlined$map$1, coroutineDispatcher), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), 1);
    }
}
