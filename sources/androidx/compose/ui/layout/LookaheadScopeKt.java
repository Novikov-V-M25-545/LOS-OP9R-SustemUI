package androidx.compose.ui.layout;

import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.Updater$$ExternalSyntheticLambda0;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.InnerNodeCoordinator;
import androidx.compose.ui.node.LayoutNode;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class LookaheadScopeKt {
    public static final Function2 defaultPlacementApproachInProgress = new Function2() { // from class: androidx.compose.ui.layout.LookaheadScopeKt$defaultPlacementApproachInProgress$1
        @Override // kotlin.jvm.functions.Function2
        public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return Boolean.FALSE;
        }
    };

    public static final void LookaheadScope(final Function3 function3, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(441837433);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(function3) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.ui.layout.LookaheadScope (LookaheadScope.kt:48)");
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.Companion;
            Object obj = objRememberedValue;
            if (objRememberedValue == companion.getEmpty()) {
                LookaheadScopeImpl lookaheadScopeImpl = new LookaheadScopeImpl();
                lookaheadScopeImpl.scopeCoordinates = null;
                composerStartRestartGroup.updateRememberedValue(lookaheadScopeImpl);
                obj = lookaheadScopeImpl;
            }
            Object obj2 = (LookaheadScopeImpl) obj;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: androidx.compose.ui.layout.LookaheadScopeKt$LookaheadScope$1$1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return new LayoutNode(2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            Function0 function0 = (Function0) objRememberedValue2;
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
                throw null;
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(function0);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM326constructorimpl = Updater.m326constructorimpl(composerStartRestartGroup);
            LookaheadScopeKt$LookaheadScope$2$1 lookaheadScopeKt$LookaheadScope$2$1 = new Function1() { // from class: androidx.compose.ui.layout.LookaheadScopeKt$LookaheadScope$2$1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj3) {
                    ((LayoutNode) obj3).isVirtualLookaheadRoot = true;
                    return Unit.INSTANCE;
                }
            };
            if (composerM326constructorimpl.getInserting()) {
                Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda0 = new Updater$$ExternalSyntheticLambda0();
                updater$$ExternalSyntheticLambda0.f$0 = lookaheadScopeKt$LookaheadScope$2$1;
                VarHandle.storeStoreFence();
                composerM326constructorimpl.apply(Unit.INSTANCE, updater$$ExternalSyntheticLambda0);
            }
            Updater.m327setimpl(composerM326constructorimpl, obj2, new Function2() { // from class: androidx.compose.ui.layout.LookaheadScopeKt$LookaheadScope$2$2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    final LayoutNode layoutNode = (LayoutNode) obj3;
                    ((LookaheadScopeImpl) obj4).scopeCoordinates = new Function0() { // from class: androidx.compose.ui.layout.LookaheadScopeKt$LookaheadScope$2$2.1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            LayoutNode parent$ui_release = layoutNode.getParent$ui_release();
                            parent$ui_release.getClass();
                            InnerNodeCoordinator innerNodeCoordinator = parent$ui_release.nodes.innerCoordinator;
                            innerNodeCoordinator.getClass();
                            return innerNodeCoordinator;
                        }
                    };
                    return Unit.INSTANCE;
                }
            });
            function3.invoke(obj2, composerStartRestartGroup, Integer.valueOf((i2 << 3) & 112));
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.ui.layout.LookaheadScopeKt.LookaheadScope.4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    ((Number) obj4).intValue();
                    LookaheadScopeKt.LookaheadScope(function3, (Composer) obj3, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                    return Unit.INSTANCE;
                }
            });
        }
    }

    public static Modifier approachLayout$default(Modifier modifier, Function1 function1, Function3 function3) {
        ApproachLayoutElement approachLayoutElement = new ApproachLayoutElement();
        approachLayoutElement.approachMeasure = function3;
        approachLayoutElement.isMeasurementApproachInProgress = function1;
        approachLayoutElement.isPlacementApproachInProgress = defaultPlacementApproachInProgress;
        VarHandle.storeStoreFence();
        return modifier.then(approachLayoutElement);
    }
}
