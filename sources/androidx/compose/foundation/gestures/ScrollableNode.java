package androidx.compose.foundation.gestures;

import android.view.KeyEvent;
import android.view.ViewConfiguration;
import androidx.compose.animation.SplineBasedFloatDecayAnimationSpec;
import androidx.compose.animation.core.DecayAnimationSpecImpl;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.ContentInViewNode;
import androidx.compose.foundation.gestures.MouseWheelScrollingLogic;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.relocation.BringIntoViewResponderNode;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.focus.FocusTargetNode;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEvent_androidKt;
import androidx.compose.ui.input.key.KeyInputModifierNode;
import androidx.compose.ui.input.key.Key_androidKt;
import androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher;
import androidx.compose.ui.input.nestedscroll.NestedScrollNode;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.util.VelocityTracker1D;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DelegatableNode_androidKt;
import androidx.compose.ui.node.SemanticsModifierNode;
import androidx.compose.ui.node.SemanticsModifierNodeKt;
import androidx.compose.ui.semantics.AccessibilityAction;
import androidx.compose.ui.semantics.SemanticsActions;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.unit.Density;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ChannelResult;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ScrollableNode extends DragGestureNode implements KeyInputModifierNode, SemanticsModifierNode {
    public final ContentInViewNode contentInViewNode;
    public final DefaultFlingBehavior defaultFlingBehavior;
    public FlingBehavior flingBehavior;
    public final FocusTargetNode focusTargetModifierNode;
    public MouseWheelScrollingLogic mouseWheelScrollingLogic;
    public final ScrollableNestedScrollConnection nestedScrollConnection;
    public final NestedScrollDispatcher nestedScrollDispatcher;
    public OverscrollEffect overscrollEffect;
    public ScrollableNode$$ExternalSyntheticLambda2 scrollByAction;
    public Function2 scrollByOffsetAction;
    public final ScrollableContainerNode scrollableContainerNode;
    public final ScrollingLogic scrollingLogic;

    public ScrollableNode(OverscrollEffect overscrollEffect, BringIntoViewSpec bringIntoViewSpec, FlingBehavior flingBehavior, Orientation orientation, ScrollableState scrollableState, MutableInteractionSource mutableInteractionSource, boolean z, boolean z2) {
        super(ScrollableKt.CanDragCalculation, z, mutableInteractionSource, orientation);
        this.overscrollEffect = overscrollEffect;
        this.flingBehavior = flingBehavior;
        NestedScrollDispatcher nestedScrollDispatcher = new NestedScrollDispatcher();
        this.nestedScrollDispatcher = nestedScrollDispatcher;
        ScrollableContainerNode scrollableContainerNode = new ScrollableContainerNode();
        scrollableContainerNode.traverseKey = ScrollableContainerNode.TraverseKey;
        scrollableContainerNode.enabled = z;
        VarHandle.storeStoreFence();
        delegate(scrollableContainerNode);
        this.scrollableContainerNode = scrollableContainerNode;
        SplineBasedFloatDecayAnimationSpec splineBasedFloatDecayAnimationSpec = new SplineBasedFloatDecayAnimationSpec(ScrollableKt.UnityDensity);
        DecayAnimationSpecImpl decayAnimationSpecImpl = new DecayAnimationSpecImpl();
        decayAnimationSpecImpl.floatDecaySpec = splineBasedFloatDecayAnimationSpec;
        VarHandle.storeStoreFence();
        DefaultFlingBehavior defaultFlingBehavior = new DefaultFlingBehavior(decayAnimationSpecImpl);
        this.defaultFlingBehavior = defaultFlingBehavior;
        OverscrollEffect overscrollEffect2 = this.overscrollEffect;
        FlingBehavior flingBehavior2 = this.flingBehavior;
        FlingBehavior flingBehavior3 = flingBehavior2 != null ? flingBehavior2 : defaultFlingBehavior;
        ScrollableNode$$ExternalSyntheticLambda0 scrollableNode$$ExternalSyntheticLambda0 = new ScrollableNode$$ExternalSyntheticLambda0(0);
        scrollableNode$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        ScrollingLogic scrollingLogic = new ScrollingLogic();
        scrollingLogic.scrollableState = scrollableState;
        scrollingLogic.overscrollEffect = overscrollEffect2;
        scrollingLogic.flingBehavior = flingBehavior3;
        scrollingLogic.orientation = orientation;
        scrollingLogic.reverseDirection = z2;
        scrollingLogic.nestedScrollDispatcher = nestedScrollDispatcher;
        scrollingLogic.onScrollChangedDispatcher = this;
        scrollingLogic.isScrollableNodeAttached = scrollableNode$$ExternalSyntheticLambda0;
        scrollingLogic.latestScrollSource = 1;
        scrollingLogic.outerStateScope = ScrollableKt.NoOpScrollScope;
        ScrollingLogic$nestedScrollScope$1 scrollingLogic$nestedScrollScope$1 = new ScrollingLogic$nestedScrollScope$1();
        scrollingLogic$nestedScrollScope$1.this$0 = scrollingLogic;
        VarHandle.storeStoreFence();
        scrollingLogic.nestedScrollScope = scrollingLogic$nestedScrollScope$1;
        ScrollingLogic$$ExternalSyntheticLambda0 scrollingLogic$$ExternalSyntheticLambda0 = new ScrollingLogic$$ExternalSyntheticLambda0();
        scrollingLogic$$ExternalSyntheticLambda0.f$0 = scrollingLogic;
        VarHandle.storeStoreFence();
        scrollingLogic.performScrollForOverscroll = scrollingLogic$$ExternalSyntheticLambda0;
        VarHandle.storeStoreFence();
        this.scrollingLogic = scrollingLogic;
        ScrollableNestedScrollConnection scrollableNestedScrollConnection = new ScrollableNestedScrollConnection();
        scrollableNestedScrollConnection.scrollingLogic = scrollingLogic;
        scrollableNestedScrollConnection.enabled = z;
        VarHandle.storeStoreFence();
        this.nestedScrollConnection = scrollableNestedScrollConnection;
        FocusTargetNode focusTargetNode = new FocusTargetNode(2, null, 4);
        delegate(focusTargetNode);
        this.focusTargetModifierNode = focusTargetNode;
        ScrollableNode$$ExternalSyntheticLambda0 scrollableNode$$ExternalSyntheticLambda02 = new ScrollableNode$$ExternalSyntheticLambda0(1);
        scrollableNode$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        ContentInViewNode contentInViewNode = new ContentInViewNode();
        contentInViewNode.orientation = orientation;
        contentInViewNode.scrollingLogic = scrollingLogic;
        contentInViewNode.reverseDirection = z2;
        contentInViewNode.bringIntoViewSpec = bringIntoViewSpec;
        contentInViewNode.getFocusedRect = scrollableNode$$ExternalSyntheticLambda02;
        BringIntoViewRequestPriorityQueue bringIntoViewRequestPriorityQueue = new BringIntoViewRequestPriorityQueue();
        bringIntoViewRequestPriorityQueue.requests = new MutableVector(0, new ContentInViewNode.Request[16]);
        VarHandle.storeStoreFence();
        contentInViewNode.bringIntoViewRequests = bringIntoViewRequestPriorityQueue;
        contentInViewNode.viewportSize = 0L;
        VarHandle.storeStoreFence();
        delegate(contentInViewNode);
        this.contentInViewNode = contentInViewNode;
        delegate(new NestedScrollNode(scrollableNestedScrollConnection, nestedScrollDispatcher));
        BringIntoViewResponderNode bringIntoViewResponderNode = new BringIntoViewResponderNode();
        bringIntoViewResponderNode.responder = contentInViewNode;
        delegate(bringIntoViewResponderNode);
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public final void applySemantics(SemanticsConfiguration semanticsConfiguration) {
        if (this.enabled && (this.scrollByAction == null || this.scrollByOffsetAction == null)) {
            ScrollableNode$$ExternalSyntheticLambda2 scrollableNode$$ExternalSyntheticLambda2 = new ScrollableNode$$ExternalSyntheticLambda2();
            scrollableNode$$ExternalSyntheticLambda2.f$0 = this;
            VarHandle.storeStoreFence();
            this.scrollByAction = scrollableNode$$ExternalSyntheticLambda2;
            this.scrollByOffsetAction = new ScrollableNode$setScrollSemanticsActions$2(this, null);
        }
        ScrollableNode$$ExternalSyntheticLambda2 scrollableNode$$ExternalSyntheticLambda22 = this.scrollByAction;
        if (scrollableNode$$ExternalSyntheticLambda22 != null) {
            KProperty[] kPropertyArr = SemanticsPropertiesKt.$$delegatedProperties;
            semanticsConfiguration.set(SemanticsActions.ScrollBy, new AccessibilityAction(null, scrollableNode$$ExternalSyntheticLambda22));
        }
        Function2 function2 = this.scrollByOffsetAction;
        if (function2 != null) {
            KProperty[] kPropertyArr2 = SemanticsPropertiesKt.$$delegatedProperties;
            semanticsConfiguration.set(SemanticsActions.ScrollByOffset, function2);
        }
    }

    @Override // androidx.compose.foundation.gestures.DragGestureNode
    public final Object drag(Continuation continuation, Function2 function2) {
        ScrollingLogic scrollingLogic = this.scrollingLogic;
        Object objScroll = scrollingLogic.scroll(MutatePriority.UserInput, new ScrollableNode$drag$2$1(scrollingLogic, null, function2), (ContinuationImpl) continuation);
        return objScroll == CoroutineSingletons.COROUTINE_SUSPENDED ? objScroll : Unit.INSTANCE;
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final boolean getShouldAutoInvalidate() {
        return false;
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onAttach() {
        if (this.isAttached) {
            Density density = DelegatableNodeKt.requireLayoutNode(this).density;
            DefaultFlingBehavior defaultFlingBehavior = this.defaultFlingBehavior;
            defaultFlingBehavior.getClass();
            SplineBasedFloatDecayAnimationSpec splineBasedFloatDecayAnimationSpec = new SplineBasedFloatDecayAnimationSpec(density);
            DecayAnimationSpecImpl decayAnimationSpecImpl = new DecayAnimationSpecImpl();
            decayAnimationSpecImpl.floatDecaySpec = splineBasedFloatDecayAnimationSpec;
            VarHandle.storeStoreFence();
            defaultFlingBehavior.flingDecay = decayAnimationSpecImpl;
        }
        MouseWheelScrollingLogic mouseWheelScrollingLogic = this.mouseWheelScrollingLogic;
        if (mouseWheelScrollingLogic != null) {
            mouseWheelScrollingLogic.density = DelegatableNodeKt.requireLayoutNode(this).density;
        }
    }

    @Override // androidx.compose.ui.node.DelegatableNode, androidx.compose.ui.node.PointerInputModifierNode
    public final void onDensityChange() {
        onCancelPointerInput();
        if (this.isAttached) {
            Density density = DelegatableNodeKt.requireLayoutNode(this).density;
            DefaultFlingBehavior defaultFlingBehavior = this.defaultFlingBehavior;
            defaultFlingBehavior.getClass();
            SplineBasedFloatDecayAnimationSpec splineBasedFloatDecayAnimationSpec = new SplineBasedFloatDecayAnimationSpec(density);
            DecayAnimationSpecImpl decayAnimationSpecImpl = new DecayAnimationSpecImpl();
            decayAnimationSpecImpl.floatDecaySpec = splineBasedFloatDecayAnimationSpec;
            VarHandle.storeStoreFence();
            defaultFlingBehavior.flingDecay = decayAnimationSpecImpl;
        }
        MouseWheelScrollingLogic mouseWheelScrollingLogic = this.mouseWheelScrollingLogic;
        if (mouseWheelScrollingLogic != null) {
            mouseWheelScrollingLogic.density = DelegatableNodeKt.requireLayoutNode(this).density;
        }
    }

    @Override // androidx.compose.foundation.gestures.DragGestureNode
    /* JADX INFO: renamed from: onDragStopped-TH1AsA0 */
    public final void mo63onDragStoppedTH1AsA0(long j) {
        BuildersKt.launch$default(this.nestedScrollDispatcher.getCoroutineScope(), null, null, new ScrollableNode$onDragStopped$1(this, j, null), 3);
    }

    @Override // androidx.compose.ui.input.key.KeyInputModifierNode
    /* JADX INFO: renamed from: onKeyEvent-ZmokQxo */
    public final boolean mo20onKeyEventZmokQxo(KeyEvent keyEvent) {
        long jFloatToRawIntBits;
        int iFloatToRawIntBits;
        ContentInViewNode contentInViewNode = this.contentInViewNode;
        if (!this.enabled) {
            return false;
        }
        if ((!Key.m522equalsimpl0(KeyEvent_androidKt.m524getKeyZmokQxo(keyEvent), Key.PageDown) && !Key.m522equalsimpl0(Key_androidKt.Key(keyEvent.getKeyCode()), Key.PageUp)) || KeyEvent_androidKt.m525getTypeZmokQxo(keyEvent) != 2 || keyEvent.isCtrlPressed()) {
            return false;
        }
        if (this.scrollingLogic.orientation == Orientation.Vertical) {
            int i = (int) (contentInViewNode.viewportSize & 4294967295L);
            float f = Key.m522equalsimpl0(Key_androidKt.Key(keyEvent.getKeyCode()), Key.PageUp) ? i : -i;
            jFloatToRawIntBits = Float.floatToRawIntBits(0.0f);
            iFloatToRawIntBits = Float.floatToRawIntBits(f);
        } else {
            int i2 = (int) (contentInViewNode.viewportSize >> 32);
            jFloatToRawIntBits = Float.floatToRawIntBits(Key.m522equalsimpl0(Key_androidKt.Key(keyEvent.getKeyCode()), Key.PageUp) ? i2 : -i2);
            iFloatToRawIntBits = Float.floatToRawIntBits(0.0f);
        }
        BuildersKt.launch$default(getCoroutineScope(), null, null, new ScrollableNode$onKeyEvent$1(this, (jFloatToRawIntBits << 32) | (((long) iFloatToRawIntBits) & 4294967295L), null), 3);
        return true;
    }

    @Override // androidx.compose.foundation.gestures.DragGestureNode, androidx.compose.ui.node.PointerInputModifierNode
    /* JADX INFO: renamed from: onPointerEvent-H0pRuoY */
    public final void mo21onPointerEventH0pRuoY(PointerEvent pointerEvent, PointerEventPass pointerEventPass, long j) {
        long j2;
        List list = pointerEvent.changes;
        int size = list.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            if (((Boolean) this.canDrag.invoke((PointerInputChange) list.get(i))).booleanValue()) {
                super.mo21onPointerEventH0pRuoY(pointerEvent, pointerEventPass, j);
                break;
            }
            i++;
        }
        if (this.enabled) {
            if (pointerEventPass == PointerEventPass.Initial && pointerEvent.type == 6) {
                if (this.mouseWheelScrollingLogic == null) {
                    ScrollingLogic scrollingLogic = this.scrollingLogic;
                    ViewConfiguration viewConfiguration = ViewConfiguration.get(DelegatableNode_androidKt.requireView(this).getContext());
                    AndroidConfig androidConfig = new AndroidConfig();
                    androidConfig.viewConfiguration = viewConfiguration;
                    VarHandle.storeStoreFence();
                    ScrollableNode$ensureMouseWheelScrollNodeInitialized$1 scrollableNode$ensureMouseWheelScrollNodeInitialized$1 = new ScrollableNode$ensureMouseWheelScrollNodeInitialized$1(2, this, ScrollableNode.class, "onWheelScrollStopped", "onWheelScrollStopped-TH1AsA0(J)V", 4);
                    Density density = DelegatableNodeKt.requireLayoutNode(this).density;
                    MouseWheelScrollingLogic mouseWheelScrollingLogic = new MouseWheelScrollingLogic();
                    mouseWheelScrollingLogic.scrollingLogic = scrollingLogic;
                    mouseWheelScrollingLogic.mouseWheelScrollConfig = androidConfig;
                    mouseWheelScrollingLogic.onScrollStopped = scrollableNode$ensureMouseWheelScrollNodeInitialized$1;
                    mouseWheelScrollingLogic.density = density;
                    mouseWheelScrollingLogic.channel = ChannelKt.Channel$default(Integer.MAX_VALUE, 6, null);
                    MouseWheelVelocityTracker mouseWheelVelocityTracker = new MouseWheelVelocityTracker();
                    mouseWheelVelocityTracker.xVelocityTracker = new VelocityTracker1D(true);
                    mouseWheelVelocityTracker.yVelocityTracker = new VelocityTracker1D(true);
                    VarHandle.storeStoreFence();
                    mouseWheelScrollingLogic.velocityTracker = mouseWheelVelocityTracker;
                    VarHandle.storeStoreFence();
                    this.mouseWheelScrollingLogic = mouseWheelScrollingLogic;
                }
                MouseWheelScrollingLogic mouseWheelScrollingLogic2 = this.mouseWheelScrollingLogic;
                if (mouseWheelScrollingLogic2 != null) {
                    CoroutineScope coroutineScope = getCoroutineScope();
                    if (mouseWheelScrollingLogic2.receivingMouseWheelEventsJob == null) {
                        mouseWheelScrollingLogic2.receivingMouseWheelEventsJob = BuildersKt.launch$default(coroutineScope, null, null, new MouseWheelScrollingLogic$startReceivingMouseWheelEvents$1(mouseWheelScrollingLogic2, null), 3);
                    }
                }
            }
            MouseWheelScrollingLogic mouseWheelScrollingLogic3 = this.mouseWheelScrollingLogic;
            if (mouseWheelScrollingLogic3 != null && pointerEventPass == PointerEventPass.Main && pointerEvent.type == 6) {
                List list2 = pointerEvent.changes;
                int size2 = list2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    if (((PointerInputChange) list2.get(i2)).isConsumed()) {
                        return;
                    }
                }
                AndroidConfig androidConfig2 = mouseWheelScrollingLogic3.mouseWheelScrollConfig;
                float f = -androidConfig2.viewConfiguration.getScaledVerticalScrollFactor();
                float f2 = -androidConfig2.viewConfiguration.getScaledHorizontalScrollFactor();
                List list3 = pointerEvent.changes;
                Offset offsetM379boximpl = Offset.m379boximpl(0L);
                int size3 = list3.size();
                int i3 = 0;
                while (true) {
                    j2 = offsetM379boximpl.packedValue;
                    if (i3 >= size3) {
                        break;
                    }
                    offsetM379boximpl = Offset.m379boximpl(Offset.m384plusMKHz9U(j2, ((PointerInputChange) list3.get(i3)).scrollDelta));
                    i3++;
                }
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j2 >> 32)) * f2)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j2 & 4294967295L)) * f)) & 4294967295L);
                ScrollingLogic scrollingLogic2 = mouseWheelScrollingLogic3.scrollingLogic;
                float fM87toFloatk4lQ0M = scrollingLogic2.m87toFloatk4lQ0M(scrollingLogic2.m86reverseIfNeededMKHz9U(jFloatToRawIntBits));
                if ((fM87toFloatk4lQ0M > 0.0f ? 1 : (fM87toFloatk4lQ0M == 0.0f ? 0 : -1)) == 0 ? false : (fM87toFloatk4lQ0M > 0.0f ? 1 : (fM87toFloatk4lQ0M == 0.0f ? 0 : -1)) > 0 ? scrollingLogic2.scrollableState.getCanScrollForward() : scrollingLogic2.scrollableState.getCanScrollBackward() ? !(mouseWheelScrollingLogic3.channel.mo2676trySendJP2dKIU(new MouseWheelScrollingLogic.MouseWheelScrollDelta(jFloatToRawIntBits, ((PointerInputChange) CollectionsKt.first(pointerEvent.changes)).uptimeMillis, false)) instanceof ChannelResult.Failed) : mouseWheelScrollingLogic3.isScrolling) {
                    List list4 = pointerEvent.changes;
                    int size4 = list4.size();
                    for (int i4 = 0; i4 < size4; i4++) {
                        ((PointerInputChange) list4.get(i4)).consume();
                    }
                }
            }
        }
    }

    @Override // androidx.compose.ui.input.key.KeyInputModifierNode
    /* JADX INFO: renamed from: onPreKeyEvent-ZmokQxo */
    public final boolean mo22onPreKeyEventZmokQxo(KeyEvent keyEvent) {
        return false;
    }

    @Override // androidx.compose.foundation.gestures.DragGestureNode
    public final boolean startDragImmediately() {
        ScrollingLogic scrollingLogic = this.scrollingLogic;
        if (scrollingLogic.scrollableState.isScrollInProgress()) {
            return true;
        }
        OverscrollEffect overscrollEffect = scrollingLogic.overscrollEffect;
        return overscrollEffect != null ? overscrollEffect.isInProgress() : false;
    }

    public final void update(OverscrollEffect overscrollEffect, BringIntoViewSpec bringIntoViewSpec, FlingBehavior flingBehavior, Orientation orientation, ScrollableState scrollableState, MutableInteractionSource mutableInteractionSource, boolean z, boolean z2) {
        boolean z3;
        ScrollingLogic scrollingLogic = this.scrollingLogic;
        boolean z4 = true;
        boolean z5 = false;
        if (this.enabled != z) {
            this.nestedScrollConnection.enabled = z;
            this.scrollableContainerNode.enabled = z;
            z3 = true;
        } else {
            z3 = false;
        }
        FlingBehavior flingBehavior2 = flingBehavior == null ? this.defaultFlingBehavior : flingBehavior;
        if (!Intrinsics.areEqual(scrollingLogic.scrollableState, scrollableState)) {
            scrollingLogic.scrollableState = scrollableState;
            z5 = true;
        }
        scrollingLogic.overscrollEffect = overscrollEffect;
        if (scrollingLogic.orientation != orientation) {
            scrollingLogic.orientation = orientation;
            z5 = true;
        }
        if (scrollingLogic.reverseDirection != z2) {
            scrollingLogic.reverseDirection = z2;
        } else {
            z4 = z5;
        }
        scrollingLogic.flingBehavior = flingBehavior2;
        scrollingLogic.nestedScrollDispatcher = this.nestedScrollDispatcher;
        ContentInViewNode contentInViewNode = this.contentInViewNode;
        contentInViewNode.orientation = orientation;
        contentInViewNode.reverseDirection = z2;
        contentInViewNode.bringIntoViewSpec = bringIntoViewSpec;
        this.overscrollEffect = overscrollEffect;
        this.flingBehavior = flingBehavior;
        ScrollableKt$$ExternalSyntheticLambda0 scrollableKt$$ExternalSyntheticLambda0 = ScrollableKt.CanDragCalculation;
        Orientation orientation2 = scrollingLogic.orientation;
        Orientation orientation3 = Orientation.Vertical;
        if (orientation2 != orientation3) {
            orientation3 = Orientation.Horizontal;
        }
        update(scrollableKt$$ExternalSyntheticLambda0, z, mutableInteractionSource, orientation3, z4);
        if (z3) {
            this.scrollByAction = null;
            this.scrollByOffsetAction = null;
            SemanticsModifierNodeKt.invalidateSemantics(this);
        }
    }

    @Override // androidx.compose.foundation.gestures.DragGestureNode
    /* JADX INFO: renamed from: onDragStarted-k-4lQ0M */
    public final void mo62onDragStartedk4lQ0M(long j) {
    }
}
