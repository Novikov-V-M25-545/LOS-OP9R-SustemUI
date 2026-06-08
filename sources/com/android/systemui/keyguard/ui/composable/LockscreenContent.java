package com.android.systemui.keyguard.ui.composable;

import com.android.internal.jank.InteractionJankMonitor;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.keyguard.domain.interactor.KeyguardClockInteractor;
import java.util.Set;
import kotlin.Lazy;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LockscreenContent {
    public Lazy blueprintByBlueprintId$delegate;
    public Set blueprints;
    public KeyguardClockInteractor clockInteractor;
    public InteractionJankMonitor interactionJankMonitor;
    public DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass97 lockscreenBehindScrimViewModelFactory;
    public DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass96 lockscreenFrontScrimViewModelFactory;
    public DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass89 viewModelFactory;
}
