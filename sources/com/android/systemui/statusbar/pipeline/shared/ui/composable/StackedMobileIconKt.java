package com.android.systemui.statusbar.pipeline.shared.ui.composable;

import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.drawscope.DrawScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class StackedMobileIconKt {
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:87:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void StackedMobileIcon(com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModel r17, androidx.compose.ui.Modifier r18, androidx.compose.runtime.Composer r19, int r20, int r21) {
        /*
            Method dump skipped, instruction units count: 589
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.pipeline.shared.ui.composable.StackedMobileIconKt.StackedMobileIcon(com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModel, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0111  */
    /* JADX INFO: renamed from: StackedMobileIcon-sW7UJKQ, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void m2589StackedMobileIconsW7UJKQ(com.android.systemui.statusbar.pipeline.mobile.ui.model.DualSim r16, long r17, java.lang.String r19, androidx.compose.ui.Modifier r20, androidx.compose.runtime.Composer r21, int r22) {
        /*
            Method dump skipped, instruction units count: 339
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.pipeline.shared.ui.composable.StackedMobileIconKt.m2589StackedMobileIconsW7UJKQ(com.android.systemui.statusbar.pipeline.mobile.ui.model.DualSim, long, java.lang.String, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX INFO: renamed from: drawExclamationCutout-4WTKRHQ, reason: not valid java name */
    public static final void m2590drawExclamationCutout4WTKRHQ(DrawScope drawScope, long j) {
        long j2 = StackedMobileIconDimensions.ExclamationDiameterSp;
        float fMo57toPxR2X_6o = drawScope.mo57toPxR2X_6o(j2);
        float f = 2;
        float fMo57toPxR2X_6o2 = drawScope.mo57toPxR2X_6o(j2) / f;
        long j3 = StackedMobileIconDimensions.ExclamationHeightSp;
        float fMo57toPxR2X_6o3 = drawScope.mo57toPxR2X_6o(StackedMobileIconDimensions.ExclamationVerticalSpacing) + drawScope.mo57toPxR2X_6o(j3) + fMo57toPxR2X_6o;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawScope.mo504getSizeNHjbRc() >> 32)) - drawScope.mo57toPxR2X_6o(StackedMobileIconDimensions.ExclamationHorizontalOffset))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawScope.mo504getSizeNHjbRc() & 4294967295L)) - fMo57toPxR2X_6o2)) & 4294967295L);
        int i = (int) (jFloatToRawIntBits >> 32);
        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(Float.intBitsToFloat(i) - fMo57toPxR2X_6o2)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawScope.mo504getSizeNHjbRc() & 4294967295L)) - fMo57toPxR2X_6o3)) & 4294967295L);
        long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(fMo57toPxR2X_6o2)) << 32) | (((long) Float.floatToRawIntBits(fMo57toPxR2X_6o2)) & 4294967295L);
        DrawScope.m492drawCircleVaOC9Bg$default(drawScope, Color.Transparent, drawScope.mo57toPxR2X_6o(StackedMobileIconDimensions.ExclamationCutoutRadiusSp), (((long) Float.floatToRawIntBits(Float.intBitsToFloat(i))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawScope.mo504getSizeNHjbRc() & 4294967295L)) - (fMo57toPxR2X_6o3 / f))) & 4294967295L), 0.0f, null, 5, 56);
        DrawScope.m500drawRoundRectuAw5IA$default(drawScope, j, jFloatToRawIntBits2, (((long) Float.floatToRawIntBits(fMo57toPxR2X_6o)) << 32) | (((long) Float.floatToRawIntBits(drawScope.mo57toPxR2X_6o(j3))) & 4294967295L), jFloatToRawIntBits3, null, 0.0f, 240);
        DrawScope.m492drawCircleVaOC9Bg$default(drawScope, j, fMo57toPxR2X_6o2, jFloatToRawIntBits, 0.0f, null, 0, 120);
    }

    /* JADX INFO: renamed from: drawMobileIconBar-n3YQ8UE$default, reason: not valid java name */
    public static void m2591drawMobileIconBarn3YQ8UE$default(DrawScope drawScope, int i, int i2, long j, long j2, long j3) {
        long jColor = ColorKt.Color(Color.m441getRedimpl(j3), Color.m440getGreenimpl(j3), Color.m438getBlueimpl(j3), 0.3f, Color.m439getColorSpaceimpl(j3));
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32)) / 2;
        DrawScope.m500drawRoundRectuAw5IA$default(drawScope, i >= i2 ? j3 : jColor, j, j2, (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L), null, 0.0f, 240);
    }
}
