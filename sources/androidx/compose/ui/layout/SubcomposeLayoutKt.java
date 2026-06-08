package androidx.compose.ui.layout;

import androidx.compose.animation.AnimatedContentKt$$ExternalSyntheticOutline0;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionContext;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.LayoutNode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class SubcomposeLayoutKt {
    public static final SubcomposeLayoutKt$ReusedSlotId$1 ReusedSlotId = new SubcomposeLayoutKt$ReusedSlotId$1();

    public static final void SubcomposeLayout(final Modifier modifier, Function2 function2, Composer composer, final int i, final int i2) {
        int i3;
        final Function2 function22;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1298353104);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function2) ? 32 : 16;
        }
        if (composerStartRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            if (i4 != 0) {
                modifier = Modifier.Companion;
            }
            Modifier modifier2 = modifier;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.ui.layout.SubcomposeLayout (SubcomposeLayout.kt:92)");
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new SubcomposeLayoutState(NoOpSubcomposeSlotReusePolicy.INSTANCE);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            function22 = function2;
            SubcomposeLayout((SubcomposeLayoutState) objRememberedValue, modifier2, function22, composerStartRestartGroup, (i3 << 3) & 1008, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier = modifier2;
        } else {
            function22 = function2;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.ui.layout.SubcomposeLayoutKt.SubcomposeLayout.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    SubcomposeLayoutKt.SubcomposeLayout(modifier, function22, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    return Unit.INSTANCE;
                }
            });
        }
    }

    public static final void SubcomposeLayout(final SubcomposeLayoutState subcomposeLayoutState, Modifier modifier, final Function2 function2, Composer composer, final int i, final int i2) {
        int i3;
        Composer composerStartRestartGroup = composer.startRestartGroup(-511989831);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(subcomposeLayoutState) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function2) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
        }
        if (composerStartRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            if (i4 != 0) {
                modifier = Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.ui.layout.SubcomposeLayout (SubcomposeLayout.kt:125)");
            }
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionContext compositionContextRememberCompositionContext = ComposablesKt.rememberCompositionContext(composerStartRestartGroup);
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0 function0 = LayoutNode.Constructor;
            if (composerStartRestartGroup.getApplier() != null) {
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(function0);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composerM326constructorimpl = Updater.m326constructorimpl(composerStartRestartGroup);
                Updater.m327setimpl(composerM326constructorimpl, subcomposeLayoutState, subcomposeLayoutState.setRoot);
                Updater.m327setimpl(composerM326constructorimpl, compositionContextRememberCompositionContext, subcomposeLayoutState.setCompositionContext);
                Updater.m327setimpl(composerM326constructorimpl, function2, subcomposeLayoutState.setMeasurePolicy);
                ComposeUiNode.Companion companion = ComposeUiNode.Companion;
                Updater.m327setimpl(composerM326constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
                Updater.m327setimpl(composerM326constructorimpl, modifierMaterializeModifier, companion.getSetModifier());
                Function2 setCompositeKeyHash = companion.getSetCompositeKeyHash();
                if (composerM326constructorimpl.getInserting() || !Intrinsics.areEqual(composerM326constructorimpl.rememberedValue(), Integer.valueOf(iHashCode))) {
                    AnimatedContentKt$$ExternalSyntheticOutline0.m(iHashCode, composerM326constructorimpl, iHashCode, setCompositeKeyHash);
                }
                composerStartRestartGroup.endNode();
                if (!composerStartRestartGroup.getSkipping()) {
                    composerStartRestartGroup.startReplaceGroup(-1259274676);
                    boolean zChangedInstance = composerStartRestartGroup.changedInstance(subcomposeLayoutState);
                    Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance || objRememberedValue == Composer.Companion.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: androidx.compose.ui.layout.SubcomposeLayoutKt$SubcomposeLayout$4$1
                            {
                                super(0);
                            }

                            /* JADX WARN: Removed duplicated region for block: B:16:0x0058  */
                            @Override // kotlin.jvm.functions.Function0
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct code enable 'Show inconsistent code' option in preferences
                            */
                            public final java.lang.Object invoke() {
                                /*
                                    r15 = this;
                                    androidx.compose.ui.layout.SubcomposeLayoutState r15 = r1
                                    androidx.compose.ui.layout.LayoutNodeSubcompositionsState r15 = r15.getState()
                                    androidx.compose.ui.node.LayoutNode r0 = r15.root
                                    java.util.List r1 = r0.getFoldedChildren$ui_release()
                                    androidx.compose.runtime.collection.MutableVector$MutableVectorList r1 = (androidx.compose.runtime.collection.MutableVector.MutableVectorList) r1
                                    androidx.compose.runtime.collection.MutableVector r1 = r1.vector
                                    int r1 = r1.size
                                    int r2 = r15.reusableCount
                                    if (r2 == r1) goto L74
                                    androidx.collection.MutableScatterMap r15 = r15.nodeToNodeState
                                    java.lang.Object[] r1 = r15.values
                                    long[] r15 = r15.metadata
                                    int r2 = r15.length
                                    int r2 = r2 + (-2)
                                    r3 = 7
                                    r4 = 0
                                    if (r2 < 0) goto L5d
                                    r5 = r4
                                L24:
                                    r6 = r15[r5]
                                    long r8 = ~r6
                                    long r8 = r8 << r3
                                    long r8 = r8 & r6
                                    r10 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
                                    long r8 = r8 & r10
                                    int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
                                    if (r8 == 0) goto L58
                                    int r8 = r5 - r2
                                    int r8 = ~r8
                                    int r8 = r8 >>> 31
                                    r9 = 8
                                    int r8 = 8 - r8
                                    r10 = r4
                                L3d:
                                    if (r10 >= r8) goto L56
                                    r11 = 255(0xff, double:1.26E-321)
                                    long r11 = r11 & r6
                                    r13 = 128(0x80, double:6.3E-322)
                                    int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
                                    if (r11 >= 0) goto L52
                                    int r11 = r5 << 3
                                    int r11 = r11 + r10
                                    r11 = r1[r11]
                                    androidx.compose.ui.layout.LayoutNodeSubcompositionsState$NodeState r11 = (androidx.compose.ui.layout.LayoutNodeSubcompositionsState.NodeState) r11
                                    r12 = 1
                                    r11.forceRecompose = r12
                                L52:
                                    long r6 = r6 >> r9
                                    int r10 = r10 + 1
                                    goto L3d
                                L56:
                                    if (r8 != r9) goto L5d
                                L58:
                                    if (r5 == r2) goto L5d
                                    int r5 = r5 + 1
                                    goto L24
                                L5d:
                                    androidx.compose.ui.node.LayoutNode r15 = r0.lookaheadRoot
                                    if (r15 == 0) goto L6b
                                    androidx.compose.ui.node.LayoutNodeLayoutDelegate r15 = r0.layoutDelegate
                                    boolean r15 = r15.lookaheadMeasurePending
                                    if (r15 != 0) goto L74
                                    androidx.compose.ui.node.LayoutNode.requestLookaheadRemeasure$ui_release$default(r0, r4, r3)
                                    goto L74
                                L6b:
                                    boolean r15 = r0.getMeasurePending$ui_release()
                                    if (r15 != 0) goto L74
                                    androidx.compose.ui.node.LayoutNode.requestRemeasure$ui_release$default(r0, r4, r3)
                                L74:
                                    kotlin.Unit r15 = kotlin.Unit.INSTANCE
                                    return r15
                                */
                                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.layout.SubcomposeLayoutKt$SubcomposeLayout$4$1.invoke():java.lang.Object");
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    EffectsKt.SideEffect((Function0) objRememberedValue, composerStartRestartGroup);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1259216055);
                    composerStartRestartGroup.endReplaceGroup();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                ComposablesKt.invalidApplier();
                throw null;
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        final Modifier modifier2 = modifier;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.ui.layout.SubcomposeLayoutKt.SubcomposeLayout.5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    SubcomposeLayoutKt.SubcomposeLayout(subcomposeLayoutState, modifier2, function2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    return Unit.INSTANCE;
                }
            });
        }
    }
}
