package com.android.systemui.keyguard.ui.composable.elements;

import android.content.Context;
import androidx.compose.animation.AnimatedContentKt$$ExternalSyntheticOutline0;
import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import com.android.compose.animation.Easings;
import com.android.compose.animation.scene.ElementKey;
import com.android.compose.animation.scene.Key;
import com.android.compose.animation.scene.MovableElementKey;
import com.android.compose.animation.scene.TransitionBuilderImpl;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.keyguard.ui.viewmodel.LockscreenUpperRegionViewModel;
import com.android.systemui.log.core.Logger;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElement;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementKeys;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementProvider;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LockscreenUpperRegionElementProvider implements LockscreenElementProvider {
    public Context context;
    public Lazy elements$delegate;
    public Logger logger;
    public DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass98 viewModelFactory;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class NarrowLayout extends RegionLayout {
        /* JADX WARN: Removed duplicated region for block: B:21:0x0068  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x008a  */
        /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
        @Override // com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider.RegionLayout
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void Layout(com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope r10, androidx.compose.ui.Modifier r11, androidx.compose.runtime.Composer r12, int r13) {
            /*
                r9 = this;
                r1 = -539015152(0xffffffffdfdf4810, float:-3.2178255E19)
                r12.startReplaceGroup(r1)
                boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
                if (r1 == 0) goto L11
                java.lang.String r1 = "com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider.NarrowLayout.Layout (LockscreenUpperRegionElementProvider.kt:152)"
                androidx.compose.runtime.ComposerKt.traceEventStart(r1)
            L11:
                boolean r1 = r12.changedInstance(r9)
                java.lang.Object r2 = r12.rememberedValue()
                r3 = 1
                if (r1 != 0) goto L24
                androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
                java.lang.Object r1 = r1.getEmpty()
                if (r2 != r1) goto L31
            L24:
                com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda0 r2 = new com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda0
                r2.<init>(r3)
                r2.f$0 = r9
                java.lang.invoke.VarHandle.storeStoreFence()
                r12.updateRememberedValue(r2)
            L31:
                kotlin.jvm.functions.Function0 r2 = (kotlin.jvm.functions.Function0) r2
                com.android.systemui.keyguard.ui.viewmodel.LockscreenUpperRegionViewModel r1 = r9.viewModel
                com.android.systemui.keyguard.shared.model.ClockSize r1 = r1.evaluateClockSize(r2)
                com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope$Companion r2 = com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope.Companion
                int r1 = r1.ordinal()
                if (r1 == 0) goto L50
                if (r1 != r3) goto L4a
                com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenSceneKeys$UpperRegion$NarrowLayout r1 = com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenSceneKeys.UpperRegion.NarrowLayout.INSTANCE
                com.android.compose.animation.scene.SceneKey r1 = r1.getLargeClock()
                goto L56
            L4a:
                kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
                r0.<init>()
                throw r0
            L50:
                com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenSceneKeys$UpperRegion$NarrowLayout r1 = com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenSceneKeys.UpperRegion.NarrowLayout.INSTANCE
                com.android.compose.animation.scene.SceneKey r1 = r1.getSmallClock()
            L56:
                boolean r4 = r12.changedInstance(r9)
                java.lang.Object r5 = r12.rememberedValue()
                if (r4 != 0) goto L68
                androidx.compose.runtime.Composer$Companion r4 = androidx.compose.runtime.Composer.Companion
                java.lang.Object r4 = r4.getEmpty()
                if (r5 != r4) goto L76
            L68:
                com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider$NarrowLayout$$ExternalSyntheticLambda1 r5 = new com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider$NarrowLayout$$ExternalSyntheticLambda1
                r4 = 0
                r5.<init>(r4)
                r5.f$0 = r9
                java.lang.invoke.VarHandle.storeStoreFence()
                r12.updateRememberedValue(r5)
            L76:
                kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
                boolean r4 = r12.changedInstance(r9)
                java.lang.Object r7 = r12.rememberedValue()
                if (r4 != 0) goto L8a
                androidx.compose.runtime.Composer$Companion r4 = androidx.compose.runtime.Composer.Companion
                java.lang.Object r4 = r4.getEmpty()
                if (r7 != r4) goto L97
            L8a:
                com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider$NarrowLayout$$ExternalSyntheticLambda1 r7 = new com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider$NarrowLayout$$ExternalSyntheticLambda1
                r7.<init>(r3)
                r7.f$0 = r9
                java.lang.invoke.VarHandle.storeStoreFence()
                r12.updateRememberedValue(r7)
            L97:
                kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
                r0 = r13 & 14
                r3 = 196608(0x30000, float:2.75506E-40)
                r0 = r0 | r3
                int r3 = r13 << 6
                r3 = r3 & 7168(0x1c00, float:1.0045E-41)
                r0 = r0 | r3
                r8 = 0
                r4 = r11
                r6 = r12
                r3 = r5
                r5 = r7
                r7 = r0
                r0 = r2
                r2 = r1
                r1 = r10
                r0.NestedScenes(r1, r2, r3, r4, r5, r6, r7, r8)
                boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
                if (r0 == 0) goto Lb8
                androidx.compose.runtime.ComposerKt.traceEventEnd()
            Lb8:
                r12.endReplaceGroup()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider.NarrowLayout.Layout(com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class RegionLayout {
        public final LockscreenUpperRegionViewModel viewModel;

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public abstract class ComposeDefaultImpls {
            public static final void Layout$default(Modifier modifier, RegionLayout regionLayout, LockscreenScope lockscreenScope, Composer composer, int i) {
                Composer composerStartRestartGroup = composer.startRestartGroup(1926693650);
                int i2 = i | 6;
                if ((i & 48) == 0) {
                    i2 |= composerStartRestartGroup.changedInstance(regionLayout) ? 32 : 16;
                }
                if ((i & 384) == 0) {
                    i2 |= composerStartRestartGroup.changed(lockscreenScope) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
                }
                if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
                    modifier = Modifier.Companion;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart("com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider.RegionLayout.ComposeDefaultImpls.Layout$default (LockscreenUpperRegionElementProvider.kt:-1)");
                    }
                    int i3 = (i2 >> 6) & 14;
                    int i4 = i2 << 3;
                    regionLayout.Layout(lockscreenScope, modifier, composerStartRestartGroup, (i4 & 896) | i3 | (i4 & 112));
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    LockscreenUpperRegionElementProvider$RegionLayout$$ExternalSyntheticLambda1 lockscreenUpperRegionElementProvider$RegionLayout$$ExternalSyntheticLambda1 = new LockscreenUpperRegionElementProvider$RegionLayout$$ExternalSyntheticLambda1(2);
                    lockscreenUpperRegionElementProvider$RegionLayout$$ExternalSyntheticLambda1.f$2 = modifier;
                    lockscreenUpperRegionElementProvider$RegionLayout$$ExternalSyntheticLambda1.f$0 = regionLayout;
                    lockscreenUpperRegionElementProvider$RegionLayout$$ExternalSyntheticLambda1.f$1 = lockscreenScope;
                    lockscreenUpperRegionElementProvider$RegionLayout$$ExternalSyntheticLambda1.f$3 = i;
                    VarHandle.storeStoreFence();
                    scopeUpdateScopeEndRestartGroup.updateScope(lockscreenUpperRegionElementProvider$RegionLayout$$ExternalSyntheticLambda1);
                }
            }
        }

        public RegionLayout(LockscreenUpperRegionViewModel lockscreenUpperRegionViewModel) {
            this.viewModel = lockscreenUpperRegionViewModel;
        }

        public static void configureClockTransition(TransitionBuilderImpl transitionBuilderImpl, Function1 function1, Function1 function12) {
            transitionBuilderImpl.spec = AnimationSpecKt.tween$default(300, 0, Easings.Emphasized, 2);
            MovableElementKey small = LockscreenElementKeys.Clock.INSTANCE.getSmall();
            LockscreenElementKeys.Smartspace smartspace = LockscreenElementKeys.Smartspace.INSTANCE;
            transitionBuilderImpl.anchoredTranslate(small, smartspace.getCards());
            LockscreenElementKeys.Smartspace.DWA.SmallClock smallClock = LockscreenElementKeys.Smartspace.DWA.SmallClock.INSTANCE;
            transitionBuilderImpl.anchoredTranslate(smallClock.getRow(), smartspace.getCards());
            transitionBuilderImpl.anchoredTranslate(smallClock.getColumn(), smartspace.getCards());
            LockscreenUpperRegionElementProvider$RegionLayout$$ExternalSyntheticLambda2 lockscreenUpperRegionElementProvider$RegionLayout$$ExternalSyntheticLambda2 = new LockscreenUpperRegionElementProvider$RegionLayout$$ExternalSyntheticLambda2(0);
            lockscreenUpperRegionElementProvider$RegionLayout$$ExternalSyntheticLambda2.f$0 = function12;
            VarHandle.storeStoreFence();
            TransitionBuilderImpl.timestampRange$default(transitionBuilderImpl, null, 133, null, lockscreenUpperRegionElementProvider$RegionLayout$$ExternalSyntheticLambda2, 5);
            LockscreenUpperRegionElementProvider$RegionLayout$$ExternalSyntheticLambda2 lockscreenUpperRegionElementProvider$RegionLayout$$ExternalSyntheticLambda22 = new LockscreenUpperRegionElementProvider$RegionLayout$$ExternalSyntheticLambda2(1);
            lockscreenUpperRegionElementProvider$RegionLayout$$ExternalSyntheticLambda22.f$0 = function1;
            VarHandle.storeStoreFence();
            TransitionBuilderImpl.timestampRange$default(transitionBuilderImpl, 133, 300, null, lockscreenUpperRegionElementProvider$RegionLayout$$ExternalSyntheticLambda22, 4);
        }

        public static void fadeLargeClock(TransitionBuilderImpl transitionBuilderImpl) {
            transitionBuilderImpl.fade(LockscreenElementKeys.Clock.INSTANCE.getLarge());
            LockscreenElementKeys.Smartspace.DWA.LargeClock largeClock = LockscreenElementKeys.Smartspace.DWA.LargeClock.INSTANCE;
            transitionBuilderImpl.fade(largeClock.getAbove());
            transitionBuilderImpl.fade(largeClock.getBelow());
        }

        public static void fadeSmallClock(TransitionBuilderImpl transitionBuilderImpl) {
            transitionBuilderImpl.fade(LockscreenElementKeys.Clock.INSTANCE.getSmall());
            LockscreenElementKeys.Smartspace.DWA.SmallClock smallClock = LockscreenElementKeys.Smartspace.DWA.SmallClock.INSTANCE;
            transitionBuilderImpl.fade(smallClock.getRow());
            transitionBuilderImpl.fade(smallClock.getColumn());
        }

        public final void AODNotifications(LockscreenScope lockscreenScope, Modifier modifier, Composer composer, int i) {
            int i2;
            Composer composerStartRestartGroup = composer.startRestartGroup(-1599751169);
            int i3 = 2;
            if ((i & 6) == 0) {
                i2 = (composerStartRestartGroup.changed(lockscreenScope) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            int i4 = i2 | 48;
            if ((i & 384) == 0) {
                i4 |= composerStartRestartGroup.changedInstance(this) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
            }
            int i5 = 1;
            if (composerStartRestartGroup.shouldExecute((i4 & 147) != 146, i4 & 1)) {
                Modifier.Companion companion = Modifier.Companion;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart("com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider.RegionLayout.AODNotifications (LockscreenUpperRegionElementProvider.kt:111)");
                }
                boolean zIsDozing = this.viewModel.isDozing();
                LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17 lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17 = new LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17(i3);
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17.f$0 = lockscreenScope;
                VarHandle.storeStoreFence();
                AnimatedVisibilityKt.AnimatedVisibility(zIsDozing, companion, (EnterTransition) null, (ExitTransition) null, (String) null, ComposableLambdaKt.rememberComposableLambda(1236749863, true, lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17, composerStartRestartGroup, 54), composerStartRestartGroup, (i4 & 112) | 196608, 28);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier = companion;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                LockscreenUpperRegionElementProvider$RegionLayout$$ExternalSyntheticLambda1 lockscreenUpperRegionElementProvider$RegionLayout$$ExternalSyntheticLambda1 = new LockscreenUpperRegionElementProvider$RegionLayout$$ExternalSyntheticLambda1(i5);
                lockscreenUpperRegionElementProvider$RegionLayout$$ExternalSyntheticLambda1.f$0 = this;
                lockscreenUpperRegionElementProvider$RegionLayout$$ExternalSyntheticLambda1.f$1 = lockscreenScope;
                lockscreenUpperRegionElementProvider$RegionLayout$$ExternalSyntheticLambda1.f$2 = modifier;
                lockscreenUpperRegionElementProvider$RegionLayout$$ExternalSyntheticLambda1.f$3 = i;
                VarHandle.storeStoreFence();
                scopeUpdateScopeEndRestartGroup.updateScope(lockscreenUpperRegionElementProvider$RegionLayout$$ExternalSyntheticLambda1);
            }
        }

        public abstract void Layout(LockscreenScope lockscreenScope, Modifier modifier, Composer composer, int i);

        public final void Notifications(LockscreenScope lockscreenScope, Modifier modifier, Composer composer, int i) {
            int i2;
            Modifier modifier2;
            Composer composerStartRestartGroup = composer.startRestartGroup(-1920877065);
            if ((i & 6) == 0) {
                i2 = (composerStartRestartGroup.changed(lockscreenScope) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            int i3 = i2 | 48;
            if ((i & 384) == 0) {
                i3 |= composerStartRestartGroup.changedInstance(this) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
            }
            int i4 = 0;
            int i5 = 1;
            if (composerStartRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
                modifier2 = Modifier.Companion;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart("com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider.RegionLayout.Notifications (LockscreenUpperRegionElementProvider.kt:99)");
                }
                Modifier modifierFillMaxHeight$default = SizeKt.fillMaxHeight$default(modifier2, 0.0f, 1, null);
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composerStartRestartGroup, 0);
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxHeight$default);
                ComposeUiNode.Companion companion = ComposeUiNode.Companion;
                Function0 constructor = companion.getConstructor();
                if (composerStartRestartGroup.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                    throw null;
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composerM326constructorimpl = Updater.m326constructorimpl(composerStartRestartGroup);
                Function2 function2M = CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0.m(companion, composerM326constructorimpl, measurePolicyColumnMeasurePolicy, composerM326constructorimpl, currentCompositionLocalMap);
                if (composerM326constructorimpl.getInserting() || !Intrinsics.areEqual(composerM326constructorimpl.rememberedValue(), Integer.valueOf(iHashCode))) {
                    AnimatedContentKt$$ExternalSyntheticOutline0.m(iHashCode, composerM326constructorimpl, iHashCode, function2M);
                }
                Updater.m327setimpl(composerM326constructorimpl, modifierMaterializeModifier, companion.getSetModifier());
                AODNotifications(lockscreenScope, null, composerStartRestartGroup, i3 & 910);
                boolean zBooleanValue = ((Boolean) this.viewModel.isNotificationStackActive$delegate.getValue()).booleanValue();
                LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17 lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17 = new LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17(i5);
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17.f$0 = lockscreenScope;
                VarHandle.storeStoreFence();
                AnimatedVisibilityKt.AnimatedVisibility(ColumnScopeInstance.INSTANCE, zBooleanValue, (Modifier) null, (EnterTransition) null, (ExitTransition) null, (String) null, ComposableLambdaKt.rememberComposableLambda(-1626187067, true, lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17, composerStartRestartGroup, 54), composerStartRestartGroup, 1572870, 30);
                composerStartRestartGroup.endNode();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                modifier2 = modifier;
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                LockscreenUpperRegionElementProvider$RegionLayout$$ExternalSyntheticLambda1 lockscreenUpperRegionElementProvider$RegionLayout$$ExternalSyntheticLambda1 = new LockscreenUpperRegionElementProvider$RegionLayout$$ExternalSyntheticLambda1(i4);
                lockscreenUpperRegionElementProvider$RegionLayout$$ExternalSyntheticLambda1.f$0 = this;
                lockscreenUpperRegionElementProvider$RegionLayout$$ExternalSyntheticLambda1.f$1 = lockscreenScope;
                lockscreenUpperRegionElementProvider$RegionLayout$$ExternalSyntheticLambda1.f$2 = modifier2;
                lockscreenUpperRegionElementProvider$RegionLayout$$ExternalSyntheticLambda1.f$3 = i;
                VarHandle.storeStoreFence();
                scopeUpdateScopeEndRestartGroup.updateScope(lockscreenUpperRegionElementProvider$RegionLayout$$ExternalSyntheticLambda1);
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class UpperRegionElement implements LockscreenElement {
        public Context context;
        public ElementKey key;
        public /* synthetic */ LockscreenUpperRegionElementProvider this$0;

        /* JADX WARN: Removed duplicated region for block: B:23:0x0047  */
        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElement
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void LockscreenElement(com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope r10, androidx.compose.runtime.Composer r11, int r12) {
            /*
                Method dump skipped, instruction units count: 254
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider.UpperRegionElement.LockscreenElement(com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope, androidx.compose.runtime.Composer, int):void");
        }

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement
        public final Context getContext() {
            return this.context;
        }

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElement, com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement
        public final ElementKey getKey() {
            return this.key;
        }

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement
        public final Key getKey() {
            return this.key;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class WideLayout extends RegionLayout {
        public WideLayout(LockscreenUpperRegionViewModel lockscreenUpperRegionViewModel) {
            super(lockscreenUpperRegionViewModel);
        }

        /* JADX WARN: Removed duplicated region for block: B:40:0x00ad  */
        /* JADX WARN: Removed duplicated region for block: B:45:0x00d6  */
        /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
        @Override // com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider.RegionLayout
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void Layout(com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope r10, androidx.compose.ui.Modifier r11, androidx.compose.runtime.Composer r12, int r13) {
            /*
                Method dump skipped, instruction units count: 264
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider.WideLayout.Layout(com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
        }

        public final void NotificationsEndLargeClock(LockscreenScope lockscreenScope, Modifier modifier, Composer composer, int i) {
            int i2;
            WideLayout wideLayout;
            Composer composerStartRestartGroup = composer.startRestartGroup(1189415796);
            int i3 = 4;
            int i4 = 2;
            if ((i & 6) == 0) {
                i2 = (composerStartRestartGroup.changed(lockscreenScope) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            int i5 = i2 | 48;
            if ((i & 384) == 0) {
                i5 |= composerStartRestartGroup.changedInstance(this) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
            }
            if (composerStartRestartGroup.shouldExecute((i5 & 147) != 146, i5 & 1)) {
                Modifier.Companion companion = Modifier.Companion;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart("com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider.WideLayout.NotificationsEndLargeClock (LockscreenUpperRegionElementProvider.kt:334)");
                }
                LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17 lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17 = new LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17(i3);
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17.f$0 = lockscreenScope;
                VarHandle.storeStoreFence();
                ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(489562965, true, lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17, composerStartRestartGroup, 54);
                LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda18 lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda18 = new LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda18(i4);
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda18.f$0 = this;
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda18.f$1 = lockscreenScope;
                VarHandle.storeStoreFence();
                wideLayout = this;
                wideLayout.TwoColumn(companion, composableLambdaRememberComposableLambda, ComposableLambdaKt.rememberComposableLambda(665891222, true, lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda18, composerStartRestartGroup, 54), composerStartRestartGroup, ((i5 >> 3) & 14) | 432 | ((i5 << 3) & 7168), 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier = companion;
            } else {
                wideLayout = this;
                composerStartRestartGroup.skipToGroupEnd();
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda19 lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda19 = new LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda19(i4);
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda19.f$0 = wideLayout;
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda19.f$1 = lockscreenScope;
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda19.f$2 = modifier;
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda19.f$3 = i;
                VarHandle.storeStoreFence();
                scopeUpdateScopeEndRestartGroup.updateScope(lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda19);
            }
        }

        public final void NotificationsEndSmallClock(LockscreenScope lockscreenScope, Modifier modifier, Composer composer, int i) {
            int i2;
            WideLayout wideLayout;
            Composer composerStartRestartGroup = composer.startRestartGroup(529299752);
            if ((i & 6) == 0) {
                i2 = (composerStartRestartGroup.changed(lockscreenScope) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            int i3 = i2 | 48;
            if ((i & 384) == 0) {
                i3 |= composerStartRestartGroup.changedInstance(this) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
            }
            int i4 = 0;
            if (composerStartRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
                Modifier.Companion companion = Modifier.Companion;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart("com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider.WideLayout.NotificationsEndSmallClock (LockscreenUpperRegionElementProvider.kt:345)");
                }
                LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17 lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17 = new LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17(i4);
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17.f$0 = lockscreenScope;
                VarHandle.storeStoreFence();
                ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-170553079, true, lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17, composerStartRestartGroup, 54);
                LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda18 lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda18 = new LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda18(i4);
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda18.f$0 = this;
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda18.f$1 = lockscreenScope;
                VarHandle.storeStoreFence();
                wideLayout = this;
                wideLayout.TwoColumn(companion, composableLambdaRememberComposableLambda, ComposableLambdaKt.rememberComposableLambda(5775178, true, lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda18, composerStartRestartGroup, 54), composerStartRestartGroup, ((i3 >> 3) & 14) | 432 | ((i3 << 3) & 7168), 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier = companion;
            } else {
                wideLayout = this;
                composerStartRestartGroup.skipToGroupEnd();
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda19 lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda19 = new LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda19(i4);
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda19.f$0 = wideLayout;
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda19.f$1 = lockscreenScope;
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda19.f$2 = modifier;
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda19.f$3 = i;
                VarHandle.storeStoreFence();
                scopeUpdateScopeEndRestartGroup.updateScope(lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda19);
            }
        }

        public final void NotificationsStartLargeClock(LockscreenScope lockscreenScope, Modifier modifier, Composer composer, int i) {
            int i2;
            WideLayout wideLayout;
            Composer composerStartRestartGroup = composer.startRestartGroup(-1498986885);
            if ((i & 6) == 0) {
                i2 = (composerStartRestartGroup.changed(lockscreenScope) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            int i3 = i2 | 48;
            if ((i & 384) == 0) {
                i3 |= composerStartRestartGroup.changedInstance(this) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
            }
            int i4 = 1;
            if (composerStartRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
                Modifier.Companion companion = Modifier.Companion;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart("com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider.WideLayout.NotificationsStartLargeClock (LockscreenUpperRegionElementProvider.kt:294)");
                }
                LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda18 lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda18 = new LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda18(i4);
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda18.f$1 = lockscreenScope;
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda18.f$0 = this;
                VarHandle.storeStoreFence();
                ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(252307996, true, lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda18, composerStartRestartGroup, 54);
                LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17 lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17 = new LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17(3);
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17.f$0 = lockscreenScope;
                VarHandle.storeStoreFence();
                wideLayout = this;
                wideLayout.TwoColumn(companion, composableLambdaRememberComposableLambda, ComposableLambdaKt.rememberComposableLambda(-2094928867, true, lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17, composerStartRestartGroup, 54), composerStartRestartGroup, ((i3 >> 3) & 14) | 432 | ((i3 << 3) & 7168), 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier = companion;
            } else {
                wideLayout = this;
                composerStartRestartGroup.skipToGroupEnd();
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda19 lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda19 = new LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda19(i4);
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda19.f$0 = wideLayout;
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda19.f$1 = lockscreenScope;
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda19.f$2 = modifier;
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda19.f$3 = i;
                VarHandle.storeStoreFence();
                scopeUpdateScopeEndRestartGroup.updateScope(lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda19);
            }
        }

        public final void NotificationsStartSmallClock(LockscreenScope lockscreenScope, Modifier modifier, Composer composer, int i) {
            int i2;
            WideLayout wideLayout;
            Composer composerStartRestartGroup = composer.startRestartGroup(2135864367);
            if ((i & 6) == 0) {
                i2 = (composerStartRestartGroup.changed(lockscreenScope) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            int i3 = i2 | 48;
            if ((i & 384) == 0) {
                i3 |= composerStartRestartGroup.changedInstance(this) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
            }
            int i4 = 3;
            if (composerStartRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
                Modifier.Companion companion = Modifier.Companion;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart("com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider.WideLayout.NotificationsStartSmallClock (LockscreenUpperRegionElementProvider.kt:310)");
                }
                LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda18 lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda18 = new LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda18(i4);
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda18.f$1 = lockscreenScope;
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda18.f$0 = this;
                VarHandle.storeStoreFence();
                wideLayout = this;
                wideLayout.TwoColumn(companion, ComposableLambdaKt.rememberComposableLambda(-407808048, true, lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda18, composerStartRestartGroup, 54), null, composerStartRestartGroup, ((i3 >> 3) & 14) | 48 | ((i3 << 3) & 7168), 4);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier = companion;
            } else {
                wideLayout = this;
                composerStartRestartGroup.skipToGroupEnd();
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda19 lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda19 = new LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda19(i4);
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda19.f$0 = wideLayout;
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda19.f$1 = lockscreenScope;
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda19.f$2 = modifier;
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda19.f$3 = i;
                VarHandle.storeStoreFence();
                scopeUpdateScopeEndRestartGroup.updateScope(lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda19);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:101:0x0246  */
        /* JADX WARN: Removed duplicated region for block: B:104:0x0250  */
        /* JADX WARN: Removed duplicated region for block: B:106:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:30:0x0052  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x0066  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x0068  */
        /* JADX WARN: Removed duplicated region for block: B:41:0x0071  */
        /* JADX WARN: Removed duplicated region for block: B:62:0x0104  */
        /* JADX WARN: Removed duplicated region for block: B:78:0x01a4  */
        /* JADX WARN: Removed duplicated region for block: B:80:0x01ac  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void TwoColumn(androidx.compose.ui.Modifier r21, kotlin.jvm.functions.Function3 r22, kotlin.jvm.functions.Function3 r23, androidx.compose.runtime.Composer r24, int r25, int r26) {
            /*
                Method dump skipped, instruction units count: 616
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider.WideLayout.TwoColumn(androidx.compose.ui.Modifier, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int):void");
        }
    }

    @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementProvider
    public final List getElements() {
        return (List) this.elements$delegate.getValue();
    }
}
