package com.android.systemui.accessibility.data.repository;

import android.view.accessibility.AccessibilityManager;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AccessibilityRepositoryImpl$isEnabledFiltered$1$listener$1 implements AccessibilityManager.AccessibilityServicesStateChangeListener {
    public /* synthetic */ ProducerScope $$this$tracedConflatedCallbackFlow;

    @Override // android.view.accessibility.AccessibilityManager.AccessibilityServicesStateChangeListener
    public final void onAccessibilityServicesStateChanged(AccessibilityManager accessibilityManager) {
        ((ProducerCoroutine) this.$$this$tracedConflatedCallbackFlow).mo2676trySendJP2dKIU(Boolean.valueOf(!accessibilityManager.getEnabledAccessibilityServiceList(47).isEmpty()));
    }
}
