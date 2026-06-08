package androidx.compose.material3;

import androidx.compose.animation.AnimatedContentKt$$ExternalSyntheticOutline0;
import androidx.compose.animation.CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.Transition;
import androidx.compose.animation.core.TransitionKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.FlowLayoutKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.material3.internal.BasicTooltipKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.window.PopupPositionProvider;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class TooltipKt {
    public static final PaddingValuesImpl PlainTooltipContentPadding;
    public static final float SpacingBetweenTooltipAndAnchor;
    public static final float TooltipMinHeight;
    public static final float TooltipMinWidth = Dp.m739constructorimpl(40);

    /* JADX INFO: renamed from: androidx.compose.material3.TooltipKt$TooltipBox$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 implements Function2 {
        public /* synthetic */ TooltipScopeImpl $scope;
        public /* synthetic */ Function3 $tooltip;
        public /* synthetic */ Transition $transition;

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Composer composer = (Composer) obj;
            int iIntValue = ((Number) obj2).intValue();
            if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart("androidx.compose.material3.TooltipBox.<anonymous> (Tooltip.kt:258)");
                }
                Modifier.Companion companion = Modifier.Companion;
                Transition transition = this.$transition;
                Function1 function1 = InspectableValueKt.NoInspectorInfo;
                TooltipKt$animateTooltip$2 tooltipKt$animateTooltip$2 = new TooltipKt$animateTooltip$2();
                tooltipKt$animateTooltip$2.$transition = transition;
                VarHandle.storeStoreFence();
                Modifier modifierComposed = ComposedModifierKt.composed(companion, tooltipKt$animateTooltip$2);
                Function3 function3 = this.$tooltip;
                TooltipScopeImpl tooltipScopeImpl = this.$scope;
                Alignment.Companion.getClass();
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer);
                CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierComposed);
                ComposeUiNode.Companion companion2 = ComposeUiNode.Companion;
                Function0 constructor = companion2.getConstructor();
                if (composer.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                    throw null;
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    composer.createNode(constructor);
                } else {
                    composer.useNode();
                }
                Composer composerM326constructorimpl = Updater.m326constructorimpl(composer);
                Function2 function2M = CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0.m(companion2, composerM326constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, composerM326constructorimpl, currentCompositionLocalMap);
                if (composerM326constructorimpl.getInserting() || !Intrinsics.areEqual(composerM326constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    AnimatedContentKt$$ExternalSyntheticOutline0.m(currentCompositeKeyHash, composerM326constructorimpl, currentCompositeKeyHash, function2M);
                }
                function3.invoke(tooltipScopeImpl, composer, FlowLayoutKt$$ExternalSyntheticOutline0.m(companion2, composerM326constructorimpl, modifierMaterializeModifier, 6));
                composer.endNode();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composer.skipToGroupEnd();
            }
            return Unit.INSTANCE;
        }
    }

    static {
        float f = 4;
        SpacingBetweenTooltipAndAnchor = Dp.m739constructorimpl(f);
        float f2 = 24;
        TooltipMinHeight = Dp.m739constructorimpl(f2);
        float fM739constructorimpl = Dp.m739constructorimpl(f);
        float f3 = 8;
        float fM739constructorimpl2 = Dp.m739constructorimpl(f3);
        PlainTooltipContentPadding = new PaddingValuesImpl(fM739constructorimpl2, fM739constructorimpl, fM739constructorimpl2, fM739constructorimpl);
        float f4 = 16;
        Dp.m739constructorimpl(f4);
        Dp.m739constructorimpl(28);
        Dp.m739constructorimpl(f2);
        Dp.m739constructorimpl(f4);
        Dp.m739constructorimpl(36);
        Dp.m739constructorimpl(f3);
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x018b  */
    /* JADX INFO: renamed from: PlainTooltip-m9Er-Xc, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void m312PlainTooltipm9ErXc(androidx.compose.material3.TooltipScopeImpl r22, androidx.compose.ui.Modifier r23, long r24, float r26, androidx.compose.ui.graphics.Shape r27, long r28, long r30, float r32, float r33, kotlin.jvm.functions.Function2 r34, androidx.compose.runtime.Composer r35, int r36) {
        /*
            Method dump skipped, instruction units count: 626
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.TooltipKt.m312PlainTooltipm9ErXc(androidx.compose.material3.TooltipScopeImpl, androidx.compose.ui.Modifier, long, float, androidx.compose.ui.graphics.Shape, long, long, float, float, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int):void");
    }

    public static final void TooltipBox(PopupPositionProvider popupPositionProvider, Function3 function3, TooltipState tooltipState, Modifier modifier, Function0 function0, boolean z, Function2 function2, Composer composer, int i, int i2) {
        int i3;
        Composer composerStartRestartGroup = composer.startRestartGroup(-293753984);
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(popupPositionProvider) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function3) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= (i & 512) == 0 ? composerStartRestartGroup.changed(tooltipState) : composerStartRestartGroup.changedInstance(tooltipState) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= composerStartRestartGroup.changed(modifier) ? LineageHardwareManager.FEATURE_TOUCH_HOVERING : LineageHardwareManager.FEATURE_VIBRATOR;
        }
        if ((i & 24576) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function0) ? LineageHardwareManager.FEATURE_READING_ENHANCEMENT : LineageHardwareManager.FEATURE_DISPLAY_MODES;
        }
        if ((i2 & 32) != 0) {
            i3 |= 196608;
        } else if ((i & 196608) == 0) {
            i3 |= composerStartRestartGroup.changed(false) ? LineageHardwareManager.FEATURE_COLOR_BALANCE : 65536;
        }
        int i4 = i3 | 14155776;
        if ((100663296 & i) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(function2) ? 67108864 : 33554432;
        }
        boolean z2 = true;
        if (composerStartRestartGroup.shouldExecute((38347923 & i4) != 38347922, i4 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.TooltipBox (Tooltip.kt:246)");
            }
            Transition transitionUpdateTransition = TransitionKt.updateTransition(((TooltipStateImpl) tooltipState).transition, "tooltip transition", composerStartRestartGroup, 48);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.Companion;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = SnapshotStateKt.mutableStateOf$default(null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableState mutableState = (MutableState) objRememberedValue;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            Object obj = objRememberedValue2;
            if (objRememberedValue2 == companion.getEmpty()) {
                TooltipKt$$ExternalSyntheticLambda1 tooltipKt$$ExternalSyntheticLambda1 = new TooltipKt$$ExternalSyntheticLambda1();
                tooltipKt$$ExternalSyntheticLambda1.f$0 = mutableState;
                VarHandle.storeStoreFence();
                TooltipScopeImpl tooltipScopeImpl = new TooltipScopeImpl();
                tooltipScopeImpl.getAnchorBounds = tooltipKt$$ExternalSyntheticLambda1;
                VarHandle.storeStoreFence();
                composerStartRestartGroup.updateRememberedValue(tooltipScopeImpl);
                obj = tooltipScopeImpl;
            }
            TooltipKt$TooltipBox$wrappedContent$1 tooltipKt$TooltipBox$wrappedContent$1 = new TooltipKt$TooltipBox$wrappedContent$1();
            tooltipKt$TooltipBox$wrappedContent$1.$anchorBounds = mutableState;
            tooltipKt$TooltipBox$wrappedContent$1.$content = function2;
            VarHandle.storeStoreFence();
            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-23901870, true, tooltipKt$TooltipBox$wrappedContent$1, composerStartRestartGroup, 54);
            AnonymousClass3 anonymousClass3 = new AnonymousClass3();
            anonymousClass3.$transition = transitionUpdateTransition;
            anonymousClass3.$tooltip = function3;
            anonymousClass3.$scope = (TooltipScopeImpl) obj;
            VarHandle.storeStoreFence();
            BasicTooltipKt.BasicTooltipBox(popupPositionProvider, ComposableLambdaKt.rememberComposableLambda(-527401546, true, anonymousClass3, composerStartRestartGroup, 54), tooltipState, modifier, function0, false, composableLambdaRememberComposableLambda, composerStartRestartGroup, (i4 & 14) | 100663344 | (i4 & 896) | (i4 & 7168) | (57344 & i4) | (458752 & i4) | (3670016 & i4) | (i4 & 29360128));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            z2 = z;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            TooltipKt$$ExternalSyntheticLambda2 tooltipKt$$ExternalSyntheticLambda2 = new TooltipKt$$ExternalSyntheticLambda2();
            tooltipKt$$ExternalSyntheticLambda2.f$0 = popupPositionProvider;
            tooltipKt$$ExternalSyntheticLambda2.f$1 = function3;
            tooltipKt$$ExternalSyntheticLambda2.f$2 = tooltipState;
            tooltipKt$$ExternalSyntheticLambda2.f$3 = modifier;
            tooltipKt$$ExternalSyntheticLambda2.f$4 = function0;
            tooltipKt$$ExternalSyntheticLambda2.f$6 = z2;
            tooltipKt$$ExternalSyntheticLambda2.f$8 = function2;
            tooltipKt$$ExternalSyntheticLambda2.f$9 = i;
            tooltipKt$$ExternalSyntheticLambda2.f$10 = i2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(tooltipKt$$ExternalSyntheticLambda2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final androidx.compose.material3.TooltipStateImpl rememberTooltipState(int r1, androidx.compose.runtime.Composer r2, int r3) {
        /*
            androidx.compose.foundation.MutatorMutex r1 = androidx.compose.material3.internal.BasicTooltipDefaults.GlobalMutatorMutex
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto Ld
            java.lang.String r3 = "androidx.compose.material3.rememberTooltipState (Tooltip.kt:737)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r3)
        Ld:
            boolean r3 = r2.changed(r1)
            java.lang.Object r0 = r2.rememberedValue()
            if (r3 != 0) goto L1f
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r0 != r3) goto L38
        L1f:
            androidx.compose.material3.TooltipStateImpl r0 = new androidx.compose.material3.TooltipStateImpl
            r0.<init>()
            r0.mutatorMutex = r1
            androidx.compose.animation.core.MutableTransitionState r1 = new androidx.compose.animation.core.MutableTransitionState
            r3 = 0
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            r1.<init>(r3)
            r0.transition = r1
            java.lang.invoke.VarHandle.storeStoreFence()
            r2.updateRememberedValue(r0)
        L38:
            androidx.compose.material3.TooltipStateImpl r0 = (androidx.compose.material3.TooltipStateImpl) r0
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L43
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L43:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.TooltipKt.rememberTooltipState(int, androidx.compose.runtime.Composer, int):androidx.compose.material3.TooltipStateImpl");
    }
}
