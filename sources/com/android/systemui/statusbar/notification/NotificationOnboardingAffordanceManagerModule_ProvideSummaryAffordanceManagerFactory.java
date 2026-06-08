package com.android.systemui.statusbar.notification;

import com.android.systemui.statusbar.notification.collection.provider.SectionHeaderVisibilityProvider;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class NotificationOnboardingAffordanceManagerModule_ProvideSummaryAffordanceManagerFactory implements Provider {
    public static OnboardingAffordanceManager provideSummaryAffordanceManager(SectionHeaderVisibilityProvider sectionHeaderVisibilityProvider) {
        return new OnboardingAffordanceManager("summary onboarding", sectionHeaderVisibilityProvider);
    }
}
