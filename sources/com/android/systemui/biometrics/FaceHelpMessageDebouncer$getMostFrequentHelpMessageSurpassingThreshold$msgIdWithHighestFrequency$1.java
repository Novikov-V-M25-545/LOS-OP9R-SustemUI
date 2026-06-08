package com.android.systemui.biometrics;

import com.android.systemui.deviceentry.shared.model.HelpFaceAuthenticationStatus;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.ListIterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FaceHelpMessageDebouncer$getMostFrequentHelpMessageSurpassingThreshold$msgIdWithHighestFrequency$1 implements Comparator {
    public /* synthetic */ FaceHelpMessageDebouncer this$0;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Object obj3;
        Object objPrevious;
        Map.Entry entry = (Map.Entry) obj;
        Map.Entry entry2 = (Map.Entry) obj2;
        entry.getClass();
        int iIntValue = ((Number) entry.getKey()).intValue();
        int iIntValue2 = ((Number) entry.getValue()).intValue();
        entry2.getClass();
        int iIntValue3 = ((Number) entry2.getKey()).intValue();
        int iIntValue4 = ((Number) entry2.getValue()).intValue();
        if (iIntValue2 != iIntValue4) {
            return Intrinsics.compare(iIntValue2, iIntValue4);
        }
        ArrayList arrayList = (ArrayList) this.this$0.helpFaceAuthStatuses;
        ListIterator listIterator = arrayList.listIterator(arrayList.size());
        while (true) {
            obj3 = null;
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
            if (((HelpFaceAuthenticationStatus) objPrevious).msgId == iIntValue) {
                break;
            }
        }
        objPrevious.getClass();
        long j = ((HelpFaceAuthenticationStatus) objPrevious).createdAt;
        ArrayList arrayList2 = (ArrayList) this.this$0.helpFaceAuthStatuses;
        ListIterator listIterator2 = arrayList2.listIterator(arrayList2.size());
        while (true) {
            if (!listIterator2.hasPrevious()) {
                break;
            }
            Object objPrevious2 = listIterator2.previous();
            if (((HelpFaceAuthenticationStatus) objPrevious2).msgId == iIntValue3) {
                obj3 = objPrevious2;
                break;
            }
        }
        obj3.getClass();
        return Intrinsics.compare(j, ((HelpFaceAuthenticationStatus) obj3).createdAt);
    }
}
