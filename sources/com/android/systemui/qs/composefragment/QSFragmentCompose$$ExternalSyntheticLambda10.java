package com.android.systemui.qs.composefragment;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class QSFragmentCompose$$ExternalSyntheticLambda10 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ QSFragmentCompose f$0;

    public /* synthetic */ QSFragmentCompose$$ExternalSyntheticLambda10(int i) {
        this.$r8$classId = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b4  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invoke() {
        /*
            r4 = this;
            int r0 = r4.$r8$classId
            com.android.systemui.qs.composefragment.QSFragmentCompose r4 = r4.f$0
            switch(r0) {
                case 0: goto L89;
                case 1: goto L41;
                case 2: goto L37;
                case 3: goto L29;
                case 4: goto L18;
                default: goto L7;
            }
        L7:
            com.android.systemui.qs.composefragment.viewmodel.QSFragmentComposeViewModel r4 = r4.viewModel
            if (r4 != 0) goto Lc
            r4 = 0
        Lc:
            androidx.compose.runtime.DerivedSnapshotState r4 = r4.isQsFullyCollapsed$delegate
            java.lang.Object r4 = r4.getValue()
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            r4.booleanValue()
            return r4
        L18:
            com.android.systemui.qs.composefragment.viewmodel.QSFragmentComposeViewModel r4 = r4.viewModel
            if (r4 != 0) goto L1d
            r4 = 0
        L1d:
            androidx.compose.runtime.DerivedSnapshotState r4 = r4.isQsFullyExpanded$delegate
            java.lang.Object r4 = r4.getValue()
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            r4.booleanValue()
            return r4
        L29:
            com.android.systemui.qs.composefragment.viewmodel.QSFragmentComposeViewModel r4 = r4.viewModel
            if (r4 != 0) goto L2e
            r4 = 0
        L2e:
            boolean r4 = r4.isQsVisibleAndAnyShadeExpanded()
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            return r4
        L37:
            com.android.systemui.qs.composefragment.viewmodel.QSFragmentComposeViewModel r4 = r4.viewModel
            if (r4 != 0) goto L3c
            r4 = 0
        L3c:
            com.android.systemui.qs.composefragment.viewmodel.QSFragmentComposeViewModel$QSExpansionState r4 = r4.getExpansionState()
            return r4
        L41:
            com.android.systemui.qs.composefragment.viewmodel.QSFragmentComposeViewModel r0 = r4.viewModel
            r1 = 0
            if (r0 != 0) goto L47
            r0 = r1
        L47:
            boolean r0 = r0.isQsVisibleAndAnyShadeExpanded()
            if (r0 == 0) goto L83
            com.android.systemui.qs.composefragment.viewmodel.QSFragmentComposeViewModel r0 = r4.viewModel
            if (r0 != 0) goto L52
            r0 = r1
        L52:
            com.android.systemui.qs.composefragment.viewmodel.QSFragmentComposeViewModel$QSExpansionState r0 = r0.getExpansionState()
            float r0 = r0.progress
            r2 = 2
            float r2 = (float) r2
            r3 = 897988541(0x358637bd, float:1.0E-6)
            float r3 = r3 * r2
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 <= 0) goto L83
            com.android.systemui.qs.composefragment.viewmodel.QSFragmentComposeViewModel r0 = r4.viewModel
            if (r0 != 0) goto L67
            r0 = r1
        L67:
            boolean r0 = r0.isEditing()
            if (r0 != 0) goto L83
            com.android.systemui.qs.composefragment.viewmodel.QSFragmentComposeViewModel r4 = r4.viewModel
            if (r4 != 0) goto L72
            goto L73
        L72:
            r1 = r4
        L73:
            androidx.compose.runtime.ParcelableSnapshotMutableState r4 = r1.isStackScrollerOverscrolling$delegate
            java.lang.Object r4 = r4.getValue()
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 != 0) goto L83
            r4 = 1
            goto L84
        L83:
            r4 = 0
        L84:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            return r4
        L89:
            com.android.systemui.qs.composefragment.viewmodel.QSFragmentComposeViewModel r0 = r4.viewModel
            r1 = 0
            if (r0 != 0) goto L8f
            r0 = r1
        L8f:
            boolean r0 = r0.isQsVisibleAndAnyShadeExpanded()
            if (r0 == 0) goto Lb4
            com.android.systemui.qs.composefragment.viewmodel.QSFragmentComposeViewModel r0 = r4.viewModel
            if (r0 != 0) goto L9a
            r0 = r1
        L9a:
            com.android.systemui.qs.composefragment.viewmodel.QSFragmentComposeViewModel$QSExpansionState r0 = r0.getExpansionState()
            float r0 = r0.progress
            r2 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 >= 0) goto Lb4
            com.android.systemui.qs.composefragment.viewmodel.QSFragmentComposeViewModel r4 = r4.viewModel
            if (r4 != 0) goto Lab
            goto Lac
        Lab:
            r1 = r4
        Lac:
            boolean r4 = r1.isEditing()
            if (r4 != 0) goto Lb4
            r4 = 1
            goto Lb5
        Lb4:
            r4 = 0
        Lb5:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.composefragment.QSFragmentCompose$$ExternalSyntheticLambda10.invoke():java.lang.Object");
    }
}
