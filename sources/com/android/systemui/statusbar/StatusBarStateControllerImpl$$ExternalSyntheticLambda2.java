package com.android.systemui.statusbar;

import com.android.systemui.DejankUtils;
import java.util.ArrayList;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StatusBarStateControllerImpl$$ExternalSyntheticLambda2 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ StatusBarStateControllerImpl f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        StatusBarStateControllerImpl statusBarStateControllerImpl = this.f$0;
        switch (i) {
            case 0:
                statusBarStateControllerImpl.getClass();
                if (((Boolean) obj).booleanValue()) {
                    statusBarStateControllerImpl.mLeaveOpenOnKeyguardHide = false;
                }
                break;
            default:
                float fFloatValue = ((Float) obj).floatValue();
                statusBarStateControllerImpl.getClass();
                int i2 = 0;
                boolean z = fFloatValue > 0.0f;
                if (statusBarStateControllerImpl.mIsExpanded != z) {
                    statusBarStateControllerImpl.mIsExpanded = z;
                    DejankUtils.startDetectingBlockingIpcs("StatusBarStateControllerImpl#setIsExpanded");
                    ArrayList arrayList = new ArrayList(statusBarStateControllerImpl.mListeners);
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj2 = arrayList.get(i2);
                        i2++;
                        ((SysuiStatusBarStateController$RankedListener) obj2).mListener.onExpandedChanged(statusBarStateControllerImpl.mIsExpanded);
                    }
                    DejankUtils.stopDetectingBlockingIpcs("StatusBarStateControllerImpl#setIsExpanded");
                }
                break;
        }
    }
}
