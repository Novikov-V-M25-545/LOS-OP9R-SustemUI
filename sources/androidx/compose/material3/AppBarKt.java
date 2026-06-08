package androidx.compose.material3;

import androidx.compose.animation.core.CubicBezierEasing;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.material3.tokens.AppBarSmallTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.DynamicProvidableCompositionLocal;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.unit.Dp;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class AppBarKt {
    public static final DynamicProvidableCompositionLocal LocalSingleRowTopAppBarOverride;
    public static final float TopAppBarHorizontalPadding;
    public static final float TopAppBarTitleInset;

    static {
        float f = 16;
        float f2 = 12;
        float fM739constructorimpl = Dp.m739constructorimpl(Dp.m739constructorimpl(f) - Dp.m739constructorimpl(f2));
        float fM739constructorimpl2 = Dp.m739constructorimpl(Dp.m739constructorimpl(f) - Dp.m739constructorimpl(f2));
        Dp.m739constructorimpl(Dp.m739constructorimpl(f) - fM739constructorimpl);
        Dp.m739constructorimpl(Dp.m739constructorimpl(f2) - fM739constructorimpl2);
        final int i = 0;
        LocalSingleRowTopAppBarOverride = CompositionLocalKt.compositionLocalOf$default(new Function0() { // from class: androidx.compose.material3.AppBarKt$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i) {
                    case 0:
                        DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal = AppBarKt.LocalSingleRowTopAppBarOverride;
                        return DefaultSingleRowTopAppBarOverride.INSTANCE;
                    default:
                        DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal2 = AppBarKt.LocalSingleRowTopAppBarOverride;
                        return DefaultTwoRowsTopAppBarOverride.INSTANCE;
                }
            }
        });
        final int i2 = 1;
        CompositionLocalKt.compositionLocalOf$default(new Function0() { // from class: androidx.compose.material3.AppBarKt$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal = AppBarKt.LocalSingleRowTopAppBarOverride;
                        return DefaultSingleRowTopAppBarOverride.INSTANCE;
                    default:
                        DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal2 = AppBarKt.LocalSingleRowTopAppBarOverride;
                        return DefaultTwoRowsTopAppBarOverride.INSTANCE;
                }
            }
        });
        new CubicBezierEasing(0.8f, 0.0f, 0.8f, 0.15f);
        Dp.m739constructorimpl(24);
        Dp.m739constructorimpl(28);
        float fM739constructorimpl3 = Dp.m739constructorimpl(4);
        TopAppBarHorizontalPadding = fM739constructorimpl3;
        TopAppBarTitleInset = Dp.m739constructorimpl(Dp.m739constructorimpl(f) - fM739constructorimpl3);
    }

    /* JADX INFO: renamed from: CenterAlignedTopAppBar-GHTll3U, reason: not valid java name */
    public static final void m243CenterAlignedTopAppBarGHTll3U(Function2 function2, Modifier modifier, Function2 function22, Function3 function3, float f, WindowInsets windowInsets, TopAppBarColors topAppBarColors, Composer composer, int i) {
        Function2 function23;
        Function3 function32;
        Composer composerStartRestartGroup = composer.startRestartGroup(-302230691);
        int i2 = i | 3504 | (composerStartRestartGroup.changed(windowInsets) ? LineageHardwareManager.FEATURE_COLOR_BALANCE : 65536) | (composerStartRestartGroup.changed(topAppBarColors) ? 1048576 : LineageHardwareManager.FEATURE_TOUCHSCREEN_GESTURES) | 12582912;
        if (composerStartRestartGroup.shouldExecute((4793491 & i2) != 4793490, i2 & 1)) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) == 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                modifier = Modifier.Companion;
                function23 = ComposableSingletons$AppBarKt.lambda$575301698;
                function32 = ComposableSingletons$AppBarKt.f5lambda$643931612;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                function23 = function22;
                function32 = function3;
            }
            Modifier modifier2 = modifier;
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.CenterAlignedTopAppBar (AppBar.kt:351)");
            }
            m244SingleRowTopAppBarwn8IZOc(modifier2, function2, TypographyKt.getValue(AppBarSmallTokens.TitleFont, composerStartRestartGroup), TextStyle.Default, Alignment.Companion.getCenterHorizontally(), function23, function32, (Dp.m740equalsimpl0(f, Dp.Unspecified) || Dp.m740equalsimpl0(f, Dp.Infinity)) ? TopAppBarDefaults.TopAppBarExpandedHeight : f, windowInsets, topAppBarColors, composerStartRestartGroup, 14380086 | ((i2 << 12) & 1879048192), (i2 >> 18) & 126);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier = modifier2;
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            function23 = function22;
            function32 = function3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            AppBarKt$$ExternalSyntheticLambda4 appBarKt$$ExternalSyntheticLambda4 = new AppBarKt$$ExternalSyntheticLambda4();
            appBarKt$$ExternalSyntheticLambda4.f$0 = function2;
            appBarKt$$ExternalSyntheticLambda4.f$1 = modifier;
            appBarKt$$ExternalSyntheticLambda4.f$2 = function23;
            appBarKt$$ExternalSyntheticLambda4.f$3 = function32;
            appBarKt$$ExternalSyntheticLambda4.f$4 = f;
            appBarKt$$ExternalSyntheticLambda4.f$5 = windowInsets;
            appBarKt$$ExternalSyntheticLambda4.f$6 = topAppBarColors;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(appBarKt$$ExternalSyntheticLambda4);
        }
    }

    /* JADX INFO: renamed from: SingleRowTopAppBar-wn8IZOc, reason: not valid java name */
    public static final void m244SingleRowTopAppBarwn8IZOc(Modifier modifier, Function2 function2, TextStyle textStyle, TextStyle textStyle2, Alignment.Horizontal horizontal, Function2 function22, Function3 function3, float f, WindowInsets windowInsets, TopAppBarColors topAppBarColors, Composer composer, int i, int i2) {
        int i3;
        int i4;
        Composer composerStartRestartGroup = composer.startRestartGroup(-2033800111);
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changed(textStyle) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(null) ? LineageHardwareManager.FEATURE_TOUCH_HOVERING : LineageHardwareManager.FEATURE_VIBRATOR;
        }
        if ((i & 24576) == 0) {
            i3 |= composerStartRestartGroup.changed(textStyle2) ? LineageHardwareManager.FEATURE_READING_ENHANCEMENT : LineageHardwareManager.FEATURE_DISPLAY_MODES;
        }
        if ((196608 & i) == 0) {
            i3 |= composerStartRestartGroup.changed(horizontal) ? LineageHardwareManager.FEATURE_COLOR_BALANCE : 65536;
        }
        if ((1572864 & i) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function22) ? 1048576 : LineageHardwareManager.FEATURE_TOUCHSCREEN_GESTURES;
        }
        if ((12582912 & i) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function3) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i3 |= composerStartRestartGroup.changed(f) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            i3 |= composerStartRestartGroup.changed(windowInsets) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i4 = (composerStartRestartGroup.changed(topAppBarColors) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= composerStartRestartGroup.changed((Object) null) ? 32 : 16;
        }
        if (composerStartRestartGroup.shouldExecute(((306783379 & i3) == 306783378 && (i4 & 19) == 18) ? false : true, i3 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2549)");
            }
            SingleRowTopAppBarOverrideScope singleRowTopAppBarOverrideScope = new SingleRowTopAppBarOverrideScope();
            singleRowTopAppBarOverrideScope.modifier = modifier;
            singleRowTopAppBarOverrideScope.title = function2;
            singleRowTopAppBarOverrideScope.titleTextStyle = textStyle;
            singleRowTopAppBarOverrideScope.subtitleTextStyle = textStyle2;
            singleRowTopAppBarOverrideScope.titleHorizontalAlignment = horizontal;
            singleRowTopAppBarOverrideScope.navigationIcon = function22;
            singleRowTopAppBarOverrideScope.actions = function3;
            singleRowTopAppBarOverrideScope.expandedHeight = f;
            singleRowTopAppBarOverrideScope.windowInsets = windowInsets;
            singleRowTopAppBarOverrideScope.colors = topAppBarColors;
            VarHandle.storeStoreFence();
            ((DefaultSingleRowTopAppBarOverride) composerStartRestartGroup.consume(LocalSingleRowTopAppBarOverride)).SingleRowTopAppBar(singleRowTopAppBarOverrideScope, composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            AppBarKt$$ExternalSyntheticLambda0 appBarKt$$ExternalSyntheticLambda0 = new AppBarKt$$ExternalSyntheticLambda0();
            appBarKt$$ExternalSyntheticLambda0.f$0 = modifier;
            appBarKt$$ExternalSyntheticLambda0.f$1 = function2;
            appBarKt$$ExternalSyntheticLambda0.f$2 = textStyle;
            appBarKt$$ExternalSyntheticLambda0.f$4 = textStyle2;
            appBarKt$$ExternalSyntheticLambda0.f$5 = horizontal;
            appBarKt$$ExternalSyntheticLambda0.f$6 = function22;
            appBarKt$$ExternalSyntheticLambda0.f$7 = function3;
            appBarKt$$ExternalSyntheticLambda0.f$8 = f;
            appBarKt$$ExternalSyntheticLambda0.f$9 = windowInsets;
            appBarKt$$ExternalSyntheticLambda0.f$10 = topAppBarColors;
            appBarKt$$ExternalSyntheticLambda0.f$12 = i;
            appBarKt$$ExternalSyntheticLambda0.f$13 = i2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(appBarKt$$ExternalSyntheticLambda0);
        }
    }

    /* JADX INFO: renamed from: TopAppBar-GHTll3U, reason: not valid java name */
    public static final void m245TopAppBarGHTll3U(Function2 function2, Modifier modifier, Function2 function22, Function3 function3, float f, WindowInsets windowInsets, TopAppBarColors topAppBarColors, Composer composer, int i) {
        int i2;
        float f2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1784421840);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(function2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function22) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function3) ? LineageHardwareManager.FEATURE_TOUCH_HOVERING : LineageHardwareManager.FEATURE_VIBRATOR;
        }
        int i3 = i2 | 24576;
        if ((196608 & i) == 0) {
            i3 |= composerStartRestartGroup.changed(windowInsets) ? LineageHardwareManager.FEATURE_COLOR_BALANCE : 65536;
        }
        if ((1572864 & i) == 0) {
            i3 |= composerStartRestartGroup.changed(topAppBarColors) ? 1048576 : LineageHardwareManager.FEATURE_TOUCHSCREEN_GESTURES;
        }
        int i4 = i3 | 12582912;
        if (composerStartRestartGroup.shouldExecute((4793491 & i4) != 4793490, i4 & 1)) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) == 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                f2 = TopAppBarDefaults.TopAppBarExpandedHeight;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                f2 = f;
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.TopAppBar (AppBar.kt:227)");
            }
            TextStyle value = TypographyKt.getValue(AppBarSmallTokens.TitleFont, composerStartRestartGroup);
            TextStyle textStyle = TextStyle.Default;
            Alignment.Horizontal start = Alignment.Companion.getStart();
            int i5 = i4 << 12;
            m244SingleRowTopAppBarwn8IZOc(modifier, function2, value, textStyle, start, function22, function3, (Dp.m740equalsimpl0(f2, Dp.Unspecified) || Dp.m740equalsimpl0(f2, Dp.Infinity)) ? TopAppBarDefaults.TopAppBarExpandedHeight : f2, windowInsets, topAppBarColors, composerStartRestartGroup, ((i4 >> 3) & 14) | 224256 | ((i4 << 3) & 112) | (i5 & 3670016) | (i5 & 29360128) | (i5 & 1879048192), (i4 >> 18) & 126);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            f2 = f;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            AppBarKt$$ExternalSyntheticLambda3 appBarKt$$ExternalSyntheticLambda3 = new AppBarKt$$ExternalSyntheticLambda3();
            appBarKt$$ExternalSyntheticLambda3.f$0 = function2;
            appBarKt$$ExternalSyntheticLambda3.f$1 = modifier;
            appBarKt$$ExternalSyntheticLambda3.f$2 = function22;
            appBarKt$$ExternalSyntheticLambda3.f$3 = function3;
            appBarKt$$ExternalSyntheticLambda3.f$4 = f2;
            appBarKt$$ExternalSyntheticLambda3.f$5 = windowInsets;
            appBarKt$$ExternalSyntheticLambda3.f$6 = topAppBarColors;
            appBarKt$$ExternalSyntheticLambda3.f$8 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(appBarKt$$ExternalSyntheticLambda3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x037b  */
    /* JADX INFO: renamed from: TopAppBarLayout-lyUyIHI, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void m246TopAppBarLayoutlyUyIHI(androidx.compose.ui.Modifier r37, androidx.compose.material3.internal.FloatProducer r38, long r39, long r41, long r43, long r45, kotlin.jvm.functions.Function2 r47, androidx.compose.ui.text.TextStyle r48, androidx.compose.ui.text.TextStyle r49, kotlin.jvm.functions.Function0 r50, androidx.compose.foundation.layout.Arrangement.Vertical r51, androidx.compose.ui.Alignment.Horizontal r52, kotlin.jvm.functions.Function2 r53, kotlin.jvm.functions.Function2 r54, float r55, androidx.compose.runtime.Composer r56, int r57) {
        /*
            Method dump skipped, instruction units count: 990
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.AppBarKt.m246TopAppBarLayoutlyUyIHI(androidx.compose.ui.Modifier, androidx.compose.material3.internal.FloatProducer, long, long, long, long, kotlin.jvm.functions.Function2, androidx.compose.ui.text.TextStyle, androidx.compose.ui.text.TextStyle, kotlin.jvm.functions.Function0, androidx.compose.foundation.layout.Arrangement$Vertical, androidx.compose.ui.Alignment$Horizontal, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, float, androidx.compose.runtime.Composer, int):void");
    }
}
