package com.android.compose.animation;

import android.view.View;
import android.view.ViewGroup;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.shape.PxCornerSize;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.ContentColorKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.geometry.RoundRect;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.graphics.OutlineKt;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import com.android.systemui.animation.Expandable;
import com.android.systemui.animation.TransitionAnimator;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ExpandableKt {
    /* JADX WARN: Removed duplicated region for block: B:69:0x01a8  */
    /* JADX INFO: renamed from: AnimatedContentInOverlay-CISuavA, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void m820AnimatedContentInOverlayCISuavA(kotlin.jvm.functions.Function0 r23, long r24, android.view.ViewGroupOverlay r26, com.android.compose.animation.ExpandableControllerImpl r27, kotlin.jvm.functions.Function3 r28, android.view.View r29, kotlin.jvm.functions.Function1 r30, androidx.compose.ui.unit.Density r31, androidx.compose.runtime.Composer r32, int r33) {
        /*
            Method dump skipped, instruction units count: 499
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.animation.ExpandableKt.m820AnimatedContentInOverlayCISuavA(kotlin.jvm.functions.Function0, long, android.view.ViewGroupOverlay, com.android.compose.animation.ExpandableControllerImpl, kotlin.jvm.functions.Function3, android.view.View, kotlin.jvm.functions.Function1, androidx.compose.ui.unit.Density, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:143:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x041d  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x04a7  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0569  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x05fe  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x060a  */
    /* JADX WARN: Removed duplicated region for block: B:259:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00ef  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void Expandable(com.android.compose.animation.ExpandableControllerImpl r25, androidx.compose.ui.Modifier r26, kotlin.jvm.functions.Function1 r27, java.lang.String r28, androidx.compose.foundation.interaction.MutableInteractionSource r29, boolean r30, boolean r31, kotlin.jvm.functions.Function3 r32, androidx.compose.runtime.Composer r33, int r34, int r35) {
        /*
            Method dump skipped, instruction units count: 1583
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.animation.ExpandableKt.Expandable(com.android.compose.animation.ExpandableControllerImpl, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, java.lang.String, androidx.compose.foundation.interaction.MutableInteractionSource, boolean, boolean, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:155:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0115  */
    /* JADX INFO: renamed from: Expandable-d-u11N4, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void m821Expandabledu11N4(long r29, androidx.compose.ui.graphics.Shape r31, androidx.compose.ui.Modifier r32, long r33, androidx.compose.foundation.BorderStroke r35, kotlin.jvm.functions.Function1 r36, java.lang.String r37, androidx.compose.foundation.interaction.MutableInteractionSource r38, boolean r39, boolean r40, kotlin.jvm.functions.Function3 r41, androidx.compose.runtime.Composer r42, int r43, int r44, int r45) {
        /*
            Method dump skipped, instruction units count: 608
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.animation.ExpandableKt.m821Expandabledu11N4(long, androidx.compose.ui.graphics.Shape, androidx.compose.ui.Modifier, long, androidx.compose.foundation.BorderStroke, kotlin.jvm.functions.Function1, java.lang.String, androidx.compose.foundation.interaction.MutableInteractionSource, boolean, boolean, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int, int):void");
    }

    /* JADX INFO: renamed from: WrappedContent-3IgeMak, reason: not valid java name */
    public static final void m822WrappedContent3IgeMak(Expandable expandable, long j, boolean z, Function3 function3, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-91621291);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(expandable) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(j) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function3) ? LineageHardwareManager.FEATURE_TOUCH_HOVERING : LineageHardwareManager.FEATURE_VIBRATOR;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.compose.animation.WrappedContent (Expandable.kt:331)");
            }
            ExpandableKt$$ExternalSyntheticLambda15 expandableKt$$ExternalSyntheticLambda15 = new ExpandableKt$$ExternalSyntheticLambda15();
            expandableKt$$ExternalSyntheticLambda15.f$0 = z;
            expandableKt$$ExternalSyntheticLambda15.f$1 = function3;
            expandableKt$$ExternalSyntheticLambda15.f$2 = expandable;
            VarHandle.storeStoreFence();
            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-242023019, true, expandableKt$$ExternalSyntheticLambda15, composerStartRestartGroup, 54);
            if (j != 16) {
                composerStartRestartGroup.startReplaceGroup(2110296546);
                CompositionLocalKt.CompositionLocalProvider(ContentColorKt.LocalContentColor.provides(Color.m434boximpl(j)), composableLambdaRememberComposableLambda, composerStartRestartGroup, 56);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(2110406317);
                ((ComposableLambdaImpl) composableLambdaRememberComposableLambda).invoke((Object) composerStartRestartGroup, (Object) 6);
                composerStartRestartGroup.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ExpandableKt$$ExternalSyntheticLambda16 expandableKt$$ExternalSyntheticLambda16 = new ExpandableKt$$ExternalSyntheticLambda16();
            expandableKt$$ExternalSyntheticLambda16.f$0 = expandable;
            expandableKt$$ExternalSyntheticLambda16.f$1 = j;
            expandableKt$$ExternalSyntheticLambda16.f$2 = z;
            expandableKt$$ExternalSyntheticLambda16.f$3 = function3;
            expandableKt$$ExternalSyntheticLambda16.f$4 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(expandableKt$$ExternalSyntheticLambda16);
        }
    }

    public static final Modifier clickModifier(ExpandableControllerImpl expandableControllerImpl, Function1 function1, String str, MutableInteractionSource mutableInteractionSource) {
        if (function1 == null) {
            return Modifier.Companion;
        }
        if (mutableInteractionSource != null) {
            Modifier.Companion companion = Modifier.Companion;
            ExpandableKt$$ExternalSyntheticLambda12 expandableKt$$ExternalSyntheticLambda12 = new ExpandableKt$$ExternalSyntheticLambda12(0);
            expandableKt$$ExternalSyntheticLambda12.f$0 = function1;
            expandableKt$$ExternalSyntheticLambda12.f$1 = expandableControllerImpl;
            VarHandle.storeStoreFence();
            return ClickableKt.m40clickableO2vRcR0$default(companion, mutableInteractionSource, null, false, str, null, expandableKt$$ExternalSyntheticLambda12, 20);
        }
        Modifier modifierClip = ClipKt.clip(Modifier.Companion, expandableControllerImpl.shape);
        ExpandableKt$$ExternalSyntheticLambda12 expandableKt$$ExternalSyntheticLambda122 = new ExpandableKt$$ExternalSyntheticLambda12(1);
        expandableKt$$ExternalSyntheticLambda122.f$0 = function1;
        expandableKt$$ExternalSyntheticLambda122.f$1 = expandableControllerImpl;
        VarHandle.storeStoreFence();
        return ClickableKt.m41clickableoSLSa3U$default(modifierClip, false, str, null, expandableKt$$ExternalSyntheticLambda122, 13);
    }

    /* JADX INFO: renamed from: drawBackground-HilfTbk, reason: not valid java name */
    public static final void m823drawBackgroundHilfTbk(ContentDrawScope contentDrawScope, TransitionAnimator.State state, long j, BorderStroke borderStroke, long j2) {
        float f = state.topCornerRadius;
        float f2 = state.bottomCornerRadius;
        if (f == f2) {
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f)) & 4294967295L);
            DrawScope.m500drawRoundRectuAw5IA$default(contentDrawScope, j, 0L, j2, jFloatToRawIntBits, null, 0.0f, 242);
            if (borderStroke != null) {
                LayoutNodeDrawScope layoutNodeDrawScope = (LayoutNodeDrawScope) contentDrawScope;
                float fMo58toPx0680j_4 = layoutNodeDrawScope.mo58toPx0680j_4(borderStroke.width);
                float f3 = fMo58toPx0680j_4 / 2;
                Stroke stroke = new Stroke(fMo58toPx0680j_4, 0.0f, 0, 0, null, 30);
                DrawScope.m499drawRoundRectZuiqVtQ$default(layoutNodeDrawScope, borderStroke.brush, (((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(f3)) & 4294967295L), (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j2 >> 32)) - fMo58toPx0680j_4)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j2 & 4294967295L)) - fMo58toPx0680j_4)) & 4294967295L), m824shrinkKibmq7A(f3, jFloatToRawIntBits), 0.0f, stroke, 208);
                return;
            }
            return;
        }
        RoundedCornerShape roundedCornerShape = RoundedCornerShapeKt.CircleShape;
        PxCornerSize pxCornerSize = new PxCornerSize();
        pxCornerSize.size = f;
        VarHandle.storeStoreFence();
        PxCornerSize pxCornerSize2 = new PxCornerSize();
        pxCornerSize2.size = f;
        VarHandle.storeStoreFence();
        PxCornerSize pxCornerSize3 = new PxCornerSize();
        pxCornerSize3.size = f2;
        VarHandle.storeStoreFence();
        PxCornerSize pxCornerSize4 = new PxCornerSize();
        pxCornerSize4.size = f2;
        VarHandle.storeStoreFence();
        RoundedCornerShape roundedCornerShape2 = new RoundedCornerShape(pxCornerSize, pxCornerSize2, pxCornerSize3, pxCornerSize4);
        LayoutNodeDrawScope layoutNodeDrawScope2 = (LayoutNodeDrawScope) contentDrawScope;
        Outline outlineMo45createOutlinePq9zytI = roundedCornerShape2.mo45createOutlinePq9zytI(j2, layoutNodeDrawScope2.getLayoutDirection(), layoutNodeDrawScope2);
        OutlineKt.m457drawOutlinewDX37Ww$default(layoutNodeDrawScope2, outlineMo45createOutlinePq9zytI, j, 0.0f, 60);
        if (borderStroke != null) {
            float fMo58toPx0680j_42 = layoutNodeDrawScope2.mo58toPx0680j_4(borderStroke.width);
            RoundRect roundRect = ((Outline.Rounded) outlineMo45createOutlinePq9zytI).roundRect;
            AndroidPath androidPathPath = AndroidPath_androidKt.Path();
            AndroidPath.addRoundRect$default(androidPathPath, roundRect);
            AndroidPath androidPathPath2 = AndroidPath_androidKt.Path();
            AndroidPath.addRoundRect$default(androidPathPath2, new RoundRect(fMo58toPx0680j_42, fMo58toPx0680j_42, roundRect.getWidth() - fMo58toPx0680j_42, roundRect.getHeight() - fMo58toPx0680j_42, m824shrinkKibmq7A(fMo58toPx0680j_42, roundRect.topLeftCornerRadius), m824shrinkKibmq7A(fMo58toPx0680j_42, roundRect.topRightCornerRadius), m824shrinkKibmq7A(fMo58toPx0680j_42, roundRect.bottomRightCornerRadius), m824shrinkKibmq7A(fMo58toPx0680j_42, roundRect.bottomLeftCornerRadius)));
            androidPathPath.m426opN5in7k0(androidPathPath, androidPathPath2, 0);
            DrawScope.m495drawPathGBMwjPU$default(layoutNodeDrawScope2, androidPathPath, borderStroke.brush, 0.0f, null, 60);
        }
    }

    public static final void measureAndLayoutComposeViewInOverlay(View view, TransitionAnimator.State state) {
        view.measure(View.MeasureSpec.makeSafeMeasureSpec(state.getWidth(), 1073741824), View.MeasureSpec.makeSafeMeasureSpec(state.getHeight(), 1073741824));
        int[] locationOnScreen = ((ViewGroup) view.getParent()).getLocationOnScreen();
        int i = locationOnScreen[0];
        int i2 = locationOnScreen[1];
        view.layout(state.left - i, state.top - i2, state.right - i, state.bottom - i2);
    }

    /* JADX INFO: renamed from: shrink-Kibmq7A, reason: not valid java name */
    public static final long m824shrinkKibmq7A(float f, long j) {
        float fMax = Math.max(0.0f, Float.intBitsToFloat((int) (j >> 32)) - f);
        float fMax2 = Math.max(0.0f, Float.intBitsToFloat((int) (j & 4294967295L)) - f);
        return (((long) Float.floatToRawIntBits(fMax)) << 32) | (((long) Float.floatToRawIntBits(fMax2)) & 4294967295L);
    }
}
