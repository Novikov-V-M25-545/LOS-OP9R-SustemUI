package com.android.wm.shell.bubbles;

import android.content.LocusId;
import android.view.View;
import java.util.function.Predicate;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BubbleData$$ExternalSyntheticLambda7 implements Predicate {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ BubbleData$$ExternalSyntheticLambda7(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                return !((Bubble) obj).equals(((BubbleData) obj2).mSelectedBubble);
            case 1:
                return ((LocusId) obj2).equals(((Bubble) obj).mLocusId);
            default:
                View view = (View) obj2;
                BadgedImageView badgedImageView = ((Bubble) obj).mIconView;
                return badgedImageView != null && badgedImageView.equals(view);
        }
    }
}
