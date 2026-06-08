package com.android.systemui.accessibility.data.repository;

import android.view.accessibility.AccessibilityManager;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AccessibilityRepositoryKt$sam$android_view_accessibility_AccessibilityManager_TouchExplorationStateChangeListener$0 implements AccessibilityManager.TouchExplorationStateChangeListener {
    public /* synthetic */ Function1 function;

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public final /* synthetic */ void onTouchExplorationStateChanged(boolean z) {
        this.function.invoke(Boolean.valueOf(z));
    }
}
