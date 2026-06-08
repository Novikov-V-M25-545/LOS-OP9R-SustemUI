package com.android.compose.animation.scene;

import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.layout.ApproachLayoutModifierNode;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LookaheadCapablePlacementScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.DrawModifierNode;
import androidx.compose.ui.node.TraversableNode;
import androidx.compose.ui.unit.IntSize;
import com.android.compose.animation.scene.Element;
import com.android.compose.animation.scene.content.Content;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ElementNode extends Modifier.Node implements DrawModifierNode, ApproachLayoutModifierNode, TraversableNode {
    public static final Companion Companion = null;
    public static final Object ElementTraverseKey = new Object();
    public Element _element;
    public Content content;
    public ListBuilder currentTransitionStates;
    public ElementKey key;
    public SceneTransitionLayoutImpl layoutImpl;
    public Object traverseKey;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
        public static final void access$maybePruneMaps(SceneTransitionLayoutImpl sceneTransitionLayoutImpl, Element element, Element.State state) {
            ListBuilder listBuilder = state.contents;
            int size = listBuilder.getSize();
            for (int i = 0; i < size; i++) {
                ContentKey contentKey = (ContentKey) listBuilder.get(i);
                if (state.nodes.isEmpty()) {
                    SnapshotStateMap snapshotStateMap = element.stateByContent;
                    ElementKey elementKey = element.key;
                    if (Intrinsics.areEqual(snapshotStateMap.get(contentKey), state)) {
                        snapshotStateMap.remove(contentKey);
                        if (snapshotStateMap.isEmpty() && Intrinsics.areEqual(sceneTransitionLayoutImpl.elements.get(elementKey), element)) {
                            sceneTransitionLayoutImpl.elements.remove(elementKey);
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:114:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x024f  */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v3, types: [androidx.compose.ui.unit.IntSize, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r4v8, types: [com.android.compose.animation.scene.transformation.InterpolatedPropertyTransformation] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v47 */
    /* JADX WARN: Type inference failed for: r5v48 */
    /* JADX WARN: Type inference failed for: r5v49 */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v52 */
    /* JADX WARN: Type inference failed for: r5v53 */
    /* JADX WARN: Type inference failed for: r5v54 */
    /* JADX WARN: Type inference failed for: r5v55 */
    /* JADX WARN: Type inference failed for: r7v2, types: [com.android.compose.animation.scene.transformation.InterpolatedPropertyTransformation] */
    /* JADX WARN: Type inference failed for: r8v14, types: [com.android.compose.animation.scene.content.state.TransitionState] */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v21, types: [com.android.compose.animation.scene.content.state.TransitionState$Transition] */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v7, types: [com.android.compose.animation.scene.transformation.InterpolatedPropertyTransformation] */
    @Override // androidx.compose.ui.layout.ApproachLayoutModifierNode
    /* JADX INFO: renamed from: approachMeasure-3p2s80s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final androidx.compose.ui.layout.MeasureResult mo545approachMeasure3p2s80s(androidx.compose.ui.layout.ApproachMeasureScope r28, androidx.compose.ui.layout.Measurable r29, long r30) {
        /*
            Method dump skipped, instruction units count: 1333
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.animation.scene.ElementNode.mo545approachMeasure3p2s80s(androidx.compose.ui.layout.ApproachMeasureScope, androidx.compose.ui.layout.Measurable, long):androidx.compose.ui.layout.MeasureResult");
    }

    public final void assignState(ContentKey contentKey, ContentKey contentKey2) {
        Element element = this._element;
        element.getClass();
        Element.State state = (Element.State) element.stateByContent.get(contentKey2);
        if (state != null) {
            Element element2 = this._element;
            element2.getClass();
            element2.stateByContent.put(contentKey, state);
        } else {
            Element element3 = this._element;
            element3.getClass();
            element3.stateByContent.remove(contentKey);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0031  */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v38 */
    /* JADX WARN: Type inference failed for: r0v44 */
    /* JADX WARN: Type inference failed for: r0v45 */
    /* JADX WARN: Type inference failed for: r0v48 */
    /* JADX WARN: Type inference failed for: r0v49, types: [com.android.compose.animation.scene.Scale] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v67 */
    /* JADX WARN: Type inference failed for: r0v77 */
    /* JADX WARN: Type inference failed for: r0v78 */
    /* JADX WARN: Type inference failed for: r0v79 */
    /* JADX WARN: Type inference failed for: r0v80 */
    /* JADX WARN: Type inference failed for: r0v81 */
    /* JADX WARN: Type inference failed for: r0v82 */
    /* JADX WARN: Type inference failed for: r0v83 */
    /* JADX WARN: Type inference failed for: r11v0, types: [com.android.compose.animation.scene.Scale, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v1, types: [com.android.compose.animation.scene.Scale, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v19, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v41 */
    /* JADX WARN: Type inference failed for: r6v12, types: [com.android.compose.animation.scene.transformation.InterpolatedPropertyTransformation] */
    /* JADX WARN: Type inference failed for: r7v10, types: [com.android.compose.animation.scene.transformation.InterpolatedPropertyTransformation] */
    /* JADX WARN: Type inference failed for: r7v6, types: [com.android.compose.animation.scene.transformation.InterpolatedPropertyTransformation] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.compose.ui.node.DrawModifierNode
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void draw(androidx.compose.ui.graphics.drawscope.ContentDrawScope r24) {
        /*
            Method dump skipped, instruction units count: 936
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.animation.scene.ElementNode.draw(androidx.compose.ui.graphics.drawscope.ContentDrawScope):void");
    }

    public final Element.State getStateInContent() {
        Element element = this._element;
        element.getClass();
        return (Element.State) MapsKt.getValue(element.stateByContent, this.content.getKey());
    }

    @Override // androidx.compose.ui.node.TraversableNode
    public final Object getTraverseKey() {
        return ElementTraverseKey;
    }

    public final boolean isAnyStateTransitioning() {
        SceneTransitionLayoutImpl sceneTransitionLayoutImpl = this.layoutImpl;
        if (SceneTransitionLayoutState.isTransitioning$default(sceneTransitionLayoutImpl.state, null, 3)) {
            return true;
        }
        List list = sceneTransitionLayoutImpl.ancestors;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (SceneTransitionLayoutState.isTransitioning$default(((Ancestor) list.get(i)).layoutImpl.state, null, 3)) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.compose.ui.layout.ApproachLayoutModifierNode
    /* JADX INFO: renamed from: isMeasurementApproachInProgress-ozmzZPI */
    public final boolean mo546isMeasurementApproachInProgressozmzZPI(long j) {
        return isAnyStateTransitioning();
    }

    @Override // androidx.compose.ui.layout.ApproachLayoutModifierNode
    public final boolean isPlacementApproachInProgress(LookaheadCapablePlacementScope lookaheadCapablePlacementScope, LayoutCoordinates layoutCoordinates) {
        return isAnyStateTransitioning();
    }

    @Override // androidx.compose.ui.layout.ApproachLayoutModifierNode, androidx.compose.ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo7measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        if (!measureScope.isLookingAhead()) {
            throw new IllegalStateException("Check failed.");
        }
        Placeable placeableMo549measureBRTryo0 = measurable.mo549measureBRTryo0(j);
        getStateInContent().targetSize$delegate.setValue(IntSize.m760boximpl(ElementKt.size(placeableMo549measureBRTryo0)));
        int i = placeableMo549measureBRTryo0.width;
        int i2 = placeableMo549measureBRTryo0.height;
        ElementNode$$ExternalSyntheticLambda1 elementNode$$ExternalSyntheticLambda1 = new ElementNode$$ExternalSyntheticLambda1(1);
        elementNode$$ExternalSyntheticLambda1.f$0 = placeableMo549measureBRTryo0;
        elementNode$$ExternalSyntheticLambda1.f$1 = this;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, i, i2, null, elementNode$$ExternalSyntheticLambda1, 4, null);
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onAttach() {
        updateElementAndContentValues();
        getStateInContent().nodes.add(this);
        BuildersKt.launch$default(getCoroutineScope(), null, null, new ElementNode$addNodeToContentState$1(this, null), 3);
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onDetach() {
        getStateInContent().nodes.remove(this);
        SceneTransitionLayoutImpl sceneTransitionLayoutImpl = this.layoutImpl;
        Element element = this._element;
        element.getClass();
        Companion.access$maybePruneMaps(sceneTransitionLayoutImpl, element, getStateInContent());
        this._element = null;
    }

    public final void updateElementAndContentValues() {
        Content content = this.content;
        SceneTransitionLayoutImpl sceneTransitionLayoutImpl = this.layoutImpl;
        Element element = (Element) sceneTransitionLayoutImpl.elements.get(this.key);
        if (element == null) {
            ElementKey elementKey = this.key;
            element = new Element();
            element.key = elementKey;
            element.stateByContent = new SnapshotStateMap();
            VarHandle.storeStoreFence();
            sceneTransitionLayoutImpl.elements.put(this.key, element);
        }
        SnapshotStateMap snapshotStateMap = element.stateByContent;
        this._element = element;
        if (snapshotStateMap.containsKey(content.getKey())) {
            return;
        }
        ListBuilder listBuilderCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
        List list = sceneTransitionLayoutImpl.ancestors;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            listBuilderCreateListBuilder.add(((Ancestor) list.get(i)).inContent);
        }
        listBuilderCreateListBuilder.add(content.getKey());
        ListBuilder listBuilderBuild = listBuilderCreateListBuilder.build();
        Element.State state = new Element.State();
        state.contents = listBuilderBuild;
        long j = Element.SizeUnspecified;
        state.targetSize$delegate = SnapshotStateKt.mutableStateOf$default(IntSize.m760boximpl(j));
        state.targetOffset$delegate = SnapshotStateKt.mutableStateOf$default(Offset.m379boximpl(9205357640488583168L));
        state.lastOffset = 9205357640488583168L;
        state.lastSize = j;
        Scale scale = Scale.Unspecified;
        state.lastScale = scale;
        state.lastAlpha = Float.MAX_VALUE;
        state.offsetBeforeInterruption = 9205357640488583168L;
        state.sizeBeforeInterruption = j;
        state.scaleBeforeInterruption = scale;
        state.alphaBeforeInterruption = Float.MAX_VALUE;
        state.offsetInterruptionDelta = 0L;
        state.sizeInterruptionDelta = 0L;
        state.scaleInterruptionDelta = Scale.Zero;
        state.nodes = new LinkedHashSet();
        VarHandle.storeStoreFence();
        snapshotStateMap.put(content.getKey(), state);
        List list2 = sceneTransitionLayoutImpl.ancestors;
        int size2 = list2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            snapshotStateMap.putIfAbsent(((Ancestor) list2.get(i2)).inContent, state);
        }
    }
}
