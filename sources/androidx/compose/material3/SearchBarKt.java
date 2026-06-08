package androidx.compose.material3;

import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.CubicBezierEasing;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.MutatorMutex;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.material3.internal.BackHandler_androidKt;
import androidx.compose.material3.tokens.MotionTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.unit.Dp;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class SearchBarKt {
    public static final TweenSpec AnimationEnterFloatSpec;
    public static final TweenSpec AnimationEnterSizeSpec = null;
    public static final TweenSpec AnimationExitFloatSpec;
    public static final TweenSpec AnimationExitSizeSpec = null;
    public static final TweenSpec AnimationPredictiveBackExitFloatSpec;
    public static final float SearchBarCornerRadius;
    public static final float SearchBarIconOffsetX;
    public static final float SearchBarMaxWidth;
    public static final float SearchBarMinWidth;
    public static final float SearchBarPredictiveBackMaxOffsetY;
    public static final float SearchBarPredictiveBackMinMargin;
    public static final float SearchBarVerticalPadding;

    static {
        int i = Color.$r8$clinit;
        float f = 8;
        Dp.m739constructorimpl(f);
        SearchBarCornerRadius = Dp.m739constructorimpl(SearchBarDefaults.InputFieldHeight / 2);
        Dp.m739constructorimpl(240);
        SearchBarMinWidth = Dp.m739constructorimpl(360);
        SearchBarMaxWidth = Dp.m739constructorimpl(720);
        SearchBarVerticalPadding = Dp.m739constructorimpl(f);
        SearchBarIconOffsetX = Dp.m739constructorimpl(4);
        SearchBarPredictiveBackMinMargin = Dp.m739constructorimpl(f);
        SearchBarPredictiveBackMaxOffsetY = Dp.m739constructorimpl(24);
        CubicBezierEasing cubicBezierEasing = MotionTokens.EasingEmphasizedDecelerateCubicBezier;
        CubicBezierEasing cubicBezierEasing2 = new CubicBezierEasing(0.0f, 1.0f, 0.0f, 1.0f);
        TweenSpec tweenSpec = new TweenSpec(600, 100, cubicBezierEasing);
        AnimationEnterFloatSpec = tweenSpec;
        TweenSpec tweenSpec2 = new TweenSpec(350, 100, cubicBezierEasing2);
        AnimationExitFloatSpec = tweenSpec2;
        AnimationPredictiveBackExitFloatSpec = AnimationSpecKt.tween$default(350, 0, cubicBezierEasing2, 2);
        TweenSpec tweenSpec3 = new TweenSpec(600, 100, cubicBezierEasing);
        TweenSpec tweenSpec4 = new TweenSpec(350, 100, cubicBezierEasing2);
        EnterExitTransitionKt.fadeIn$default(tweenSpec, 2).plus(EnterExitTransitionKt.expandVertically$default(tweenSpec3, null, null, 14));
        EnterExitTransitionKt.fadeOut$default(tweenSpec2, 2).plus(EnterExitTransitionKt.shrinkVertically$default(tweenSpec4, null, null, 14));
    }

    /* JADX INFO: renamed from: SearchBar-WuY5d9Q, reason: not valid java name */
    public static final void m286SearchBarWuY5d9Q(String str, Function1 function1, Function1 function12, Function1 function13, Modifier modifier, boolean z, Function2 function2, Function2 function22, Shape shape, SearchBarColors searchBarColors, float f, float f2, WindowInsets windowInsets, Function3 function3, Composer composer, int i) {
        boolean z2;
        Shape shape2;
        float f3;
        float f4;
        Shape inputFieldShape;
        float f5;
        float f6;
        int i2;
        boolean z3;
        Function1 function14 = function13;
        Modifier modifier2 = modifier;
        Composer composerStartRestartGroup = composer.startRestartGroup(1506988286);
        int i3 = i | (composerStartRestartGroup.changed(str) ? 4 : 2) | (composerStartRestartGroup.changedInstance(function1) ? 32 : 16) | (composerStartRestartGroup.changed(modifier2) ? LineageHardwareManager.FEATURE_COLOR_BALANCE : 65536) | 806879232;
        int i4 = 1576322 | (composerStartRestartGroup.changed(searchBarColors) ? 32 : 16) | (composerStartRestartGroup.changed(windowInsets) ? LineageHardwareManager.FEATURE_READING_ENHANCEMENT : LineageHardwareManager.FEATURE_DISPLAY_MODES) | 196608;
        if (composerStartRestartGroup.shouldExecute(((306783379 & i3) == 306783378 && (599187 & i4) == 599186) ? false : true, i3 & 1)) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) == 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                SearchBarDefaults searchBarDefaults = SearchBarDefaults.INSTANCE;
                inputFieldShape = SearchBarDefaults.getInputFieldShape(composerStartRestartGroup);
                f5 = SearchBarDefaults.TonalElevation;
                f6 = SearchBarDefaults.ShadowElevation;
                i2 = i4 & (-15);
                z3 = true;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                inputFieldShape = shape;
                f5 = f;
                f6 = f2;
                i2 = i4 & (-15);
                z3 = z;
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.SearchBar (SearchBar.kt:1967)");
            }
            SearchBarKt$SearchBar$6 searchBarKt$SearchBar$6 = new SearchBarKt$SearchBar$6();
            searchBarKt$SearchBar$6.$colors = searchBarColors;
            searchBarKt$SearchBar$6.$query = str;
            searchBarKt$SearchBar$6.$onQueryChange = function1;
            searchBarKt$SearchBar$6.$onSearch = function12;
            searchBarKt$SearchBar$6.$onActiveChange = function14;
            searchBarKt$SearchBar$6.$enabled = z3;
            searchBarKt$SearchBar$6.$placeholder = function2;
            searchBarKt$SearchBar$6.$leadingIcon = function22;
            VarHandle.storeStoreFence();
            int i5 = i2 << 12;
            int i6 = ((i3 >> 6) & 7168) | 438 | (458752 & i5) | 14155776 | (i5 & 234881024) | 805306368;
            modifier2 = modifier;
            boolean z4 = z3;
            shape2 = inputFieldShape;
            f3 = f5;
            f4 = f6;
            function14 = function13;
            m287SearchBarY92LkZI(ComposableLambdaKt.rememberComposableLambda(-1597173218, true, searchBarKt$SearchBar$6, composerStartRestartGroup, 54), function14, modifier2, shape2, searchBarColors, f3, f4, windowInsets, function3, composerStartRestartGroup, i6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            z2 = z4;
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            z2 = z;
            shape2 = shape;
            f3 = f;
            f4 = f2;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            SearchBarKt$$ExternalSyntheticLambda7 searchBarKt$$ExternalSyntheticLambda7 = new SearchBarKt$$ExternalSyntheticLambda7();
            searchBarKt$$ExternalSyntheticLambda7.f$0 = str;
            searchBarKt$$ExternalSyntheticLambda7.f$1 = function1;
            searchBarKt$$ExternalSyntheticLambda7.f$2 = function12;
            searchBarKt$$ExternalSyntheticLambda7.f$4 = function14;
            searchBarKt$$ExternalSyntheticLambda7.f$5 = modifier2;
            searchBarKt$$ExternalSyntheticLambda7.f$6 = z2;
            searchBarKt$$ExternalSyntheticLambda7.f$7 = function2;
            searchBarKt$$ExternalSyntheticLambda7.f$8 = function22;
            searchBarKt$$ExternalSyntheticLambda7.f$10 = shape2;
            searchBarKt$$ExternalSyntheticLambda7.f$11 = searchBarColors;
            searchBarKt$$ExternalSyntheticLambda7.f$12 = f3;
            searchBarKt$$ExternalSyntheticLambda7.f$13 = f4;
            searchBarKt$$ExternalSyntheticLambda7.f$14 = windowInsets;
            searchBarKt$$ExternalSyntheticLambda7.f$16 = function3;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(searchBarKt$$ExternalSyntheticLambda7);
        }
    }

    /* JADX INFO: renamed from: SearchBar-Y92LkZI, reason: not valid java name */
    public static final void m287SearchBarY92LkZI(Function2 function2, Function1 function1, Modifier modifier, Shape shape, SearchBarColors searchBarColors, float f, float f2, WindowInsets windowInsets, Function3 function3, Composer composer, int i) {
        int i2;
        Function1 function12;
        WindowInsets windowInsets2;
        SearchBarColors searchBarColors2;
        float f3;
        Function3 function32;
        Composer composer2;
        Shape shape2;
        float f4;
        boolean z;
        MutableFloatState mutableFloatState;
        Object searchBarKt$SearchBar$4$1;
        int i3;
        int i4;
        boolean z2;
        Animatable animatable;
        Composer composer3;
        Composer composerStartRestartGroup = composer.startRestartGroup(1451547856);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(function2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(false) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? LineageHardwareManager.FEATURE_TOUCH_HOVERING : LineageHardwareManager.FEATURE_VIBRATOR;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changed(shape) ? LineageHardwareManager.FEATURE_READING_ENHANCEMENT : LineageHardwareManager.FEATURE_DISPLAY_MODES;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changed(searchBarColors) ? LineageHardwareManager.FEATURE_COLOR_BALANCE : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= composerStartRestartGroup.changed(f) ? 1048576 : LineageHardwareManager.FEATURE_TOUCHSCREEN_GESTURES;
        }
        if ((12582912 & i) == 0) {
            i2 |= composerStartRestartGroup.changed(f2) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i2 |= composerStartRestartGroup.changed(windowInsets) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function3) ? 536870912 : 268435456;
        }
        if (composerStartRestartGroup.shouldExecute((306783379 & i2) != 306783378, i2 & 1)) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0 && !composerStartRestartGroup.getDefaultsInvalid()) {
                composerStartRestartGroup.skipToGroupEnd();
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.SearchBar (SearchBar.kt:549)");
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.Companion;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            CoroutineScope coroutineScope = (CoroutineScope) objRememberedValue;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = AnimatableKt.Animatable(0.0f, 0.01f);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            Animatable animatable2 = (Animatable) objRememberedValue2;
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == companion.getEmpty()) {
                objRememberedValue3 = new ParcelableSnapshotMutableFloatState(Float.NaN);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            MutableFloatState mutableFloatState2 = (MutableFloatState) objRememberedValue3;
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == companion.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt.mutableStateOf$default(null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            MutableState mutableState = (MutableState) objRememberedValue4;
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == companion.getEmpty()) {
                objRememberedValue5 = SnapshotStateKt.mutableStateOf$default(null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            MutableState mutableState2 = (MutableState) objRememberedValue5;
            Boolean bool = Boolean.FALSE;
            boolean zChangedInstance = ((i2 & 112) == 32) | composerStartRestartGroup.changedInstance(animatable2);
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue6 == companion.getEmpty()) {
                z = false;
                objRememberedValue6 = new SearchBarKt$SearchBar$3$1(animatable2, false, mutableFloatState2, mutableState, mutableState2, null);
                mutableFloatState = mutableFloatState2;
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            } else {
                mutableFloatState = mutableFloatState2;
                z = false;
            }
            int i5 = (i2 >> 3) & 14;
            EffectsKt.LaunchedEffect(composerStartRestartGroup, bool, (Function2) objRememberedValue6);
            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue7 == companion.getEmpty()) {
                objRememberedValue7 = new MutatorMutex();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            }
            MutatorMutex mutatorMutex = (MutatorMutex) objRememberedValue7;
            MutableFloatState mutableFloatState3 = mutableFloatState;
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(animatable2) | ((i2 & 896) == 256) | composerStartRestartGroup.changedInstance(coroutineScope);
            Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue8 == companion.getEmpty()) {
                i3 = i2;
                i4 = i5;
                z2 = z;
                animatable = animatable2;
                composer3 = composerStartRestartGroup;
                searchBarKt$SearchBar$4$1 = new SearchBarKt$SearchBar$4$1(mutatorMutex, mutableFloatState3, animatable, function1, coroutineScope, mutableState, mutableState2, null);
                composer3.updateRememberedValue(searchBarKt$SearchBar$4$1);
            } else {
                searchBarKt$SearchBar$4$1 = objRememberedValue8;
                composer3 = composerStartRestartGroup;
                i3 = i2;
                i4 = i5;
                animatable = animatable2;
                z2 = z;
            }
            BackHandler_androidKt.PredictiveBackHandler(z2, (Function2) searchBarKt$SearchBar$4$1, composer3, i4);
            int i6 = i3 << 6;
            shape2 = shape;
            searchBarColors2 = searchBarColors;
            f4 = f;
            function32 = function3;
            composer2 = composer3;
            Animatable animatable3 = animatable;
            windowInsets2 = windowInsets;
            function12 = function1;
            f3 = f2;
            m288SearchBarImplj1jLAyQ(animatable3, mutableFloatState3, mutableState, mutableState2, modifier, function2, shape2, searchBarColors2, f4, f3, windowInsets2, function32, composer2, (57344 & (i3 << 3)) | 3512 | ((i3 << 15) & 458752) | (3670016 & i6) | (29360128 & i6) | (234881024 & i6) | (i6 & 1879048192), (i3 >> 24) & 126);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            function12 = function1;
            windowInsets2 = windowInsets;
            searchBarColors2 = searchBarColors;
            f3 = f2;
            function32 = function3;
            composer2 = composerStartRestartGroup;
            shape2 = shape;
            f4 = f;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            SearchBarKt$$ExternalSyntheticLambda0 searchBarKt$$ExternalSyntheticLambda0 = new SearchBarKt$$ExternalSyntheticLambda0();
            searchBarKt$$ExternalSyntheticLambda0.f$0 = function2;
            searchBarKt$$ExternalSyntheticLambda0.f$2 = function12;
            searchBarKt$$ExternalSyntheticLambda0.f$3 = modifier;
            searchBarKt$$ExternalSyntheticLambda0.f$4 = shape2;
            searchBarKt$$ExternalSyntheticLambda0.f$5 = searchBarColors2;
            searchBarKt$$ExternalSyntheticLambda0.f$6 = f4;
            searchBarKt$$ExternalSyntheticLambda0.f$7 = f3;
            searchBarKt$$ExternalSyntheticLambda0.f$8 = windowInsets2;
            searchBarKt$$ExternalSyntheticLambda0.f$9 = function32;
            searchBarKt$$ExternalSyntheticLambda0.f$10 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(searchBarKt$$ExternalSyntheticLambda0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x01c5  */
    /* JADX INFO: renamed from: SearchBarImpl-j1jLAyQ, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void m288SearchBarImplj1jLAyQ(androidx.compose.animation.core.Animatable r24, androidx.compose.runtime.MutableFloatState r25, androidx.compose.runtime.MutableState r26, androidx.compose.runtime.MutableState r27, androidx.compose.ui.Modifier r28, kotlin.jvm.functions.Function2 r29, androidx.compose.ui.graphics.Shape r30, androidx.compose.material3.SearchBarColors r31, float r32, float r33, androidx.compose.foundation.layout.WindowInsets r34, kotlin.jvm.functions.Function3 r35, androidx.compose.runtime.Composer r36, int r37, int r38) {
        /*
            Method dump skipped, instruction units count: 727
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SearchBarKt.m288SearchBarImplj1jLAyQ(androidx.compose.animation.core.Animatable, androidx.compose.runtime.MutableFloatState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function2, androidx.compose.ui.graphics.Shape, androidx.compose.material3.SearchBarColors, float, float, androidx.compose.foundation.layout.WindowInsets, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0114  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void SearchBarLayout(androidx.compose.animation.core.Animatable r19, androidx.compose.runtime.MutableFloatState r20, androidx.compose.runtime.MutableState r21, androidx.compose.runtime.MutableState r22, androidx.compose.ui.Modifier r23, androidx.compose.foundation.layout.WindowInsets r24, kotlin.jvm.functions.Function2 r25, kotlin.jvm.functions.Function2 r26, kotlin.jvm.functions.Function2 r27, androidx.compose.runtime.Composer r28, int r29) {
        /*
            Method dump skipped, instruction units count: 895
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SearchBarKt.SearchBarLayout(androidx.compose.animation.core.Animatable, androidx.compose.runtime.MutableFloatState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.ui.Modifier, androidx.compose.foundation.layout.WindowInsets, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int):void");
    }
}
