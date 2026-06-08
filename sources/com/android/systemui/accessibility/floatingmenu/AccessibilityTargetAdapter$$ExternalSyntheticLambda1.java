package com.android.systemui.accessibility.floatingmenu;

import com.android.systemui.accessibility.floatingmenu.AccessibilityTargetAdapter;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AccessibilityTargetAdapter$$ExternalSyntheticLambda1 implements Consumer {
    public /* synthetic */ AccessibilityTargetAdapter f$0;
    public /* synthetic */ AccessibilityTargetAdapter.ViewHolder f$1;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        AccessibilityTargetAdapter accessibilityTargetAdapter = this.f$0;
        AccessibilityTargetAdapter.ViewHolder viewHolder = this.f$1;
        accessibilityTargetAdapter.getClass();
        if ((obj instanceof Integer) && ((Integer) obj).intValue() == 1) {
            accessibilityTargetAdapter.updateHearingDeviceStatusDrawable(viewHolder, accessibilityTargetAdapter.mHearingDeviceStatus);
        }
    }
}
