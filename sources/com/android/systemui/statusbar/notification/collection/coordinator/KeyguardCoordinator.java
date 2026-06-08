package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.provider.SectionHeaderVisibilityProvider;
import com.android.systemui.statusbar.notification.interruption.KeyguardNotificationVisibilityProviderImpl;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class KeyguardCoordinator implements Coordinator {
    public KeyguardNotificationVisibilityProviderImpl keyguardNotificationVisibilityProvider;
    public KeyguardCoordinator$notifFilter$1 notifFilter;
    public SectionHeaderVisibilityProvider sectionHeaderVisibilityProvider;
    public StatusBarStateController statusBarStateController;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.collection.coordinator.KeyguardCoordinator$attach$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final /* synthetic */ class AnonymousClass1 implements Consumer {
        public /* synthetic */ KeyguardCoordinator $tmp0;

        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            String str = (String) obj;
            KeyguardCoordinator keyguardCoordinator = this.$tmp0;
            boolean z = false;
            boolean z2 = keyguardCoordinator.statusBarStateController.getState() == 1;
            SectionHeaderVisibilityProvider sectionHeaderVisibilityProvider = keyguardCoordinator.sectionHeaderVisibilityProvider;
            boolean z3 = sectionHeaderVisibilityProvider.neverShowSectionHeaders;
            if (!z2 && !z3) {
                z = true;
            }
            sectionHeaderVisibilityProvider.sectionHeadersVisible = z;
            keyguardCoordinator.notifFilter.invalidateList(str);
        }
    }

    @Override // com.android.systemui.statusbar.notification.collection.coordinator.Coordinator
    public final void attach(NotifPipeline notifPipeline) {
        notifPipeline.addFinalizeFilter(this.notifFilter);
        KeyguardNotificationVisibilityProviderImpl keyguardNotificationVisibilityProviderImpl = this.keyguardNotificationVisibilityProvider;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$tmp0 = this;
        VarHandle.storeStoreFence();
        keyguardNotificationVisibilityProviderImpl.onStateChangedListeners.addIfAbsent(anonymousClass1);
        boolean z = false;
        boolean z2 = this.statusBarStateController.getState() == 1;
        SectionHeaderVisibilityProvider sectionHeaderVisibilityProvider = this.sectionHeaderVisibilityProvider;
        boolean z3 = sectionHeaderVisibilityProvider.neverShowSectionHeaders;
        if (!z2 && !z3) {
            z = true;
        }
        sectionHeaderVisibilityProvider.sectionHeadersVisible = z;
    }
}
