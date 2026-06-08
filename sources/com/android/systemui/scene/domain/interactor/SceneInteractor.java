package com.android.systemui.scene.domain.interactor;

import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.TextUndoManager$$ExternalSyntheticOutline0;
import androidx.concurrent.futures.AbstractResolvableFuture$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.flow.FlowExtKt;
import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.ObservableTransitionState;
import com.android.compose.animation.scene.OverlayKey;
import com.android.compose.animation.scene.SceneKey;
import com.android.compose.animation.scene.TransitionKey;
import com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor;
import com.android.systemui.deviceentry.shared.model.DeviceUnlockStatus;
import com.android.systemui.keyguard.domain.interactor.KeyguardEnabledInteractor;
import com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.scene.data.repository.SceneContainerRepository;
import com.android.systemui.scene.domain.resolver.HomeSceneFamilyResolver;
import com.android.systemui.scene.shared.logger.SceneLogger;
import com.android.systemui.scene.shared.logger.SceneLogger$$ExternalSyntheticLambda1;
import com.android.systemui.scene.shared.model.Overlays;
import com.android.systemui.scene.shared.model.SceneDataSource;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractorImpl;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StartedEagerly;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SceneInteractor {
    public final List allContentKeys;
    public final StateFlow currentOverlays;
    public final StateFlow currentScene;
    public final Lazy deviceUnlockedInteractor;
    public final DisabledContentInteractor disabledContentInteractor;
    public final StateFlowImpl isRemoteUserInteractionOngoing;
    public final StateFlowImpl isSceneContainerUserInputOngoing;
    public final StateFlow isTransitionUserInputOngoing;
    public final StateFlow isVisible;
    public final Lazy keyguardEnabledInteractor;
    public final SceneLogger logger;
    public final Set onSceneAboutToChangeListener = new LinkedHashSet();
    public final SceneContainerRepository repository;
    public final Lazy sceneFamilyResolvers;
    public final ShadeModeInteractorImpl shadeModeInteractor;
    public final StateFlow transitionState;
    public final StateFlow transitioningTo;

    public SceneInteractor(CoroutineScope coroutineScope, SceneContainerRepository sceneContainerRepository, SceneLogger sceneLogger, Lazy lazy, Lazy lazy2, Lazy lazy3, DisabledContentInteractor disabledContentInteractor, ShadeModeInteractorImpl shadeModeInteractorImpl) {
        this.repository = sceneContainerRepository;
        this.logger = sceneLogger;
        this.sceneFamilyResolvers = lazy;
        this.deviceUnlockedInteractor = lazy2;
        this.keyguardEnabledInteractor = lazy3;
        this.disabledContentInteractor = disabledContentInteractor;
        this.shadeModeInteractor = shadeModeInteractorImpl;
        this.allContentKeys = sceneContainerRepository.allContentKeys;
        SceneDataSource sceneDataSource = sceneContainerRepository.dataSource;
        StateFlow currentScene = sceneDataSource.getCurrentScene();
        this.currentScene = currentScene;
        StateFlow currentOverlays = sceneDataSource.getCurrentOverlays();
        this.currentOverlays = currentOverlays;
        ReadonlyStateFlow readonlyStateFlow = sceneContainerRepository.transitionState;
        FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 flowKt__TransformKt$onEach$$inlined$unsafeTransform$1OnEach = FlowKt.onEach(readonlyStateFlow, new SceneInteractor$transitionState$1(this, null));
        Object value = readonlyStateFlow.$$delegate_0.getValue();
        StartedEagerly startedEagerly = SharingStarted.Companion.Eagerly;
        StateFlow stateFlowStateInTraced = FlowExtKt.stateInTraced(flowKt__TransformKt$onEach$$inlined$unsafeTransform$1OnEach, "transitionState", coroutineScope, startedEagerly, value);
        this.transitionState = stateFlowStateInTraced;
        SceneInteractor$special$$inlined$map$1 sceneInteractor$special$$inlined$map$1 = new SceneInteractor$special$$inlined$map$1();
        sceneInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = stateFlowStateInTraced;
        VarHandle.storeStoreFence();
        this.transitioningTo = FlowExtKt.stateInTraced(sceneInteractor$special$$inlined$map$1, "transitioningTo", coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), null);
        this.isTransitionUserInputOngoing = FlowExtKt.stateInTraced(FlowKt.transformLatest(stateFlowStateInTraced, new SceneInteractor$special$$inlined$flatMapLatest$1(3, null)), "isTransitionUserInputOngoing", coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), Boolean.FALSE);
        ReadonlyStateFlow readonlyStateFlow2 = sceneContainerRepository.isVisible;
        StateFlowImpl stateFlowImpl = sceneContainerRepository.isRemoteUserInputOngoing;
        StateFlowImpl stateFlowImpl2 = sceneContainerRepository.activeTransitionAnimationCount;
        this.isVisible = FlowExtKt.stateInTraced(FlowKt.combine(readonlyStateFlow2, stateFlowImpl, stateFlowImpl2, new SceneInteractor$isVisible$1(this, null)), "isVisible", coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), Boolean.valueOf(((Boolean) readonlyStateFlow2.$$delegate_0.getValue()).booleanValue() || ((Boolean) stateFlowImpl.getValue()).booleanValue() || ((Number) stateFlowImpl2.getValue()).intValue() > 0));
        this.isRemoteUserInteractionOngoing = stateFlowImpl;
        this.isSceneContainerUserInputOngoing = sceneContainerRepository.isSceneContainerUserInputOngoing;
        FlowExtKt.stateInTraced(FlowKt.flowCombine(currentScene, currentOverlays, new SceneInteractor$topmostContent$1(3, this, SceneInteractor.class, "determineTopmostContent", "determineTopmostContent(Lcom/android/compose/animation/scene/SceneKey;Ljava/util/Set;)Lcom/android/compose/animation/scene/ContentKey;", 4)), "topmostContent", coroutineScope, startedEagerly, determineTopmostContent((SceneKey) currentScene.getValue(), (Set) currentOverlays.getValue()));
    }

    public static void changeScene$default(SceneInteractor sceneInteractor, SceneKey sceneKey, String str, TransitionKey transitionKey, Object obj, boolean z, boolean z2, int i) {
        ReadonlyStateFlow readonlyStateFlow;
        SceneKey sceneKey2;
        if ((i & 4) != 0) {
            transitionKey = null;
        }
        Object obj2 = (i & 8) != 0 ? null : obj;
        if ((i & 16) != 0) {
            z = false;
        }
        if ((i & 32) != 0) {
            z2 = true;
        }
        SceneContainerRepository sceneContainerRepository = sceneInteractor.repository;
        SceneLogger sceneLogger = sceneInteractor.logger;
        SceneKey sceneKey3 = (SceneKey) sceneInteractor.currentScene.getValue();
        HomeSceneFamilyResolver homeSceneFamilyResolver = (HomeSceneFamilyResolver) ((Map) sceneInteractor.sceneFamilyResolvers.get()).get(sceneKey);
        SceneKey sceneKey4 = (homeSceneFamilyResolver == null || (readonlyStateFlow = homeSceneFamilyResolver.resolvedScene) == null || (sceneKey2 = (SceneKey) readonlyStateFlow.$$delegate_0.getValue()) == null) ? sceneKey : sceneKey2;
        if (Intrinsics.areEqual(sceneKey4, sceneKey3) && z) {
            LogBuffer logBuffer = sceneLogger.logBuffer;
            LogMessage logMessageObtain = logBuffer.obtain("SceneFramework", LogLevel.INFO, new SceneLogger$$ExternalSyntheticLambda1(5), null);
            LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
            logMessageImpl.str1 = sceneKey4.debugName;
            logMessageImpl.str2 = obj2 != null ? obj2.toString() : null;
            logBuffer.commit(logMessageObtain);
            Iterator it = sceneInteractor.onSceneAboutToChangeListener.iterator();
            while (it.hasNext()) {
                ((LockscreenSceneTransitionInteractor) it.next()).onSceneAboutToChange(sceneKey4, obj2);
            }
            sceneContainerRepository.freezeAndAnimateToCurrentState();
        }
        if (z2) {
            for (OverlayKey overlayKey : (Iterable) sceneInteractor.currentOverlays.getValue()) {
                String str2 = "Hiding overlay " + overlayKey.debugName + " due to scene change request";
                sceneInteractor.getClass();
                if (validateOverlayChange$default(sceneInteractor, overlayKey, null, str2, 2)) {
                    SceneLogger.logOverlayChangeRequested$default(sceneInteractor.logger, overlayKey, null, str2, 2);
                    sceneInteractor.repository.hideOverlay(overlayKey, null);
                }
            }
        }
        if (sceneInteractor.validateSceneChange(sceneKey3, sceneKey4, str)) {
            Iterator it2 = sceneInteractor.onSceneAboutToChangeListener.iterator();
            while (it2.hasNext()) {
                ((LockscreenSceneTransitionInteractor) it2.next()).onSceneAboutToChange(sceneKey4, obj2);
            }
            sceneLogger.logSceneChanged(sceneKey3, sceneKey4, obj2, str, false);
            sceneContainerRepository.changeScene(sceneKey4, transitionKey);
        }
    }

    public static boolean validateOverlayChange$default(SceneInteractor sceneInteractor, OverlayKey overlayKey, OverlayKey overlayKey2, String str, int i) {
        if ((i & 1) != 0) {
            overlayKey = null;
        }
        if ((i & 2) != 0) {
            overlayKey2 = null;
        }
        StateFlow stateFlow = sceneInteractor.currentOverlays;
        SceneLogger sceneLogger = sceneInteractor.logger;
        if (overlayKey == null && overlayKey2 == null) {
            throw new IllegalStateException(("No overlay key provided for requested change. Current transition state is " + sceneInteractor.transitionState.getValue() + ". Logging reason for overlay change was: " + str).toString());
        }
        if (!sceneInteractor.shadeModeInteractor.isDualShade() && (Intrinsics.areEqual(overlayKey2, Overlays.NotificationsShade) || Intrinsics.areEqual(overlayKey2, Overlays.QuickSettingsShade))) {
            throw new IllegalStateException(ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Can't show overlay ", overlayKey2 != null ? overlayKey2.debugName : null, " when dual shade is off!").toString());
        }
        if (overlayKey2 != null && DisabledContentInteractor.isDisabled$default(sceneInteractor.disabledContentInteractor, overlayKey2)) {
            sceneLogger.logSceneChangeRejection(overlayKey, overlayKey2, str, TextUndoManager$$ExternalSyntheticOutline0.m(overlayKey2.debugName, " is currently disabled"));
            return false;
        }
        if (overlayKey2 != null && overlayKey != null && overlayKey2.equals(overlayKey)) {
            sceneLogger.logSceneChangeRejection(overlayKey, overlayKey2, str, AbstractResolvableFuture$$ExternalSyntheticOutline0.m(overlayKey.debugName, " is the same as ", overlayKey2.debugName));
            return false;
        }
        if (overlayKey2 != null && !sceneInteractor.repository.allContentKeys.contains(overlayKey2)) {
            sceneLogger.logSceneChangeRejection(overlayKey, overlayKey2, str, TextUndoManager$$ExternalSyntheticOutline0.m(overlayKey2.debugName, " is not in allContentKeys"));
            return false;
        }
        if (overlayKey != null && !((Set) stateFlow.getValue()).contains(overlayKey)) {
            sceneLogger.logSceneChangeRejection(overlayKey, overlayKey2, str, TextUndoManager$$ExternalSyntheticOutline0.m(overlayKey.debugName, " is not a current overlay"));
            return false;
        }
        if (overlayKey2 != null && ((Set) stateFlow.getValue()).contains(overlayKey2)) {
            sceneLogger.logSceneChangeRejection(overlayKey, overlayKey2, str, TextUndoManager$$ExternalSyntheticOutline0.m(overlayKey2.debugName, " is already a current overlay"));
            return false;
        }
        if (!Intrinsics.areEqual(overlayKey2, Overlays.Bouncer) || !Intrinsics.areEqual(sceneInteractor.currentScene.getValue(), Scenes.Gone)) {
            return true;
        }
        sceneLogger.logSceneChangeRejection(overlayKey, overlayKey2, str, "Cannot show Bouncer over Gone scene");
        return false;
    }

    public final ContentKey determineTopmostContent(SceneKey sceneKey, Set set) {
        Object objPrevious;
        if (set.isEmpty()) {
            return sceneKey;
        }
        List list = this.allContentKeys;
        ListIterator listIterator = list.listIterator(list.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
            if (set.contains((ContentKey) objPrevious)) {
                break;
            }
        }
        if (objPrevious != null) {
            return (ContentKey) objPrevious;
        }
        throw new IllegalStateException(("Could not find unknown content " + set + " in allContentKeys " + this.allContentKeys).toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void snapToScene(com.android.compose.animation.scene.SceneKey r9, java.lang.String r10, boolean r11) {
        /*
            r8 = this;
            kotlinx.coroutines.flow.StateFlow r0 = r8.currentScene
            java.lang.Object r0 = r0.getValue()
            r2 = r0
            com.android.compose.animation.scene.SceneKey r2 = (com.android.compose.animation.scene.SceneKey) r2
            dagger.Lazy r0 = r8.sceneFamilyResolvers
            java.lang.Object r0 = r0.get()
            java.util.Map r0 = (java.util.Map) r0
            java.lang.Object r0 = r0.get(r9)
            com.android.systemui.scene.domain.resolver.HomeSceneFamilyResolver r0 = (com.android.systemui.scene.domain.resolver.HomeSceneFamilyResolver) r0
            if (r0 == 0) goto L31
            java.util.Set r1 = com.android.systemui.scene.domain.resolver.HomeSceneFamilyResolver.homeScenes
            boolean r1 = r1.contains(r2)
            if (r1 == 0) goto L22
            goto L43
        L22:
            kotlinx.coroutines.flow.ReadonlyStateFlow r0 = r0.resolvedScene
            kotlinx.coroutines.flow.StateFlow r0 = r0.$$delegate_0
            java.lang.Object r0 = r0.getValue()
            com.android.compose.animation.scene.SceneKey r0 = (com.android.compose.animation.scene.SceneKey) r0
            if (r0 != 0) goto L2f
            goto L31
        L2f:
            r3 = r0
            goto L32
        L31:
            r3 = r9
        L32:
            boolean r9 = r8.validateSceneChange(r2, r3, r10)
            com.android.systemui.scene.data.repository.SceneContainerRepository r0 = r8.repository
            r7 = 0
            if (r9 != 0) goto L44
            if (r11 == 0) goto L43
            kotlin.collections.EmptySet r8 = kotlin.collections.EmptySet.INSTANCE
            r9 = 1
            com.android.systemui.scene.shared.model.SceneDataSource.instantlyTransitionTo$default(r0, r7, r8, r9)
        L43:
            return
        L44:
            r4 = 0
            r6 = 1
            com.android.systemui.scene.shared.logger.SceneLogger r1 = r8.logger
            r5 = r10
            r1.logSceneChanged(r2, r3, r4, r5, r6)
            kotlin.collections.EmptySet r8 = kotlin.collections.EmptySet.INSTANCE
            if (r11 == 0) goto L51
            r7 = r8
        L51:
            r0.instantlyTransitionTo(r3, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.scene.domain.interactor.SceneInteractor.snapToScene(com.android.compose.animation.scene.SceneKey, java.lang.String, boolean):void");
    }

    public final boolean validateSceneChange(SceneKey sceneKey, SceneKey sceneKey2, String str) {
        ShadeModeInteractorImpl shadeModeInteractorImpl = this.shadeModeInteractor;
        if (shadeModeInteractorImpl.isDualShade() && (Intrinsics.areEqual(sceneKey2, Scenes.Shade) || Intrinsics.areEqual(sceneKey2, Scenes.QuickSettings))) {
            throw new IllegalStateException(ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Can't change scene to ", sceneKey2.debugName, " when dual shade is on!").toString());
        }
        if (shadeModeInteractorImpl.isSplitShade() && Intrinsics.areEqual(sceneKey2, Scenes.QuickSettings)) {
            throw new IllegalStateException(ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Can't change scene to ", sceneKey2.debugName, " in split shade mode!").toString());
        }
        boolean zAreEqual = Intrinsics.areEqual(sceneKey, sceneKey2);
        SceneLogger sceneLogger = this.logger;
        if (zAreEqual) {
            sceneLogger.logSceneChangeRejection(sceneKey, sceneKey2, str, AbstractResolvableFuture$$ExternalSyntheticOutline0.m(sceneKey.debugName, " is the same as ", sceneKey2.debugName));
            return false;
        }
        if (!this.repository.allContentKeys.contains(sceneKey2)) {
            sceneLogger.logSceneChangeRejection(sceneKey, sceneKey2, str, TextUndoManager$$ExternalSyntheticOutline0.m(sceneKey2.debugName, " isn't present in allContentKeys"));
            return false;
        }
        if (DisabledContentInteractor.isDisabled$default(this.disabledContentInteractor, sceneKey2)) {
            sceneLogger.logSceneChangeRejection(sceneKey, sceneKey2, str, TextUndoManager$$ExternalSyntheticOutline0.m(sceneKey2.debugName, " is currently disabled"));
            return false;
        }
        StateFlow stateFlow = this.transitionState;
        Object value = stateFlow.getValue();
        ObservableTransitionState.Transition transition = value instanceof ObservableTransitionState.Transition ? (ObservableTransitionState.Transition) value : null;
        ContentKey contentKey = transition != null ? transition.fromContent : null;
        SceneKey sceneKey3 = Scenes.Gone;
        boolean zAreEqual2 = Intrinsics.areEqual(contentKey, sceneKey3);
        if (!Intrinsics.areEqual(sceneKey2, sceneKey3) || zAreEqual2 || ((DeviceUnlockStatus) ((DeviceUnlockedInteractor) this.deviceUnlockedInteractor.get()).deviceUnlockStatus.$$delegate_0.getValue()).isUnlocked || !((Boolean) ((KeyguardEnabledInteractor) this.keyguardEnabledInteractor.get()).isKeyguardEnabled.$$delegate_0.getValue()).booleanValue()) {
            return true;
        }
        throw new IllegalStateException(("Cannot change to the Gone scene while the device is locked and not currently transitioning from Gone. Current transition state is " + stateFlow.getValue() + ". Logging reason for scene change was: " + str).toString());
    }
}
