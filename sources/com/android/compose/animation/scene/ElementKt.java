package com.android.compose.animation.scene;

import androidx.compose.runtime.snapshots.SnapshotStateMap;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.platform.TestTagKt;
import com.android.compose.animation.scene.Element;
import com.android.compose.animation.scene.content.Content;
import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.compose.animation.scene.transformation.SharedElementTransformation;
import com.android.compose.animation.scene.transformation.TransformationWithRange;
import com.android.compose.ui.graphics.ContainerState;
import com.android.compose.ui.graphics.DrawInContainerKt;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ElementKt {
    public static final ContentKey access$getTransformationContentKey(boolean z, ContentKey contentKey, SceneTransitionLayoutImpl sceneTransitionLayoutImpl, TransitionState.Transition transition, Element element) {
        if (z) {
            return contentKey;
        }
        if (!isAncestorTransition(sceneTransitionLayoutImpl, transition)) {
            return element.stateByContent.get(transition.fromContent) != null ? transition.fromContent : transition.toContent;
        }
        SnapshotStateMap snapshotStateMap = element.stateByContent;
        ElementKey elementKey = element.key;
        ContentKey contentKey2 = transition.fromContent;
        ContentKey contentKey3 = transition.toContent;
        if (snapshotStateMap.get(contentKey2) != null && transition.transformationSpec.transformations$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout(elementKey, contentKey2) != null) {
            return contentKey2;
        }
        if (element.stateByContent.get(contentKey3) != null && transition.transformationSpec.transformations$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout(elementKey, contentKey3) != null) {
            return contentKey3;
        }
        throw new IllegalStateException("Ancestor transition " + transition + " is active but no transformation for element " + elementKey + " spec was found. The ancestor transition should have only been selected when a transformation for that element and content was defined.");
    }

    public static final boolean access$hasTransformationForElement(TransitionState transitionState, ElementKey elementKey) {
        if (!(transitionState instanceof TransitionState.Transition)) {
            return false;
        }
        TransitionState.Transition transition = (TransitionState.Transition) transitionState;
        return (transition.transformationSpec.transformations$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout(elementKey, transition.fromContent) == null && transition.transformationSpec.transformations$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout(elementKey, transition.toContent) == null) ? false : true;
    }

    public static final boolean access$isEnteringAncestorTransition(SceneTransitionLayoutImpl sceneTransitionLayoutImpl, TransitionState.Transition transition) {
        List list = sceneTransitionLayoutImpl.ancestors;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (Intrinsics.areEqual(((Ancestor) list.get(i)).inContent, transition.toContent)) {
                return true;
            }
        }
        return false;
    }

    public static final Modifier element(Modifier modifier, SceneTransitionLayoutImpl sceneTransitionLayoutImpl, Content content, ElementKey elementKey) {
        ListBuilder allNestedTransitionStates = getAllNestedTransitionStates(sceneTransitionLayoutImpl);
        ElementModifier elementModifier = new ElementModifier();
        elementModifier.layoutImpl = sceneTransitionLayoutImpl;
        elementModifier.currentTransitionStates = allNestedTransitionStates;
        elementModifier.content = content;
        elementModifier.key = elementKey;
        VarHandle.storeStoreFence();
        Modifier modifierThen = modifier.then(elementModifier);
        if (sceneTransitionLayoutImpl.state.isElevationPossible$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout(elementKey, content.getKey())) {
            Modifier.Companion companion = Modifier.Companion;
            ContainerState containerState = content.containerState;
            ElementKt$$ExternalSyntheticLambda0 elementKt$$ExternalSyntheticLambda0 = new ElementKt$$ExternalSyntheticLambda0();
            elementKt$$ExternalSyntheticLambda0.f$0 = sceneTransitionLayoutImpl;
            elementKt$$ExternalSyntheticLambda0.f$1 = elementKey;
            elementKt$$ExternalSyntheticLambda0.f$2 = allNestedTransitionStates;
            elementKt$$ExternalSyntheticLambda0.f$3 = content;
            VarHandle.storeStoreFence();
            modifierThen = modifierThen.then(DrawInContainerKt.drawInContainer$default(companion, containerState, elementKt$$ExternalSyntheticLambda0));
        }
        return sceneTransitionLayoutImpl.implicitTestTags ? modifierThen.then(TestTagKt.testTag(Modifier.Companion, elementKey.testTag)) : modifierThen;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0093, code lost:
    
        r6 = 0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v12, types: [com.android.compose.animation.scene.content.state.TransitionState] */
    /* JADX WARN: Type inference failed for: r12v18, types: [com.android.compose.animation.scene.content.state.TransitionState$Transition] */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [com.android.compose.animation.scene.content.state.TransitionState] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v9, types: [com.android.compose.animation.scene.content.state.TransitionState] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final com.android.compose.animation.scene.content.state.TransitionState elementState(com.android.compose.animation.scene.SceneTransitionLayoutImpl r10, com.android.compose.animation.scene.Element r11, kotlin.collections.builders.ListBuilder r12) {
        /*
            Method dump skipped, instruction units count: 293
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.animation.scene.ElementKt.elementState(com.android.compose.animation.scene.SceneTransitionLayoutImpl, com.android.compose.animation.scene.Element, kotlin.collections.builders.ListBuilder):com.android.compose.animation.scene.content.state.TransitionState");
    }

    public static final ListBuilder getAllNestedTransitionStates(SceneTransitionLayoutImpl sceneTransitionLayoutImpl) {
        ListBuilder listBuilderCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
        List list = sceneTransitionLayoutImpl.ancestors;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            listBuilderCreateListBuilder.add(((Ancestor) list.get(i)).layoutImpl.state.getTransitionStates$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout());
        }
        listBuilderCreateListBuilder.add(sceneTransitionLayoutImpl.state.getTransitionStates$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout());
        return listBuilderCreateListBuilder.build();
    }

    public static final long getDrawScale$specifiedOrCenter(long j, LayoutNodeDrawScope layoutNodeDrawScope) {
        Offset offsetM379boximpl = Offset.m379boximpl(j);
        if ((j & 9223372034707292159L) == 9205357640488583168L) {
            offsetM379boximpl = null;
        }
        return offsetM379boximpl != null ? offsetM379boximpl.packedValue : layoutNodeDrawScope.canvasDrawScope.mo503getCenterF1C5BW0();
    }

    public static final float interruptedAlpha(SceneTransitionLayoutImpl sceneTransitionLayoutImpl, Element element, TransitionState.Transition transition, Element.State state, float f) {
        int i = Element.$r8$clinit;
        Float fValueOf = Float.valueOf(Float.MAX_VALUE);
        Float fValueOf2 = Float.valueOf(0.0f);
        float f2 = state.alphaBeforeInterruption;
        if (!Float.valueOf(f2).equals(fValueOf)) {
            float f3 = f2 - f;
            state.alphaInterruptionDelta = f3;
            if (transition != null) {
                ContentKey contentKey = transition.fromContent;
                if (Intrinsics.areEqual(CollectionsKt.last(state.contents), contentKey)) {
                    contentKey = transition.toContent;
                }
                Element.State state2 = (Element.State) element.stateByContent.get(contentKey);
                if (state2 != null && SharedElementKt.isSharedElementEnabled(element.key, transition)) {
                    state2.alphaInterruptionDelta = f3;
                }
            }
            state.alphaBeforeInterruption = Float.MAX_VALUE;
        }
        float f4 = state.alphaInterruptionDelta;
        if (!Float.valueOf(f4).equals(fValueOf2) && transition != null) {
            float fInterruptionProgress$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout = transition.interruptionProgress$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout(sceneTransitionLayoutImpl);
            if (fInterruptionProgress$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout != 0.0f) {
                return (f4 * fInterruptionProgress$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout) + f;
            }
        }
        return f;
    }

    public static final boolean isAncestorTransition(SceneTransitionLayoutImpl sceneTransitionLayoutImpl, TransitionState.Transition transition) {
        List list = sceneTransitionLayoutImpl.ancestors;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Ancestor ancestor = (Ancestor) list.get(i);
            if (Intrinsics.areEqual(ancestor.inContent, transition.fromContent) || Intrinsics.areEqual(ancestor.inContent, transition.toContent)) {
                return true;
            }
        }
        return false;
    }

    public static final void prepareInterruption$cleanInterruptionValues(SceneTransitionLayoutImpl sceneTransitionLayoutImpl, Element element, TransitionState.Transition transition, Element.State state) {
        state.sizeInterruptionDelta = 0L;
        state.offsetInterruptionDelta = 0L;
        state.alphaInterruptionDelta = 0.0f;
        state.scaleInterruptionDelta = Scale.Zero;
        if (shouldPlaceElement(sceneTransitionLayoutImpl, (ContentKey) CollectionsKt.last(state.contents), element, transition)) {
            return;
        }
        state.offsetBeforeInterruption = 9205357640488583168L;
        int i = Element.$r8$clinit;
        state.alphaBeforeInterruption = Float.MAX_VALUE;
        state.scaleBeforeInterruption = Scale.Unspecified;
    }

    public static final Element.State prepareInterruption$updateStateInContent(SnapshotStateMap snapshotStateMap, ContentKey contentKey) {
        Element.State state = (Element.State) snapshotStateMap.get(contentKey);
        if (state == null) {
            return null;
        }
        state.sizeBeforeInterruption = state.lastSize;
        float f = state.lastAlpha;
        if (f > 0.0f) {
            state.offsetBeforeInterruption = state.lastOffset;
            state.scaleBeforeInterruption = state.lastScale;
            state.alphaBeforeInterruption = f;
            return state;
        }
        state.offsetBeforeInterruption = 9205357640488583168L;
        state.scaleBeforeInterruption = Scale.Unspecified;
        int i = Element.$r8$clinit;
        state.alphaBeforeInterruption = Float.MAX_VALUE;
        return state;
    }

    public static final Element.State reconcileStates(Element element, TransitionState.Transition transition, Element.State state) {
        Element.State state2 = (Element.State) element.stateByContent.get(transition.fromContent);
        Element.State state3 = (Element.State) element.stateByContent.get(transition.toContent);
        if (state2 == null || state3 == null) {
            if (state2 == null) {
                state2 = state3;
            }
            if (state2 == null) {
                return null;
            }
            if (state != null && Offset.m381equalsimpl0(state2.offsetBeforeInterruption, 9205357640488583168L)) {
                updateValuesBeforeInterruption(state2, state);
            }
            if (Offset.m381equalsimpl0(state2.offsetBeforeInterruption, 9205357640488583168L)) {
                return null;
            }
            return state2;
        }
        if (!SharedElementKt.isSharedElementEnabled(element.key, transition)) {
            return null;
        }
        if (!Offset.m381equalsimpl0(state2.offsetBeforeInterruption, 9205357640488583168L) && Offset.m381equalsimpl0(state3.offsetBeforeInterruption, 9205357640488583168L)) {
            updateValuesBeforeInterruption(state3, state2);
            return state2;
        }
        if (Offset.m381equalsimpl0(state3.offsetBeforeInterruption, 9205357640488583168L) || !Offset.m381equalsimpl0(state2.offsetBeforeInterruption, 9205357640488583168L)) {
            return null;
        }
        updateValuesBeforeInterruption(state2, state3);
        return state3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v2 */
    public static final boolean shouldPlaceElement(SceneTransitionLayoutImpl sceneTransitionLayoutImpl, ContentKey contentKey, Element element, TransitionState transitionState) {
        ElementKey elementKey = element.key;
        SnapshotStateMap snapshotStateMap = element.stateByContent;
        if (!elementKey.placeAllCopies) {
            if (transitionState instanceof TransitionState.Idle) {
                TransitionState.Idle idle = (TransitionState.Idle) transitionState;
                Object obj = idle.currentScene;
                Set<OverlayKey> set = idle.currentOverlays;
                if (!set.isEmpty()) {
                    OverlayKey overlayKey = null;
                    for (OverlayKey overlayKey2 : set) {
                        if (snapshotStateMap.containsKey(overlayKey2) && (overlayKey == null || sceneTransitionLayoutImpl.overlay$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout(overlayKey2).zIndex$delegate.getFloatValue() > sceneTransitionLayoutImpl.overlay$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout(overlayKey).zIndex$delegate.getFloatValue())) {
                            overlayKey = overlayKey2;
                        }
                    }
                    if (overlayKey != null) {
                        obj = overlayKey;
                    }
                }
                return Intrinsics.areEqual(contentKey, obj);
            }
            if (!(transitionState instanceof TransitionState.Transition)) {
                throw new NoWhenBranchMatchedException();
            }
            TransitionState.Transition transition = (TransitionState.Transition) transitionState;
            ContentKey contentKey2 = transition.toContent;
            ContentKey contentKey3 = transition.fromContent;
            if (!Intrinsics.areEqual(contentKey, contentKey3) && !Intrinsics.areEqual(contentKey, contentKey2)) {
                List list = sceneTransitionLayoutImpl.ancestors;
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    Ancestor ancestor = (Ancestor) list.get(i);
                    if (!Intrinsics.areEqual(ancestor.inContent, contentKey3) && !Intrinsics.areEqual(ancestor.inContent, contentKey2)) {
                    }
                }
                return false;
            }
            ?? ContainsKey = snapshotStateMap.containsKey(contentKey3);
            ?? r3 = ContainsKey;
            if (snapshotStateMap.containsKey(contentKey2)) {
                r3 = ContainsKey + 1;
            }
            if (r3 > 1) {
                TransformationWithRange transformationWithRangeSharedElementTransformation = SharedElementKt.sharedElementTransformation(elementKey, transition);
                if (!((transformationWithRangeSharedElementTransformation == null || ((SharedElementTransformation) transformationWithRangeSharedElementTransformation.transformation).enabled) ? false : true)) {
                    ContentKey contentKeyContentDuringTransition = elementKey.getContentPicker().contentDuringTransition(transition, sceneTransitionLayoutImpl.content$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout(contentKey3).globalZIndex$delegate.getLongValue(), sceneTransitionLayoutImpl.content$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout(contentKey2).globalZIndex$delegate.getLongValue());
                    if (!Intrinsics.areEqual(contentKeyContentDuringTransition, contentKey)) {
                        List list2 = sceneTransitionLayoutImpl.ancestors;
                        int size2 = list2.size();
                        for (int i2 = 0; i2 < size2; i2++) {
                            if (!Intrinsics.areEqual(((Ancestor) list2.get(i2)).inContent, contentKeyContentDuringTransition)) {
                            }
                        }
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public static final long size(Placeable placeable) {
        return (((long) placeable.width) << 32) | (((long) placeable.height) & 4294967295L);
    }

    public static final void updateValuesBeforeInterruption(Element.State state, Element.State state2) {
        state.offsetBeforeInterruption = state2.offsetBeforeInterruption;
        state.sizeBeforeInterruption = state2.sizeBeforeInterruption;
        state.scaleBeforeInterruption = state2.scaleBeforeInterruption;
        state.alphaBeforeInterruption = state2.alphaBeforeInterruption;
        state.offsetInterruptionDelta = 0L;
        state.sizeInterruptionDelta = 0L;
        state.scaleInterruptionDelta = Scale.Zero;
        state.alphaInterruptionDelta = 0.0f;
    }
}
