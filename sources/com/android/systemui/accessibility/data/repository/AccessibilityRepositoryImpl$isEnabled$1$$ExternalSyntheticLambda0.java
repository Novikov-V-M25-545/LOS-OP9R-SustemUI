package com.android.systemui.accessibility.data.repository;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AccessibilityRepositoryImpl$isEnabled$1$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AccessibilityRepositoryImpl f$0;
    public /* synthetic */ Object f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                AccessibilityRepositoryImpl accessibilityRepositoryImpl = this.f$0;
                accessibilityRepositoryImpl.manager.removeAccessibilityStateChangeListener((AccessibilityRepositoryKt$sam$android_view_accessibility_AccessibilityManager_AccessibilityStateChangeListener$0) this.f$1);
                break;
            case 1:
                AccessibilityRepositoryImpl accessibilityRepositoryImpl2 = this.f$0;
                accessibilityRepositoryImpl2.manager.removeAccessibilityServicesStateChangeListener((AccessibilityRepositoryImpl$isEnabledFiltered$1$listener$1) this.f$1);
                break;
            default:
                AccessibilityRepositoryImpl accessibilityRepositoryImpl3 = this.f$0;
                accessibilityRepositoryImpl3.manager.removeTouchExplorationStateChangeListener((AccessibilityRepositoryKt$sam$android_view_accessibility_AccessibilityManager_TouchExplorationStateChangeListener$0) this.f$1);
                break;
        }
        return Unit.INSTANCE;
    }
}
