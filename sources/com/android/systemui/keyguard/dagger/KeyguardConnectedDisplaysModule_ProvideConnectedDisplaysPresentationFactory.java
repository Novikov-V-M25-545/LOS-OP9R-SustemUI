package com.android.systemui.keyguard.dagger;

import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class KeyguardConnectedDisplaysModule_ProvideConnectedDisplaysPresentationFactory implements Provider {
    public static KeyguardConnectedDisplaysModule$provideConnectedDisplaysPresentation$1 provideConnectedDisplaysPresentation(DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass149 anonymousClass149, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass150 anonymousClass150) {
        KeyguardConnectedDisplaysModule$provideConnectedDisplaysPresentation$1 keyguardConnectedDisplaysModule$provideConnectedDisplaysPresentation$1 = new KeyguardConnectedDisplaysModule$provideConnectedDisplaysPresentation$1();
        keyguardConnectedDisplaysModule$provideConnectedDisplaysPresentation$1.$connectedDisplayConstraintLayoutKeyguardPresentationFactory = anonymousClass150;
        keyguardConnectedDisplaysModule$provideConnectedDisplaysPresentation$1.$connectedDisplayKeyguardPresentationFactory = anonymousClass149;
        VarHandle.storeStoreFence();
        return keyguardConnectedDisplaysModule$provideConnectedDisplaysPresentation$1;
    }
}
