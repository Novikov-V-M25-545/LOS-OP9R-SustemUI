package com.android.wm.shell.bubbles;

import android.content.LocusId;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import java.lang.invoke.VarHandle;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BubbleController$$ExternalSyntheticLambda9 implements ShellTaskOrganizer.LocusIdListener {
    public /* synthetic */ BubbleController f$0;

    @Override // com.android.wm.shell.ShellTaskOrganizer.LocusIdListener
    public final void onVisibilityChanged(int i, LocusId locusId, boolean z) {
        BubbleData bubbleData = this.f$0.mBubbleData;
        bubbleData.getClass();
        if (locusId == null) {
            return;
        }
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES, 5004922702703375966L, 28, String.valueOf(locusId.getId()), Boolean.valueOf(z), Long.valueOf(i));
        }
        List list = bubbleData.mBubbles;
        BubbleData$$ExternalSyntheticLambda7 bubbleData$$ExternalSyntheticLambda7 = new BubbleData$$ExternalSyntheticLambda7(1);
        bubbleData$$ExternalSyntheticLambda7.f$0 = locusId;
        VarHandle.storeStoreFence();
        Bubble bubbleWithPredicate = BubbleData.getBubbleWithPredicate(list, bubbleData$$ExternalSyntheticLambda7);
        if (!z || (bubbleWithPredicate != null && bubbleWithPredicate.getTaskId() == i)) {
            bubbleData.mVisibleLocusIds.remove(locusId);
        } else {
            bubbleData.mVisibleLocusIds.add(locusId);
        }
        if (bubbleWithPredicate == null && (bubbleWithPredicate = (Bubble) bubbleData.mSuppressedBubbles.get(locusId)) == null) {
            return;
        }
        boolean z2 = bubbleData.mSuppressedBubbles.get(locusId) != null;
        if (z && !z2 && (bubbleWithPredicate.mFlags & 4) != 0 && i != bubbleWithPredicate.getTaskId()) {
            bubbleData.mSuppressedBubbles.put(locusId, bubbleWithPredicate);
            bubbleData.doSuppress(bubbleWithPredicate);
            bubbleData.dispatchPendingChanges();
        } else {
            if (z) {
                return;
            }
            Bubble bubble = (Bubble) bubbleData.mSuppressedBubbles.remove(locusId);
            if (bubble != null) {
                bubbleData.doUnsuppress(bubble);
            }
            bubbleData.dispatchPendingChanges();
        }
    }
}
