package com.android.compose.animation.scene;

import androidx.compose.animation.AnimatedContentKt$$ExternalSyntheticOutline0;
import androidx.compose.animation.CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.DecayAnimationSpecImpl;
import androidx.compose.foundation.OverscrollFactory;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher;
import androidx.compose.ui.input.nestedscroll.NestedScrollModifierKt;
import androidx.compose.ui.layout.LookaheadScope;
import androidx.compose.ui.layout.LookaheadScopeKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.LayoutDirection;
import com.android.compose.animation.scene.Back;
import com.android.compose.animation.scene.UserActionResult;
import com.android.compose.animation.scene.content.Content;
import com.android.compose.animation.scene.content.Overlay;
import com.android.compose.animation.scene.content.Scene;
import com.android.compose.animation.scene.content.state.TransitionState;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$IntRef;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SceneTransitionLayoutImpl {
    public LookaheadScope _lookaheadScope;
    public SnapshotStateMap _overlays;
    public Map _sharedValues;
    public UserActionDistanceScopeImpl _userActionDistanceScope;
    public List ancestors;
    public CoroutineScope animationScope;
    public DecayAnimationSpecImpl decayAnimationSpec;
    public Density density;
    public float directionChangeSlop;
    public ElementStateScopeImpl elementStateScope;
    public Map elements;
    public DraggableHandler horizontalDraggableHandler;
    public boolean implicitTestTags;
    public long lastSize;
    public LayoutDirection layoutDirection;
    public SceneTransitionLayoutImpl$nestedScrollConnection$1 nestedScrollConnection;
    public NestedScrollDispatcher nestedScrollDispatcher;
    public final List overlaysToAlwaysCompose;
    public PropertyTransformationScopeImpl propertyTransformationScope;
    public SnapshotStateMap scenes;
    public List scenesToAlwaysCompose;
    public MutableSceneTransitionLayoutStateImpl state;
    public SwipeDetector swipeDetector;
    public SwipeSourceDetector swipeSourceDetector;
    public DraggableHandler verticalDraggableHandler;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class OverlayToCompose {
        public boolean isInvisible;
        public Overlay overlay;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof OverlayToCompose)) {
                return false;
            }
            OverlayToCompose overlayToCompose = (OverlayToCompose) obj;
            return this.overlay.equals(overlayToCompose.overlay) && this.isInvisible == overlayToCompose.isInvisible;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.isInvisible) + (this.overlay.hashCode() * 31);
        }

        public final String toString() {
            return "OverlayToCompose(overlay=" + this.overlay + ", isInvisible=" + this.isInvisible + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SceneToCompose {
        public boolean isInvisible;
        public Scene scene;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SceneToCompose)) {
                return false;
            }
            SceneToCompose sceneToCompose = (SceneToCompose) obj;
            return this.scene.equals(sceneToCompose.scene) && this.isInvisible == sceneToCompose.isInvisible;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.isInvisible) + (this.scene.hashCode() * 31);
        }

        public final String toString() {
            return "SceneToCompose(scene=" + this.scene + ", isInvisible=" + this.isInvisible + ")";
        }
    }

    public static void scenesToCompose$lambda$27$maybeAdd$default(Set set, ListBuilder listBuilder, SceneTransitionLayoutImpl sceneTransitionLayoutImpl, SceneKey sceneKey) {
        if (set.add(sceneKey)) {
            Scene sceneScene$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout = sceneTransitionLayoutImpl.scene$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout(sceneKey);
            SceneToCompose sceneToCompose = new SceneToCompose();
            sceneToCompose.scene = sceneScene$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout;
            sceneToCompose.isInvisible = false;
            VarHandle.storeStoreFence();
            listBuilder.add(sceneToCompose);
        }
    }

    public final void BackHandler(Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-770610215);
        int i2 = i | (composerStartRestartGroup.changed(this) ? 4 : 2);
        int i3 = 1;
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.compose.animation.scene.SceneTransitionLayoutImpl.BackHandler (SceneTransitionLayoutImpl.kt:509)");
            }
            PredictiveBackHandlerKt.PredictiveBackHandler(this, (UserActionResult) ((Map) contentForUserActions$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout().userActions$delegate.getValue()).get(Back.Resolved.INSTANCE), composerStartRestartGroup, i2 & 14);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            SceneTransitionLayoutImpl$$ExternalSyntheticLambda0 sceneTransitionLayoutImpl$$ExternalSyntheticLambda0 = new SceneTransitionLayoutImpl$$ExternalSyntheticLambda0(i3);
            sceneTransitionLayoutImpl$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(sceneTransitionLayoutImpl$$ExternalSyntheticLambda0);
        }
    }

    public final void Content$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout(Modifier modifier, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1154610664);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(this) ? 32 : 16;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.compose.animation.scene.SceneTransitionLayoutImpl.Content (SceneTransitionLayoutImpl.kt:479)");
            }
            Modifier modifierSwipeToScene = SwipeToSceneKt.swipeToScene(SwipeToSceneKt.swipeToScene(NestedScrollModifierKt.nestedScroll(modifier, this.nestedScrollConnection, this.nestedScrollDispatcher), this.horizontalDraggableHandler), this.verticalDraggableHandler);
            TransitionState transitionState = this.state.getTransitionState();
            LayoutElement layoutElement = new LayoutElement();
            layoutElement.layoutImpl = this;
            layoutElement.transitionState = transitionState;
            VarHandle.storeStoreFence();
            Modifier modifierThen = modifierSwipeToScene.then(layoutElement);
            if (this.implicitTestTags) {
                modifierThen = modifierThen.then(TestTagKt.testTag(Modifier.Companion, "SceneTransitionLayoutRootContent"));
            }
            Alignment.Companion.getClass();
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierThen);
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
            Function2 function2M = CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0.m(companion, composerM326constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, composerM326constructorimpl, currentCompositionLocalMap);
            if (composerM326constructorimpl.getInserting() || !Intrinsics.areEqual(composerM326constructorimpl.rememberedValue(), Integer.valueOf(iHashCode))) {
                AnimatedContentKt$$ExternalSyntheticOutline0.m(iHashCode, composerM326constructorimpl, iHashCode, function2M);
            }
            Updater.m327setimpl(composerM326constructorimpl, modifierMaterializeModifier, companion.getSetModifier());
            SceneTransitionLayoutImpl$$ExternalSyntheticLambda5 sceneTransitionLayoutImpl$$ExternalSyntheticLambda5 = new SceneTransitionLayoutImpl$$ExternalSyntheticLambda5();
            sceneTransitionLayoutImpl$$ExternalSyntheticLambda5.f$0 = this;
            VarHandle.storeStoreFence();
            LookaheadScopeKt.LookaheadScope(ComposableLambdaKt.rememberComposableLambda(1261608669, true, sceneTransitionLayoutImpl$$ExternalSyntheticLambda5, composerStartRestartGroup, 54), composerStartRestartGroup, 6);
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            SceneTransitionLayoutImpl$$ExternalSyntheticLambda6 sceneTransitionLayoutImpl$$ExternalSyntheticLambda6 = new SceneTransitionLayoutImpl$$ExternalSyntheticLambda6();
            sceneTransitionLayoutImpl$$ExternalSyntheticLambda6.f$0 = this;
            sceneTransitionLayoutImpl$$ExternalSyntheticLambda6.f$1 = modifier;
            sceneTransitionLayoutImpl$$ExternalSyntheticLambda6.f$2 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(sceneTransitionLayoutImpl$$ExternalSyntheticLambda6);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:93:0x0241  */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void Overlays(androidx.compose.runtime.Composer r29, int r30) {
        /*
            Method dump skipped, instruction units count: 694
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.animation.scene.SceneTransitionLayoutImpl.Overlays(androidx.compose.runtime.Composer, int):void");
    }

    public final void Scenes(Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(407513209);
        int i2 = i | (composerStartRestartGroup.changed(this) ? 4 : 2);
        int i3 = 0;
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.compose.animation.scene.SceneTransitionLayoutImpl.Scenes (SceneTransitionLayoutImpl.kt:515)");
            }
            MutableSceneTransitionLayoutStateImpl mutableSceneTransitionLayoutStateImpl = this.state;
            List currentTransitions = mutableSceneTransitionLayoutStateImpl.getCurrentTransitions();
            ListBuilder listBuilderCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            if (currentTransitions.isEmpty()) {
                scenesToCompose$lambda$27$maybeAdd$default(linkedHashSet, listBuilderCreateListBuilder, this, mutableSceneTransitionLayoutStateImpl.getTransitionState().getCurrentScene());
            } else {
                int size = currentTransitions.size() - 1;
                if (size >= 0) {
                    while (true) {
                        int i4 = size - 1;
                        TransitionState.Transition transition = (TransitionState.Transition) currentTransitions.get(size);
                        if (transition instanceof TransitionState.Transition.ChangeScene) {
                            TransitionState.Transition.ChangeScene changeScene = (TransitionState.Transition.ChangeScene) transition;
                            scenesToCompose$lambda$27$maybeAdd$default(linkedHashSet, listBuilderCreateListBuilder, this, changeScene.toScene);
                            scenesToCompose$lambda$27$maybeAdd$default(linkedHashSet, listBuilderCreateListBuilder, this, changeScene.fromScene);
                        } else {
                            if (!(transition instanceof TransitionState.Transition.ShowOrHideOverlay)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            scenesToCompose$lambda$27$maybeAdd$default(linkedHashSet, listBuilderCreateListBuilder, this, ((TransitionState.Transition.ShowOrHideOverlay) transition).fromOrToScene);
                        }
                        if (i4 < 0) {
                            break;
                        } else {
                            size = i4;
                        }
                    }
                }
                scenesToCompose$lambda$27$maybeAdd$default(linkedHashSet, listBuilderCreateListBuilder, this, ((TransitionState.Transition) CollectionsKt.last(currentTransitions)).getCurrentScene());
            }
            List list = this.scenesToAlwaysCompose;
            if (list != null) {
                ArrayList arrayList = (ArrayList) list;
                int size2 = arrayList.size();
                for (int i5 = 0; i5 < size2; i5++) {
                    SceneKey sceneKey = ((Scene) arrayList.get(i5)).key;
                    if (linkedHashSet.add(sceneKey)) {
                        Scene sceneScene$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout = scene$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout(sceneKey);
                        SceneToCompose sceneToCompose = new SceneToCompose();
                        sceneToCompose.scene = sceneScene$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout;
                        sceneToCompose.isInvisible = true;
                        VarHandle.storeStoreFence();
                        listBuilderCreateListBuilder.add(sceneToCompose);
                    }
                }
            }
            ListBuilder listBuilderBuild = listBuilderCreateListBuilder.build();
            int size3 = listBuilderBuild.getSize();
            for (int i6 = 0; i6 < size3; i6++) {
                SceneToCompose sceneToCompose2 = (SceneToCompose) listBuilderBuild.get(i6);
                Scene scene = sceneToCompose2.scene;
                boolean z = sceneToCompose2.isInvisible;
                composerStartRestartGroup.startMovableGroup(1449736034, scene.key);
                Modifier.Companion companion = Modifier.Companion;
                ContentElement contentElement = new ContentElement(scene.zIndex$delegate.getFloatValue(), z);
                companion.getClass();
                scene.Content(0, composerStartRestartGroup, contentElement, z);
                composerStartRestartGroup.endMovableGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            SceneTransitionLayoutImpl$$ExternalSyntheticLambda0 sceneTransitionLayoutImpl$$ExternalSyntheticLambda0 = new SceneTransitionLayoutImpl$$ExternalSyntheticLambda0(i3);
            sceneTransitionLayoutImpl$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(sceneTransitionLayoutImpl$$ExternalSyntheticLambda0);
        }
    }

    public final Content content$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout(ContentKey contentKey) {
        if (contentKey instanceof SceneKey) {
            return scene$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout((SceneKey) contentKey);
        }
        if (contentKey instanceof OverlayKey) {
            return overlay$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout((OverlayKey) contentKey);
        }
        throw new NoWhenBranchMatchedException();
    }

    public final Content contentForUserActions$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout() {
        MutableSceneTransitionLayoutStateImpl mutableSceneTransitionLayoutStateImpl = this.state;
        Set currentOverlays = mutableSceneTransitionLayoutStateImpl.getTransitionState().getCurrentOverlays();
        if (!currentOverlays.isEmpty()) {
            Iterator it = currentOverlays.iterator();
            while (it.hasNext()) {
                overlay$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout((OverlayKey) it.next());
            }
        }
        return scene$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout(mutableSceneTransitionLayoutStateImpl.getTransitionState().getCurrentScene());
    }

    public final Map getOverlays() {
        SnapshotStateMap snapshotStateMap = this._overlays;
        if (snapshotStateMap != null) {
            return snapshotStateMap;
        }
        SnapshotStateMap snapshotStateMap2 = new SnapshotStateMap();
        this._overlays = snapshotStateMap2;
        return snapshotStateMap2;
    }

    public final Map getSharedValues$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout() {
        if (!this.ancestors.isEmpty()) {
            return ((Ancestor) this.ancestors.get(0)).layoutImpl.getSharedValues$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout();
        }
        Map map = this._sharedValues;
        if (map != null) {
            return map;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this._sharedValues = linkedHashMap;
        return linkedHashMap;
    }

    public final void hideOverlays$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout(UserActionResult.ShowOverlay.HideCurrentOverlays hideCurrentOverlays) {
        CoroutineScope coroutineScope = this.animationScope;
        MutableSceneTransitionLayoutStateImpl mutableSceneTransitionLayoutStateImpl = this.state;
        if (Intrinsics.areEqual(hideCurrentOverlays, UserActionResult.ShowOverlay.HideCurrentOverlays.All.INSTANCE$1)) {
            return;
        }
        if (Intrinsics.areEqual(hideCurrentOverlays, UserActionResult.ShowOverlay.HideCurrentOverlays.All.INSTANCE)) {
            for (OverlayKey overlayKey : new HashSet(mutableSceneTransitionLayoutStateImpl.getCurrentOverlays())) {
                overlayKey.getClass();
                if (((Boolean) mutableSceneTransitionLayoutStateImpl.canHideOverlay.invoke(overlayKey)).booleanValue()) {
                    mutableSceneTransitionLayoutStateImpl.hideOverlay(overlayKey, coroutineScope, null);
                }
            }
            return;
        }
        if (!(hideCurrentOverlays instanceof UserActionResult.ShowOverlay.HideCurrentOverlays.Some)) {
            throw new NoWhenBranchMatchedException();
        }
        for (OverlayKey overlayKey2 : ((UserActionResult.ShowOverlay.HideCurrentOverlays.Some) hideCurrentOverlays).overlays) {
            if (((Boolean) mutableSceneTransitionLayoutStateImpl.canHideOverlay.invoke(overlayKey2)).booleanValue()) {
                mutableSceneTransitionLayoutStateImpl.hideOverlay(overlayKey2, coroutineScope, null);
            }
        }
    }

    public final Overlay overlay$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout(OverlayKey overlayKey) {
        Object obj;
        SceneTransitionLayoutImpl sceneTransitionLayoutImpl;
        List list = this.ancestors;
        int size = list.size();
        int i = 0;
        while (true) {
            obj = null;
            if (i >= size) {
                break;
            }
            obj = list.get(i);
            if (((SnapshotStateMap) ((Ancestor) obj).layoutImpl.getOverlays()).get(overlayKey) != null) {
                break;
            }
            i++;
        }
        Ancestor ancestor = (Ancestor) obj;
        if (ancestor != null && (sceneTransitionLayoutImpl = ancestor.layoutImpl) != null) {
        }
        throw new IllegalStateException(("Overlay " + overlayKey + " is not configured").toString());
    }

    public final Map overlaysOrNullForTest$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout() {
        return this._overlays;
    }

    public final Scene scene$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout(SceneKey sceneKey) {
        Object obj;
        SceneTransitionLayoutImpl sceneTransitionLayoutImpl;
        SnapshotStateMap snapshotStateMap;
        Scene scene = (Scene) this.scenes.get(sceneKey);
        if (scene == null) {
            List list = this.ancestors;
            int size = list.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    obj = null;
                    break;
                }
                obj = list.get(i);
                if (((Ancestor) obj).layoutImpl.scenes.get(sceneKey) != null) {
                    break;
                }
                i++;
            }
            Ancestor ancestor = (Ancestor) obj;
            scene = (ancestor == null || (sceneTransitionLayoutImpl = ancestor.layoutImpl) == null || (snapshotStateMap = sceneTransitionLayoutImpl.scenes) == null) ? null : (Scene) snapshotStateMap.get(sceneKey);
        }
        if (scene != null) {
            return scene;
        }
        throw new IllegalStateException(("Scene " + sceneKey + " is not configured").toString());
    }

    /* JADX INFO: renamed from: setContentsAndLayoutTargetSizeForTest-ozmzZPI$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout, reason: not valid java name */
    public final void m838x98b17969(long j) {
        this.lastSize = j;
        Iterator it = CollectionsKt.plus((Iterable) ((SnapshotStateMap) getOverlays()).values, (Collection) this.scenes.values).iterator();
        while (it.hasNext()) {
            ((Content) it.next()).targetSize$delegate.setValue(IntSize.m760boximpl(j));
        }
    }

    public final void updateContents$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout(Function1 function1, LayoutDirection layoutDirection, OverscrollFactory overscrollFactory) {
        SnapshotStateMap snapshotStateMap = this.scenes;
        Set mutableSet = CollectionsKt.toMutableSet(snapshotStateMap.keys);
        Set linkedHashSet = this._overlays == null ? new LinkedHashSet() : CollectionsKt.toMutableSet(((SnapshotStateMap) getOverlays()).keys);
        long longValue = this.ancestors.isEmpty() ? 0L : content$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout(((Ancestor) CollectionsKt.last(this.ancestors)).inContent).globalZIndex$delegate.getLongValue();
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        SceneTransitionLayoutImpl$updateContents$1 sceneTransitionLayoutImpl$updateContents$1 = new SceneTransitionLayoutImpl$updateContents$1();
        sceneTransitionLayoutImpl$updateContents$1.$overlaysDefined = ref$BooleanRef;
        sceneTransitionLayoutImpl$updateContents$1.$scenesToRemove = mutableSet;
        sceneTransitionLayoutImpl$updateContents$1.this$0 = this;
        sceneTransitionLayoutImpl$updateContents$1.$layoutDirection = layoutDirection;
        sceneTransitionLayoutImpl$updateContents$1.$parentZIndex = longValue;
        sceneTransitionLayoutImpl$updateContents$1.$zIndex = ref$IntRef;
        sceneTransitionLayoutImpl$updateContents$1.$defaultEffectFactory = overscrollFactory;
        sceneTransitionLayoutImpl$updateContents$1.$overlaysToRemove = linkedHashSet;
        VarHandle.storeStoreFence();
        function1.invoke(sceneTransitionLayoutImpl$updateContents$1);
        Iterator it = mutableSet.iterator();
        while (it.hasNext()) {
            snapshotStateMap.remove((SceneKey) it.next());
        }
        Iterator it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            ((SnapshotStateMap) getOverlays()).remove((OverlayKey) it2.next());
        }
    }
}
