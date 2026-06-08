package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import android.content.Context;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.foundation.lazy.grid.GridCells$Fixed;
import androidx.compose.foundation.lazy.grid.LazyGridDslKt;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.LookaheadScopeKt;
import com.android.compose.animation.ExpandableControllerImpl;
import com.android.compose.animation.ExpandableControllerKt;
import com.android.compose.animation.ExpandableKt;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.haptics.msdl.qs.TileHapticsViewModel;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.qs.panels.ui.viewmodel.IconProvider;
import com.android.systemui.qs.panels.ui.viewmodel.TileViewModel;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class TileKt {
    /* JADX WARN: Removed duplicated region for block: B:41:0x00f8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void LargeStaticTile(com.android.systemui.qs.panels.ui.viewmodel.TileUiState r20, com.android.systemui.qs.panels.ui.viewmodel.IconProvider r21, androidx.compose.ui.Modifier r22, androidx.compose.runtime.Composer r23, int r24) {
        /*
            Method dump skipped, instruction units count: 355
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.ui.compose.infinitegrid.TileKt.LargeStaticTile(com.android.systemui.qs.panels.ui.viewmodel.TileUiState, com.android.systemui.qs.panels.ui.viewmodel.IconProvider, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:135:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x021e A[Catch: all -> 0x03b4, TryCatch #0 {all -> 0x03b4, blocks: (B:103:0x0149, B:105:0x0153, B:106:0x0158, B:108:0x016b, B:109:0x016e, B:113:0x0184, B:115:0x0190, B:118:0x01a1, B:122:0x01bb, B:126:0x01ca, B:128:0x01d0, B:132:0x01dd, B:133:0x01e6, B:141:0x0217, B:143:0x021e, B:146:0x0236, B:148:0x0275, B:150:0x02b4, B:152:0x02be, B:155:0x02d3, B:157:0x02e8, B:158:0x02ed, B:160:0x02fb, B:161:0x02fe, B:163:0x031d, B:164:0x0355, B:154:0x02c6, B:149:0x02a5, B:145:0x0226, B:117:0x0198), top: B:177:0x0149 }] */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0226 A[Catch: all -> 0x03b4, TryCatch #0 {all -> 0x03b4, blocks: (B:103:0x0149, B:105:0x0153, B:106:0x0158, B:108:0x016b, B:109:0x016e, B:113:0x0184, B:115:0x0190, B:118:0x01a1, B:122:0x01bb, B:126:0x01ca, B:128:0x01d0, B:132:0x01dd, B:133:0x01e6, B:141:0x0217, B:143:0x021e, B:146:0x0236, B:148:0x0275, B:150:0x02b4, B:152:0x02be, B:155:0x02d3, B:157:0x02e8, B:158:0x02ed, B:160:0x02fb, B:161:0x02fe, B:163:0x031d, B:164:0x0355, B:154:0x02c6, B:149:0x02a5, B:145:0x0226, B:117:0x0198), top: B:177:0x0149 }] */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02c6 A[Catch: all -> 0x03b4, TryCatch #0 {all -> 0x03b4, blocks: (B:103:0x0149, B:105:0x0153, B:106:0x0158, B:108:0x016b, B:109:0x016e, B:113:0x0184, B:115:0x0190, B:118:0x01a1, B:122:0x01bb, B:126:0x01ca, B:128:0x01d0, B:132:0x01dd, B:133:0x01e6, B:141:0x0217, B:143:0x021e, B:146:0x0236, B:148:0x0275, B:150:0x02b4, B:152:0x02be, B:155:0x02d3, B:157:0x02e8, B:158:0x02ed, B:160:0x02fb, B:161:0x02fe, B:163:0x031d, B:164:0x0355, B:154:0x02c6, B:149:0x02a5, B:145:0x0226, B:117:0x0198), top: B:177:0x0149 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void Tile(com.android.compose.animation.scene.ContentScope r29, final com.android.systemui.qs.panels.ui.viewmodel.TileViewModel r30, final boolean r31, kotlin.jvm.functions.Function0 r32, final kotlinx.coroutines.CoroutineScope r33, com.android.systemui.qs.panels.ui.compose.BounceableInfo r34, com.android.systemui.haptics.msdl.qs.TileHapticsViewModelFactoryProvider r35, final androidx.compose.foundation.interaction.MutableInteractionSource r36, androidx.compose.ui.Modifier r37, final kotlin.jvm.functions.Function0 r38, kotlin.jvm.functions.Function1 r39, final com.android.systemui.qs.panels.ui.viewmodel.DetailsViewModel r40, boolean r41, androidx.compose.runtime.Composer r42, int r43, int r44, int r45) {
        /*
            Method dump skipped, instruction units count: 1029
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.ui.compose.infinitegrid.TileKt.Tile(com.android.compose.animation.scene.ContentScope, com.android.systemui.qs.panels.ui.viewmodel.TileViewModel, boolean, kotlin.jvm.functions.Function0, kotlinx.coroutines.CoroutineScope, com.android.systemui.qs.panels.ui.compose.BounceableInfo, com.android.systemui.haptics.msdl.qs.TileHapticsViewModelFactoryProvider, androidx.compose.foundation.interaction.MutableInteractionSource, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, com.android.systemui.qs.panels.ui.viewmodel.DetailsViewModel, boolean, androidx.compose.runtime.Composer, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x0180  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void TileContainer(kotlin.jvm.functions.Function0 r21, kotlin.jvm.functions.Function0 r22, com.android.systemui.qs.panels.ui.viewmodel.AccessibilityUiState r23, boolean r24, boolean r25, androidx.compose.foundation.interaction.MutableInteractionSource r26, androidx.compose.ui.Modifier r27, kotlin.jvm.functions.Function3 r28, androidx.compose.runtime.Composer r29, int r30) {
        /*
            Method dump skipped, instruction units count: 611
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.ui.compose.infinitegrid.TileKt.TileContainer(kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, com.android.systemui.qs.panels.ui.viewmodel.AccessibilityUiState, boolean, boolean, androidx.compose.foundation.interaction.MutableInteractionSource, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int):void");
    }

    public static final void TileExpandable(Function0 function0, Shape shape, Function0 function02, TileHapticsViewModel tileHapticsViewModel, Modifier modifier, Function3 function3, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(222516676);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(shape) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function02) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(tileHapticsViewModel) ? LineageHardwareManager.FEATURE_TOUCH_HOVERING : LineageHardwareManager.FEATURE_VIBRATOR;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? LineageHardwareManager.FEATURE_READING_ENHANCEMENT : LineageHardwareManager.FEATURE_DISPLAY_MODES;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function3) ? LineageHardwareManager.FEATURE_COLOR_BALANCE : 65536;
        }
        if (composerStartRestartGroup.shouldExecute((74899 & i2) != 74898, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.qs.panels.ui.compose.infinitegrid.TileExpandable (Tile.kt:356)");
            }
            ExpandableControllerImpl expandableControllerImplM819rememberExpandableControllerT042LqI = ExpandableControllerKt.m819rememberExpandableControllerT042LqI(function0, shape, 0L, null, null, composerStartRestartGroup, i2 & 126, 28);
            Modifier modifierClip = ClipKt.clip(modifier, shape);
            SquishTileKt$$ExternalSyntheticLambda0 squishTileKt$$ExternalSyntheticLambda0 = new SquishTileKt$$ExternalSyntheticLambda0(0);
            squishTileKt$$ExternalSyntheticLambda0.f$0 = function02;
            VarHandle.storeStoreFence();
            SquishTileKt$$ExternalSyntheticLambda1 squishTileKt$$ExternalSyntheticLambda1 = new SquishTileKt$$ExternalSyntheticLambda1();
            squishTileKt$$ExternalSyntheticLambda1.f$0 = function02;
            VarHandle.storeStoreFence();
            Modifier modifierApproachLayout$default = LookaheadScopeKt.approachLayout$default(modifierClip, squishTileKt$$ExternalSyntheticLambda0, squishTileKt$$ExternalSyntheticLambda1);
            TileKt$$ExternalSyntheticLambda7 tileKt$$ExternalSyntheticLambda7 = new TileKt$$ExternalSyntheticLambda7();
            tileKt$$ExternalSyntheticLambda7.f$0 = function3;
            tileKt$$ExternalSyntheticLambda7.f$1 = tileHapticsViewModel;
            VarHandle.storeStoreFence();
            ExpandableKt.Expandable(expandableControllerImplM819rememberExpandableControllerT042LqI, modifierApproachLayout$default, null, null, null, true, false, ComposableLambdaKt.rememberComposableLambda(-427646088, true, tileKt$$ExternalSyntheticLambda7, composerStartRestartGroup, 54), composerStartRestartGroup, 12779520, 92);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            TileKt$$ExternalSyntheticLambda8 tileKt$$ExternalSyntheticLambda8 = new TileKt$$ExternalSyntheticLambda8();
            tileKt$$ExternalSyntheticLambda8.f$0 = function0;
            tileKt$$ExternalSyntheticLambda8.f$1 = shape;
            tileKt$$ExternalSyntheticLambda8.f$2 = function02;
            tileKt$$ExternalSyntheticLambda8.f$3 = tileHapticsViewModel;
            tileKt$$ExternalSyntheticLambda8.f$4 = modifier;
            tileKt$$ExternalSyntheticLambda8.f$5 = function3;
            tileKt$$ExternalSyntheticLambda8.f$6 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(tileKt$$ExternalSyntheticLambda8);
        }
    }

    public static final void TileLazyGrid(GridCells$Fixed gridCells$Fixed, Modifier modifier, LazyGridState lazyGridState, PaddingValuesImpl paddingValuesImpl, Function1 function1, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(1231368701);
        int i2 = i | (composerStartRestartGroup.changed(gridCells$Fixed) ? 4 : 2) | (composerStartRestartGroup.changed(modifier) ? 32 : 16) | (composerStartRestartGroup.changed(lazyGridState) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128) | (composerStartRestartGroup.changedInstance(function1) ? LineageHardwareManager.FEATURE_READING_ENHANCEMENT : LineageHardwareManager.FEATURE_DISPLAY_MODES);
        if (composerStartRestartGroup.shouldExecute((i2 & 9363) != 9362, i2 & 1)) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0 && !composerStartRestartGroup.getDefaultsInvalid()) {
                composerStartRestartGroup.skipToGroupEnd();
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.qs.panels.ui.compose.infinitegrid.TileLazyGrid (Tile.kt:118)");
            }
            Arrangement arrangement = Arrangement.INSTANCE;
            float f = CommonTileDefaults.TileArrangementPadding;
            arrangement.getClass();
            LazyGridDslKt.LazyVerticalGrid(gridCells$Fixed, modifier, lazyGridState, paddingValuesImpl, Arrangement.m96spacedBy0680j_4(f), Arrangement.m96spacedBy0680j_4(f), null, false, null, function1, composerStartRestartGroup, (i2 & 14) | 1769472 | (i2 & 112) | (i2 & 896) | 3072, (i2 >> 12) & 14, 912);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            TileKt$$ExternalSyntheticLambda15 tileKt$$ExternalSyntheticLambda15 = new TileKt$$ExternalSyntheticLambda15();
            tileKt$$ExternalSyntheticLambda15.f$0 = gridCells$Fixed;
            tileKt$$ExternalSyntheticLambda15.f$1 = modifier;
            tileKt$$ExternalSyntheticLambda15.f$2 = lazyGridState;
            tileKt$$ExternalSyntheticLambda15.f$3 = paddingValuesImpl;
            tileKt$$ExternalSyntheticLambda15.f$4 = function1;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(tileKt$$ExternalSyntheticLambda15);
        }
    }

    public static final Icon getTileIcon(Context context, IconProvider iconProvider) {
        QSTile.Icon icon = iconProvider.getIcon();
        return icon != null ? icon instanceof QSTileImpl.ResourceIcon ? new Icon.Resource(((QSTileImpl.ResourceIcon) icon).mResId, null) : new Icon.Loaded(icon.getDrawable(context), (ContentDescription) null, (Integer) null, 12) : new Icon.Resource(R.drawable.ic_error_outline, null);
    }

    public static final String getTraceName(TileViewModel tileViewModel) {
        String string = tileViewModel.spec.toString();
        int length = string.length();
        return string.substring(length - (127 > length ? length : 127));
    }
}
