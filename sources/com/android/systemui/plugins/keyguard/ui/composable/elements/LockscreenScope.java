package com.android.systemui.plugins.keyguard.ui.composable.elements;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.BaseContentScope;
import com.android.compose.animation.scene.ContentScope;
import com.android.compose.animation.scene.ElementKey;
import com.android.compose.animation.scene.Key;
import com.android.compose.animation.scene.MovableElementKey;
import com.android.compose.animation.scene.SceneKey;
import com.android.compose.animation.scene.SceneTransitionLayoutScope;
import com.android.compose.animation.scene.SceneTransitionsBuilder;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface LockscreenScope {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit Element$lambda$6(Companion companion, LockscreenScope lockscreenScope, ElementKey elementKey, Function3 function3, int i, Composer composer, int i2) {
            companion.Element(lockscreenScope, elementKey, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit ElementWithValues$lambda$7(Companion companion, LockscreenScope lockscreenScope, ElementKey elementKey, Function3 function3, int i, Composer composer, int i2) {
            companion.ElementWithValues(lockscreenScope, elementKey, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit LockscreenElement$lambda$9(Companion companion, LockscreenScope lockscreenScope, Key key, int i, Composer composer, int i2) {
            companion.LockscreenElement(lockscreenScope, key, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit MovableElement$lambda$8(Companion companion, LockscreenScope lockscreenScope, MovableElementKey movableElementKey, Function3 function3, int i, Composer composer, int i2) {
            companion.MovableElement(lockscreenScope, movableElementKey, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit NestedScenes$lambda$1$lambda$0(Function1 function1, SceneTransitionsBuilder sceneTransitionsBuilder) {
            function1.invoke(sceneTransitionsBuilder);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit NestedScenes$lambda$4$lambda$3(Function1 function1, LockscreenScope lockscreenScope, SceneTransitionLayoutScope sceneTransitionLayoutScope) {
            function1.invoke(new NestedSceneScopeImpl(lockscreenScope, sceneTransitionLayoutScope));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit NestedScenes$lambda$5(Companion companion, LockscreenScope lockscreenScope, SceneKey sceneKey, Function1 function1, Modifier modifier, Function1 function12, int i, int i2, Composer composer, int i3) {
            companion.NestedScenes(lockscreenScope, sceneKey, function1, modifier, function12, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
            return Unit.INSTANCE;
        }

        public final void Element(LockscreenScope lockscreenScope, ElementKey elementKey, Function3 function3, Composer composer, int i) {
            int i2;
            LockscreenScope lockscreenScope2;
            ElementKey elementKey2;
            Function3 function32;
            Composer composerStartRestartGroup = composer.startRestartGroup(1113474757);
            if ((i & 6) == 0) {
                i2 = (composerStartRestartGroup.changed(lockscreenScope) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            if ((i & 48) == 0) {
                i2 |= composerStartRestartGroup.changed(elementKey) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                i2 |= composerStartRestartGroup.changedInstance(function3) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
            }
            int i3 = 1;
            if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart("com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope.Companion.Element (LockscreenScope.kt:126)");
                }
                lockscreenScope2 = lockscreenScope;
                elementKey2 = elementKey;
                function32 = function3;
                lockscreenScope2.Element(elementKey2, Modifier.Companion, function32, composerStartRestartGroup, ((i2 >> 3) & 14) | 48 | (i2 & 896) | ((i2 << 9) & 7168));
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                lockscreenScope2 = lockscreenScope;
                elementKey2 = elementKey;
                function32 = function3;
                composerStartRestartGroup.skipToGroupEnd();
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                LockscreenScope$Companion$$ExternalSyntheticLambda1 lockscreenScope$Companion$$ExternalSyntheticLambda1 = new LockscreenScope$Companion$$ExternalSyntheticLambda1(i3);
                lockscreenScope$Companion$$ExternalSyntheticLambda1.f$0 = this;
                lockscreenScope$Companion$$ExternalSyntheticLambda1.f$1 = lockscreenScope2;
                lockscreenScope$Companion$$ExternalSyntheticLambda1.f$2 = elementKey2;
                lockscreenScope$Companion$$ExternalSyntheticLambda1.f$3 = function32;
                lockscreenScope$Companion$$ExternalSyntheticLambda1.f$4 = i;
                VarHandle.storeStoreFence();
                scopeUpdateScopeEndRestartGroup.updateScope(lockscreenScope$Companion$$ExternalSyntheticLambda1);
            }
        }

        public final void ElementWithValues(LockscreenScope lockscreenScope, ElementKey elementKey, Function3 function3, Composer composer, int i) {
            int i2;
            LockscreenScope lockscreenScope2;
            ElementKey elementKey2;
            Function3 function32;
            Composer composerStartRestartGroup = composer.startRestartGroup(-316101539);
            if ((i & 6) == 0) {
                i2 = (composerStartRestartGroup.changed(lockscreenScope) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            if ((i & 48) == 0) {
                i2 |= composerStartRestartGroup.changed(elementKey) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                i2 |= composerStartRestartGroup.changedInstance(function3) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
            }
            int i3 = 0;
            if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart("com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope.Companion.ElementWithValues (LockscreenScope.kt:134)");
                }
                lockscreenScope2 = lockscreenScope;
                elementKey2 = elementKey;
                function32 = function3;
                lockscreenScope2.ElementWithValues(elementKey2, Modifier.Companion, function32, composerStartRestartGroup, ((i2 >> 3) & 14) | 48 | (i2 & 896) | ((i2 << 9) & 7168));
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                lockscreenScope2 = lockscreenScope;
                elementKey2 = elementKey;
                function32 = function3;
                composerStartRestartGroup.skipToGroupEnd();
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                LockscreenScope$Companion$$ExternalSyntheticLambda1 lockscreenScope$Companion$$ExternalSyntheticLambda1 = new LockscreenScope$Companion$$ExternalSyntheticLambda1(i3);
                lockscreenScope$Companion$$ExternalSyntheticLambda1.f$0 = this;
                lockscreenScope$Companion$$ExternalSyntheticLambda1.f$1 = lockscreenScope2;
                lockscreenScope$Companion$$ExternalSyntheticLambda1.f$2 = elementKey2;
                lockscreenScope$Companion$$ExternalSyntheticLambda1.f$3 = function32;
                lockscreenScope$Companion$$ExternalSyntheticLambda1.f$4 = i;
                VarHandle.storeStoreFence();
                scopeUpdateScopeEndRestartGroup.updateScope(lockscreenScope$Companion$$ExternalSyntheticLambda1);
            }
        }

        public final void LockscreenElement(LockscreenScope lockscreenScope, Key key, Composer composer, int i) {
            int i2;
            Composer composerStartRestartGroup = composer.startRestartGroup(-1260728748);
            if ((i & 6) == 0) {
                i2 = (composerStartRestartGroup.changed(lockscreenScope) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            if ((i & 48) == 0) {
                i2 |= composerStartRestartGroup.changed(key) ? 32 : 16;
            }
            if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart("com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope.Companion.LockscreenElement (LockscreenScope.kt:149)");
                }
                lockscreenScope.LockscreenElement(key, Modifier.Companion, composerStartRestartGroup, ((i2 << 6) & 896) | ((i2 >> 3) & 14) | 48);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                LockscreenScope$Companion$$ExternalSyntheticLambda0 lockscreenScope$Companion$$ExternalSyntheticLambda0 = new LockscreenScope$Companion$$ExternalSyntheticLambda0();
                lockscreenScope$Companion$$ExternalSyntheticLambda0.f$0 = this;
                lockscreenScope$Companion$$ExternalSyntheticLambda0.f$1 = lockscreenScope;
                lockscreenScope$Companion$$ExternalSyntheticLambda0.f$2 = key;
                lockscreenScope$Companion$$ExternalSyntheticLambda0.f$3 = i;
                VarHandle.storeStoreFence();
                scopeUpdateScopeEndRestartGroup.updateScope(lockscreenScope$Companion$$ExternalSyntheticLambda0);
            }
        }

        public final void MovableElement(LockscreenScope lockscreenScope, MovableElementKey movableElementKey, Function3 function3, Composer composer, int i) {
            int i2;
            LockscreenScope lockscreenScope2;
            MovableElementKey movableElementKey2;
            Function3 function32;
            Composer composerStartRestartGroup = composer.startRestartGroup(-1865153107);
            int i3 = 2;
            if ((i & 6) == 0) {
                i2 = (composerStartRestartGroup.changed(lockscreenScope) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            if ((i & 48) == 0) {
                i2 |= composerStartRestartGroup.changed(movableElementKey) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                i2 |= composerStartRestartGroup.changedInstance(function3) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
            }
            if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart("com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope.Companion.MovableElement (LockscreenScope.kt:144)");
                }
                lockscreenScope2 = lockscreenScope;
                movableElementKey2 = movableElementKey;
                function32 = function3;
                lockscreenScope2.MovableElement(movableElementKey2, Modifier.Companion, function32, composerStartRestartGroup, ((i2 >> 3) & 14) | 48 | (i2 & 896) | ((i2 << 9) & 7168));
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                lockscreenScope2 = lockscreenScope;
                movableElementKey2 = movableElementKey;
                function32 = function3;
                composerStartRestartGroup.skipToGroupEnd();
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                LockscreenScope$Companion$$ExternalSyntheticLambda1 lockscreenScope$Companion$$ExternalSyntheticLambda1 = new LockscreenScope$Companion$$ExternalSyntheticLambda1(i3);
                lockscreenScope$Companion$$ExternalSyntheticLambda1.f$0 = this;
                lockscreenScope$Companion$$ExternalSyntheticLambda1.f$1 = lockscreenScope2;
                lockscreenScope$Companion$$ExternalSyntheticLambda1.f$2 = movableElementKey2;
                lockscreenScope$Companion$$ExternalSyntheticLambda1.f$3 = function32;
                lockscreenScope$Companion$$ExternalSyntheticLambda1.f$4 = i;
                VarHandle.storeStoreFence();
                scopeUpdateScopeEndRestartGroup.updateScope(lockscreenScope$Companion$$ExternalSyntheticLambda1);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:119:0x020a  */
        /* JADX WARN: Removed duplicated region for block: B:123:0x0232  */
        /* JADX WARN: Removed duplicated region for block: B:126:0x023d  */
        /* JADX WARN: Removed duplicated region for block: B:128:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:37:0x0066  */
        /* JADX WARN: Removed duplicated region for block: B:44:0x0079  */
        /* JADX WARN: Removed duplicated region for block: B:45:0x007c  */
        /* JADX WARN: Removed duplicated region for block: B:48:0x0085  */
        /* JADX WARN: Removed duplicated region for block: B:65:0x00c4  */
        /* JADX WARN: Removed duplicated region for block: B:82:0x015e  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void NestedScenes(com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope r24, com.android.compose.animation.scene.SceneKey r25, kotlin.jvm.functions.Function1 r26, androidx.compose.ui.Modifier r27, kotlin.jvm.functions.Function1 r28, androidx.compose.runtime.Composer r29, int r30, int r31) {
            /*
                Method dump skipped, instruction units count: 605
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope.Companion.NestedScenes(com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope, com.android.compose.animation.scene.SceneKey, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int, int):void");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface NestedSceneScope {
        void scene(SceneKey sceneKey, Function3 function3);
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class NestedSceneScopeImpl implements NestedSceneScope {
        public static final int $stable = 0;
        private final LockscreenScope parentScope;
        private final SceneTransitionLayoutScope transitionScope;

        public NestedSceneScopeImpl(LockscreenScope lockscreenScope, SceneTransitionLayoutScope sceneTransitionLayoutScope) {
            this.parentScope = lockscreenScope;
            this.transitionScope = sceneTransitionLayoutScope;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit scene$lambda$0(Function3 function3, NestedSceneScopeImpl nestedSceneScopeImpl, ContentScope contentScope, Composer composer, int i) {
            if ((i & 6) == 0) {
                i |= composer.changed(contentScope) ? 4 : 2;
            }
            if (composer.shouldExecute((i & 19) != 18, i & 1)) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart("com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope.NestedSceneScopeImpl.scene.<anonymous> (LockscreenScope.kt:93)");
                }
                function3.invoke(nestedSceneScopeImpl.parentScope.createChildScope(contentScope), composer, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composer.skipToGroupEnd();
            }
            return Unit.INSTANCE;
        }

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope.NestedSceneScope
        public void scene(SceneKey sceneKey, Function3 function3) {
            SceneTransitionLayoutScope sceneTransitionLayoutScope = this.transitionScope;
            LockscreenScope$NestedSceneScopeImpl$$ExternalSyntheticLambda0 lockscreenScope$NestedSceneScopeImpl$$ExternalSyntheticLambda0 = new LockscreenScope$NestedSceneScopeImpl$$ExternalSyntheticLambda0();
            lockscreenScope$NestedSceneScopeImpl$$ExternalSyntheticLambda0.f$0 = function3;
            lockscreenScope$NestedSceneScopeImpl$$ExternalSyntheticLambda0.f$1 = this;
            VarHandle.storeStoreFence();
            SceneTransitionLayoutScope.scene$default(sceneTransitionLayoutScope, sceneKey, null, ComposableLambdaKt.composableLambdaInstance(1291442253, true, lockscreenScope$NestedSceneScopeImpl$$ExternalSyntheticLambda0), 14);
        }
    }

    void Element(ElementKey elementKey, Modifier modifier, Function3 function3, Composer composer, int i);

    void ElementWithValues(ElementKey elementKey, Modifier modifier, Function3 function3, Composer composer, int i);

    void LockscreenElement(Key key, Modifier modifier, Composer composer, int i);

    void MovableElement(MovableElementKey movableElementKey, Modifier modifier, Function3 function3, Composer composer, int i);

    LockscreenScope createChildScope(BaseContentScope baseContentScope);

    BaseContentScope getContentScope();

    LockscreenElementContext getContext();

    LockscreenElementFactory getFactory();
}
