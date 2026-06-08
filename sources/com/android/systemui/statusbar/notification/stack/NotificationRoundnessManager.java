package com.android.systemui.statusbar.notification.stack;

import com.android.keyguard.KeyguardUpdateMonitor$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.statusbar.notification.Roundable;
import com.android.systemui.statusbar.notification.SourceType$Companion$from$1;
import com.android.systemui.statusbar.notification.TopBottomRoundness;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationRoundnessManager implements Dumpable {
    public static final SourceType$Companion$from$1 DISMISS_ANIMATION = SourceType$Companion$from$1.from("DismissAnimation");
    public HashSet mAnimatedChildren;
    public List mCurrentRoundables;
    public boolean mIsClearAllInProgress;
    public boolean mRoundForPulsingViews;

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(new StringBuilder("roundForPulsingViews="), this.mRoundForPulsingViews, printWriter, "isClearAllInProgress="), this.mIsClearAllInProgress, printWriter);
    }

    public final void setRoundnessForAffectedViews(List list, boolean z) {
        ArrayList arrayList = (ArrayList) list;
        if (arrayList.size() != this.mCurrentRoundables.size()) {
            return;
        }
        boolean z2 = false;
        for (int i = 0; i < arrayList.size(); i++) {
            Roundable roundable = (Roundable) this.mCurrentRoundables.get(i);
            TopBottomRoundness topBottomRoundness = (TopBottomRoundness) arrayList.get(i);
            if (roundable != null) {
                SourceType$Companion$from$1 sourceType$Companion$from$1 = DISMISS_ANIMATION;
                if (z2) {
                    roundable.requestRoundness(topBottomRoundness.topRoundness, topBottomRoundness.bottomRoundness, sourceType$Companion$from$1, z);
                } else {
                    roundable.requestBottomRoundness(topBottomRoundness.bottomRoundness, sourceType$Companion$from$1, z);
                    z2 = true;
                }
            }
        }
    }

    public final void setViewsAffectedBySwipe(List list) {
        ArrayList arrayList = new ArrayList(this.mCurrentRoundables);
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (list.contains(arrayList.get(i2))) {
                arrayList.set(i2, null);
            }
        }
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Roundable roundable = (Roundable) obj;
            if (roundable != null) {
                roundable.requestRoundnessReset(DISMISS_ANIMATION);
            }
        }
        this.mCurrentRoundables = list;
    }
}
