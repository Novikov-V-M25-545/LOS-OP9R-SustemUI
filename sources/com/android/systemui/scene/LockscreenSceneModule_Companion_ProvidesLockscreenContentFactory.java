package com.android.systemui.scene;

import com.android.internal.jank.InteractionJankMonitor;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.keyguard.domain.interactor.KeyguardClockInteractor;
import com.android.systemui.keyguard.ui.composable.LockscreenContent;
import com.android.systemui.keyguard.ui.composable.LockscreenContent$$ExternalSyntheticLambda0;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.Set;
import kotlin.LazyKt__LazyJVMKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class LockscreenSceneModule_Companion_ProvidesLockscreenContentFactory implements Provider {
    public static LockscreenContent providesLockscreenContent(DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass89 anonymousClass89, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass96 anonymousClass96, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass97 anonymousClass97, Set set, KeyguardClockInteractor keyguardClockInteractor, InteractionJankMonitor interactionJankMonitor) {
        LockscreenContent lockscreenContent = new LockscreenContent();
        lockscreenContent.viewModelFactory = anonymousClass89;
        lockscreenContent.lockscreenFrontScrimViewModelFactory = anonymousClass96;
        lockscreenContent.lockscreenBehindScrimViewModelFactory = anonymousClass97;
        lockscreenContent.blueprints = set;
        lockscreenContent.clockInteractor = keyguardClockInteractor;
        lockscreenContent.interactionJankMonitor = interactionJankMonitor;
        LockscreenContent$$ExternalSyntheticLambda0 lockscreenContent$$ExternalSyntheticLambda0 = new LockscreenContent$$ExternalSyntheticLambda0();
        lockscreenContent$$ExternalSyntheticLambda0.f$0 = lockscreenContent;
        VarHandle.storeStoreFence();
        lockscreenContent.blueprintByBlueprintId$delegate = LazyKt__LazyJVMKt.lazy(lockscreenContent$$ExternalSyntheticLambda0);
        VarHandle.storeStoreFence();
        return lockscreenContent;
    }
}
