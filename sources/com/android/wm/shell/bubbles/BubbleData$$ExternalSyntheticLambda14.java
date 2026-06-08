package com.android.wm.shell.bubbles;

import android.content.pm.ShortcutInfo;
import java.util.Set;
import java.util.function.Predicate;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BubbleData$$ExternalSyntheticLambda14 implements Predicate {
    public /* synthetic */ String f$0;
    public /* synthetic */ Set f$1;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        ShortcutInfo shortcutInfo;
        String str = this.f$0;
        Set set = this.f$1;
        Bubble bubble = (Bubble) obj;
        boolean zEquals = str.equals(bubble.mPackageName);
        boolean zHasMetadataShortcutId = bubble.hasMetadataShortcutId();
        if (zEquals && zHasMetadataShortcutId) {
            boolean z = bubble.hasMetadataShortcutId() && (shortcutInfo = bubble.mShortcutInfo) != null && shortcutInfo.isEnabled() && set.contains(bubble.mShortcutInfo.getId());
            if (zEquals && !z) {
                return true;
            }
        }
        return false;
    }
}
