package com.android.systemui.keyguard.ui.composable.elements;

import android.content.Context;
import androidx.compose.animation.AnimatedContentKt$$ExternalSyntheticOutline0;
import androidx.compose.animation.CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.res.PrimitiveResources_androidKt;
import androidx.compose.ui.unit.Density;
import androidx.lifecycle.compose.FlowExtKt;
import com.android.compose.animation.scene.ElementKey;
import com.android.compose.animation.scene.Key;
import com.android.systemui.customization.clocks.R$dimen;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardClockViewModel;
import com.android.systemui.plugins.keyguard.VRectF;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElement;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementKeys;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementProvider;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ClockRegionElementProvider implements LockscreenElementProvider {
    public Context context;
    public Lazy elements$delegate;
    public KeyguardClockViewModel keyguardClockViewModel;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class LargeClockRegionElement implements LockscreenElement {
        public Context context;
        public ElementKey key;
        public /* synthetic */ ClockRegionElementProvider this$0;

        /* JADX WARN: Removed duplicated region for block: B:34:0x010d  */
        /* JADX WARN: Removed duplicated region for block: B:69:0x0298  */
        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElement
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void LockscreenElement(com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope r30, androidx.compose.runtime.Composer r31, int r32) {
            /*
                Method dump skipped, instruction units count: 704
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.composable.elements.ClockRegionElementProvider.LargeClockRegionElement.LockscreenElement(com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope, androidx.compose.runtime.Composer, int):void");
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
    public final class SmallClockRegionElement implements LockscreenElement {
        public Context context;
        public ElementKey key;
        public /* synthetic */ ClockRegionElementProvider this$0;

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElement
        public final void LockscreenElement(LockscreenScope lockscreenScope, Composer composer, int i) {
            int i2;
            KeyguardClockViewModel keyguardClockViewModel = this.this$0.keyguardClockViewModel;
            Composer composerStartRestartGroup = composer.startRestartGroup(1992918906);
            if ((i & 6) == 0) {
                i2 = (composerStartRestartGroup.changed(lockscreenScope) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart("com.android.systemui.keyguard.ui.composable.elements.ClockRegionElementProvider.SmallClockRegionElement.LockscreenElement (ClockRegionElementProvider.kt:67)");
                }
                MutableState mutableStateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(keyguardClockViewModel.shouldDateWeatherBeBelowSmallClock, composerStartRestartGroup);
                MutableState mutableStateCollectAsStateWithLifecycle2 = FlowExtKt.collectAsStateWithLifecycle(keyguardClockViewModel.clockEventController.smallClockBounds, composerStartRestartGroup);
                float fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R$dimen.clock_padding_start, composerStartRestartGroup, 0);
                Modifier.Companion companion = Modifier.Companion;
                Arrangement arrangement = Arrangement.INSTANCE;
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(arrangement.getTop(), Alignment.Companion.getStart(), composerStartRestartGroup, 0);
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                ComposeUiNode.Companion companion2 = ComposeUiNode.Companion;
                Function0 constructor = companion2.getConstructor();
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
                Function2 function2M = CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0.m(companion2, composerM326constructorimpl, measurePolicyColumnMeasurePolicy, composerM326constructorimpl, currentCompositionLocalMap);
                if (composerM326constructorimpl.getInserting() || !Intrinsics.areEqual(composerM326constructorimpl.rememberedValue(), Integer.valueOf(iHashCode))) {
                    AnimatedContentKt$$ExternalSyntheticOutline0.m(iHashCode, composerM326constructorimpl, iHashCode, function2M);
                }
                Updater.m327setimpl(composerM326constructorimpl, modifierMaterializeModifier, companion2.getSetModifier());
                Modifier modifierM128paddingqDBjuR0$default = PaddingKt.m128paddingqDBjuR0$default(PaddingKt.m126paddingVpY3zN4$default(companion, fDimensionResource, 0.0f, 2, null), 0.0f, PrimitiveResources_androidKt.dimensionResource(R.dimen.keyguard_clock_top_margin, composerStartRestartGroup, 0), 0.0f, 0.0f, 13, null);
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement.getStart(), Alignment.Companion.CenterVertically, composerStartRestartGroup, 48);
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM128paddingqDBjuR0$default);
                Function0 constructor2 = companion2.getConstructor();
                if (composerStartRestartGroup.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                    throw null;
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor2);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composerM326constructorimpl2 = Updater.m326constructorimpl(composerStartRestartGroup);
                Function2 function2M2 = CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0.m(companion2, composerM326constructorimpl2, measurePolicyRowMeasurePolicy, composerM326constructorimpl2, currentCompositionLocalMap2);
                if (composerM326constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM326constructorimpl2.rememberedValue(), Integer.valueOf(iHashCode2))) {
                    AnimatedContentKt$$ExternalSyntheticOutline0.m(iHashCode2, composerM326constructorimpl2, iHashCode2, function2M2);
                }
                Updater.m327setimpl(composerM326constructorimpl2, modifierMaterializeModifier2, companion2.getSetModifier());
                composerStartRestartGroup.startReplaceGroup(-186026535);
                Density density = (Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity());
                int i3 = (i2 << 6) & 896;
                lockscreenScope.LockscreenElement(LockscreenElementKeys.Clock.INSTANCE.getSmall(), SizeKt.m133heightInVpY3zN4$default(SizeKt.m145widthInVpY3zN4$default(companion, density.mo54toDpu2uoSUM(VRectF.m2498getWidthimpl(((VRectF) mutableStateCollectAsStateWithLifecycle2.getValue()).m2504unboximpl())), 0.0f, 2), density.mo54toDpu2uoSUM(VRectF.m2493getHeightimpl(((VRectF) mutableStateCollectAsStateWithLifecycle2.getValue()).m2504unboximpl())), 0.0f, 2, null), composerStartRestartGroup, i3);
                composerStartRestartGroup.endReplaceGroup();
                if (((Boolean) mutableStateCollectAsStateWithLifecycle.getValue()).booleanValue()) {
                    composerStartRestartGroup.startReplaceGroup(-1476070078);
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1471480559);
                    lockscreenScope.LockscreenElement(LockscreenElementKeys.Smartspace.DWA.SmallClock.INSTANCE.getColumn(), PaddingKt.m126paddingVpY3zN4$default(companion, PrimitiveResources_androidKt.dimensionResource(R.dimen.smartspace_padding_horizontal, composerStartRestartGroup, 0), 0.0f, 2, null), composerStartRestartGroup, i3);
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.endNode();
                if (((Boolean) mutableStateCollectAsStateWithLifecycle.getValue()).booleanValue()) {
                    composerStartRestartGroup.startReplaceGroup(-610545450);
                    lockscreenScope.LockscreenElement(LockscreenElementKeys.Smartspace.DWA.SmallClock.INSTANCE.getRow(), PaddingKt.m126paddingVpY3zN4$default(companion, fDimensionResource, 0.0f, 2, null), composerStartRestartGroup, i3);
                } else {
                    composerStartRestartGroup.startReplaceGroup(-615571170);
                }
                composerStartRestartGroup.endReplaceGroup();
                LockscreenScope.Companion.LockscreenElement(lockscreenScope, LockscreenElementKeys.Smartspace.INSTANCE.getCards(), composerStartRestartGroup, (i2 & 14) | 384);
                composerStartRestartGroup.endNode();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                ClockRegionElementProvider$LargeClockRegionElement$$ExternalSyntheticLambda0 clockRegionElementProvider$LargeClockRegionElement$$ExternalSyntheticLambda0 = new ClockRegionElementProvider$LargeClockRegionElement$$ExternalSyntheticLambda0(1);
                clockRegionElementProvider$LargeClockRegionElement$$ExternalSyntheticLambda0.f$0 = this;
                clockRegionElementProvider$LargeClockRegionElement$$ExternalSyntheticLambda0.f$1 = lockscreenScope;
                clockRegionElementProvider$LargeClockRegionElement$$ExternalSyntheticLambda0.f$2 = i;
                VarHandle.storeStoreFence();
                scopeUpdateScopeEndRestartGroup.updateScope(clockRegionElementProvider$LargeClockRegionElement$$ExternalSyntheticLambda0);
            }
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

    @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementProvider
    public final List getElements() {
        return (List) this.elements$delegate.getValue();
    }
}
