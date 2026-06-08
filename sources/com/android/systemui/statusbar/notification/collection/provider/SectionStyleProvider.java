package com.android.systemui.statusbar.notification.collection.provider;

import java.util.Set;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SectionStyleProvider {
    public final HighPriorityProvider highPriorityProvider;
    public Set lowPrioritySections;
    public Set silentSections;

    public SectionStyleProvider(HighPriorityProvider highPriorityProvider) {
        this.highPriorityProvider = highPriorityProvider;
    }
}
