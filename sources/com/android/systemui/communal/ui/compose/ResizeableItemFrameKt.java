package com.android.systemui.communal.ui.compose;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.lazy.grid.GridItemSpan;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import com.android.systemui.communal.ui.viewmodel.ResizeableItemFrameViewModel;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function2;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ResizeableItemFrameKt {
    /* JADX WARN: Removed duplicated region for block: B:119:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x010a  */
    /* JADX INFO: renamed from: DragHandle-xfWV6H8, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void m956DragHandlexfWV6H8(com.android.systemui.communal.ui.viewmodel.DragHandle r21, androidx.compose.foundation.gestures.AnchoredDraggableState r22, float r23, float r24, androidx.compose.ui.graphics.SolidColor r25, kotlin.jvm.functions.Function0 r26, androidx.compose.ui.Modifier r27, androidx.compose.runtime.Composer r28, int r29) {
        /*
            Method dump skipped, instruction units count: 551
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.ui.compose.ResizeableItemFrameKt.m956DragHandlexfWV6H8(com.android.systemui.communal.ui.viewmodel.DragHandle, androidx.compose.foundation.gestures.AnchoredDraggableState, float, float, androidx.compose.ui.graphics.SolidColor, kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:145:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0410  */
    /* JADX INFO: renamed from: ResizableItemFrame-kAcpLy0, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void m957ResizableItemFramekAcpLy0(java.lang.String r33, long r34, androidx.compose.foundation.lazy.grid.LazyGridState r36, androidx.compose.foundation.layout.PaddingValues r37, androidx.compose.foundation.layout.Arrangement.SpacedAligned r38, androidx.compose.ui.Modifier r39, boolean r40, float r41, float r42, long r43, float r45, float r46, int r47, int r48, kotlin.jvm.functions.Function0 r49, com.android.systemui.communal.ui.viewmodel.ResizeableItemFrameViewModel r50, kotlin.jvm.functions.Function1 r51, kotlin.jvm.functions.Function2 r52, androidx.compose.runtime.Composer r53, int r54, int r55) {
        /*
            Method dump skipped, instruction units count: 1144
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.ui.compose.ResizeableItemFrameKt.m957ResizableItemFramekAcpLy0(java.lang.String, long, androidx.compose.foundation.lazy.grid.LazyGridState, androidx.compose.foundation.layout.PaddingValues, androidx.compose.foundation.layout.Arrangement$SpacedAligned, androidx.compose.ui.Modifier, boolean, float, float, long, float, float, int, int, kotlin.jvm.functions.Function0, com.android.systemui.communal.ui.viewmodel.ResizeableItemFrameViewModel, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX INFO: renamed from: UpdateGridLayoutInfo-PiiTyQc, reason: not valid java name */
    public static final void m958UpdateGridLayoutInfoPiiTyQc(ResizeableItemFrameViewModel resizeableItemFrameViewModel, String str, LazyGridState lazyGridState, PaddingValues paddingValues, Arrangement.SpacedAligned spacedAligned, int i, int i2, long j, Composer composer, int i3) {
        int i4;
        int i5;
        int i6;
        long j2;
        Object resizeableItemFrameKt$UpdateGridLayoutInfo$1$1;
        Object[] objArr;
        ResizeableItemFrameViewModel resizeableItemFrameViewModel2 = resizeableItemFrameViewModel;
        String str2 = str;
        LazyGridState lazyGridState2 = lazyGridState;
        PaddingValues paddingValues2 = paddingValues;
        Arrangement.SpacedAligned spacedAligned2 = spacedAligned;
        Composer composerStartRestartGroup = composer.startRestartGroup(1899037231);
        if ((i3 & 6) == 0) {
            i4 = (composerStartRestartGroup.changedInstance(resizeableItemFrameViewModel2) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerStartRestartGroup.changed(str2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= composerStartRestartGroup.changed(lazyGridState2) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= composerStartRestartGroup.changed(paddingValues2) ? 2048 : LineageHardwareManager.FEATURE_VIBRATOR;
        }
        if ((i3 & 24576) == 0) {
            i4 |= composerStartRestartGroup.changed(spacedAligned2) ? LineageHardwareManager.FEATURE_READING_ENHANCEMENT : LineageHardwareManager.FEATURE_DISPLAY_MODES;
        }
        if ((i3 & 196608) == 0) {
            i4 |= composerStartRestartGroup.changed(i) ? LineageHardwareManager.FEATURE_COLOR_BALANCE : 65536;
        }
        if ((i3 & 1572864) == 0) {
            i4 |= composerStartRestartGroup.changed(i2) ? 1048576 : LineageHardwareManager.FEATURE_TOUCHSCREEN_GESTURES;
        }
        if ((i3 & 12582912) == 0) {
            i4 |= composerStartRestartGroup.changed(1) ? 8388608 : 4194304;
        }
        if ((i3 & 100663296) == 0) {
            i4 |= composerStartRestartGroup.changed(j) ? 67108864 : 33554432;
        }
        if (composerStartRestartGroup.shouldExecute((38347923 & i4) != 38347922, i4 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.communal.ui.compose.UpdateGridLayoutInfo (ResizeableItemFrame.kt:75)");
            }
            Density density = (Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity());
            int i7 = i4;
            Object[] objArr2 = {density, resizeableItemFrameViewModel, str2, lazyGridState2, paddingValues2, spacedAligned2, Integer.valueOf(i), Integer.valueOf(i2), 1, GridItemSpan.m155boximpl(j)};
            boolean zChanged = composerStartRestartGroup.changed(density) | ((57344 & i7) == 16384) | ((i7 & 7168) == 2048) | ((i7 & 896) == 256) | ((i7 & 112) == 32) | composerStartRestartGroup.changedInstance(resizeableItemFrameViewModel) | ((3670016 & i7) == 1048576) | ((458752 & i7) == 131072) | ((234881024 & i7) == 67108864) | ((29360128 & i7) == 8388608);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                str2 = str;
                spacedAligned2 = spacedAligned;
                i5 = i2;
                objArr = objArr2;
                i6 = i;
                resizeableItemFrameViewModel2 = resizeableItemFrameViewModel;
                j2 = j;
                resizeableItemFrameKt$UpdateGridLayoutInfo$1$1 = new ResizeableItemFrameKt$UpdateGridLayoutInfo$1$1(density, spacedAligned2, paddingValues, lazyGridState, str2, resizeableItemFrameViewModel2, i5, i6, j2, 1, null);
                paddingValues2 = paddingValues;
                lazyGridState2 = lazyGridState;
                composerStartRestartGroup.updateRememberedValue(resizeableItemFrameKt$UpdateGridLayoutInfo$1$1);
            } else {
                str2 = str;
                paddingValues2 = paddingValues;
                spacedAligned2 = spacedAligned;
                i5 = i2;
                resizeableItemFrameKt$UpdateGridLayoutInfo$1$1 = objRememberedValue;
                i6 = i;
                j2 = j;
                lazyGridState2 = lazyGridState;
                objArr = objArr2;
                resizeableItemFrameViewModel2 = resizeableItemFrameViewModel;
            }
            EffectsKt.LaunchedEffect(objArr, (Function2) resizeableItemFrameKt$UpdateGridLayoutInfo$1$1, composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            i5 = i2;
            i6 = i;
            j2 = j;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ResizeableItemFrameKt$$ExternalSyntheticLambda0 resizeableItemFrameKt$$ExternalSyntheticLambda0 = new ResizeableItemFrameKt$$ExternalSyntheticLambda0();
            resizeableItemFrameKt$$ExternalSyntheticLambda0.f$0 = resizeableItemFrameViewModel2;
            resizeableItemFrameKt$$ExternalSyntheticLambda0.f$1 = str2;
            resizeableItemFrameKt$$ExternalSyntheticLambda0.f$2 = lazyGridState2;
            resizeableItemFrameKt$$ExternalSyntheticLambda0.f$3 = paddingValues2;
            resizeableItemFrameKt$$ExternalSyntheticLambda0.f$4 = spacedAligned2;
            resizeableItemFrameKt$$ExternalSyntheticLambda0.f$5 = i6;
            resizeableItemFrameKt$$ExternalSyntheticLambda0.f$6 = i5;
            resizeableItemFrameKt$$ExternalSyntheticLambda0.f$8 = j2;
            resizeableItemFrameKt$$ExternalSyntheticLambda0.f$9 = i3;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(resizeableItemFrameKt$$ExternalSyntheticLambda0);
        }
    }
}
