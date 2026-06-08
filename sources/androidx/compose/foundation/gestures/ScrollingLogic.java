package androidx.compose.foundation.gestures;

import android.view.ViewTreeObserver;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher;
import androidx.compose.ui.input.nestedscroll.NestedScrollNode;
import androidx.compose.ui.internal.InlineClassHelperKt;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeChain;
import androidx.compose.ui.node.TraversableNode;
import androidx.compose.ui.platform.AndroidComposeView;
import java.lang.reflect.Method;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ScrollingLogic {
    public FlingBehavior flingBehavior;
    public boolean isFlinging;
    public ScrollableNode$$ExternalSyntheticLambda0 isScrollableNodeAttached;
    public int latestScrollSource;
    public NestedScrollDispatcher nestedScrollDispatcher;
    public ScrollingLogic$nestedScrollScope$1 nestedScrollScope;
    public ScrollableNode onScrollChangedDispatcher;
    public Orientation orientation;
    public ScrollScope outerStateScope;
    public OverscrollEffect overscrollEffect;
    public ScrollingLogic$$ExternalSyntheticLambda0 performScrollForOverscroll;
    public boolean reverseDirection;
    public ScrollableState scrollableState;

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.ScrollingLogic$scroll$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function2 $block;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Continuation continuation, Function2 function2) {
            super(2, continuation);
            this.$block = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = ScrollingLogic.this.new AnonymousClass2(continuation, this.$block);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((ScrollScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ScrollScope scrollScope = (ScrollScope) this.L$0;
                ScrollingLogic scrollingLogic = ScrollingLogic.this;
                scrollingLogic.outerStateScope = scrollScope;
                Function2 function2 = this.$block;
                ScrollingLogic$nestedScrollScope$1 scrollingLogic$nestedScrollScope$1 = scrollingLogic.nestedScrollScope;
                this.label = 1;
                if (function2.invoke(scrollingLogic$nestedScrollScope$1, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX INFO: renamed from: doFlingAnimation-QWom1Mo, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m83doFlingAnimationQWom1Mo(long r12, kotlin.coroutines.jvm.internal.ContinuationImpl r14) throws java.lang.Throwable {
        /*
            r11 = this;
            boolean r0 = r14 instanceof androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$1
            if (r0 == 0) goto L13
            r0 = r14
            androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$1 r0 = (androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$1 r0 = new androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$1
            r0.<init>(r11, r14)
        L18:
            java.lang.Object r14 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L39
            if (r2 != r4) goto L31
            java.lang.Object r12 = r0.L$0
            kotlin.jvm.internal.Ref$LongRef r12 = (kotlin.jvm.internal.Ref$LongRef) r12
            kotlin.ResultKt.throwOnFailure(r14)     // Catch: java.lang.Throwable -> L2d
            r6 = r11
            goto L5b
        L2d:
            r0 = move-exception
            r12 = r0
            r6 = r11
            goto L6a
        L31:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L39:
            kotlin.ResultKt.throwOnFailure(r14)
            kotlin.jvm.internal.Ref$LongRef r7 = new kotlin.jvm.internal.Ref$LongRef
            r7.<init>()
            r7.element = r12
            r11.isFlinging = r4
            androidx.compose.foundation.MutatePriority r14 = androidx.compose.foundation.MutatePriority.Default     // Catch: java.lang.Throwable -> L67
            androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$2 r5 = new androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$2     // Catch: java.lang.Throwable -> L67
            r10 = 0
            r6 = r11
            r8 = r12
            r5.<init>(r6, r7, r8, r10)     // Catch: java.lang.Throwable -> L64
            r0.L$0 = r7     // Catch: java.lang.Throwable -> L64
            r0.label = r4     // Catch: java.lang.Throwable -> L64
            java.lang.Object r11 = r6.scroll(r14, r5, r0)     // Catch: java.lang.Throwable -> L64
            if (r11 != r1) goto L5a
            return r1
        L5a:
            r12 = r7
        L5b:
            r6.isFlinging = r3
            long r11 = r12.element
            androidx.compose.ui.unit.Velocity r11 = androidx.compose.ui.unit.Velocity.m775boximpl(r11)
            return r11
        L64:
            r0 = move-exception
        L65:
            r12 = r0
            goto L6a
        L67:
            r0 = move-exception
            r6 = r11
            goto L65
        L6a:
            r6.isFlinging = r3
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.ScrollingLogic.m83doFlingAnimationQWom1Mo(long, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000b  */
    /* JADX INFO: renamed from: onScrollStopped-BMRW4eQ, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m84onScrollStoppedBMRW4eQ(long r3, boolean r5, kotlin.coroutines.jvm.internal.SuspendLambda r6) {
        /*
            r2 = this;
            if (r5 == 0) goto Lb
            androidx.compose.foundation.gestures.FlingBehavior r5 = r2.flingBehavior
            androidx.compose.foundation.gestures.ScrollableKt$$ExternalSyntheticLambda0 r0 = androidx.compose.foundation.gestures.ScrollableKt.CanDragCalculation
            boolean r5 = r5 instanceof androidx.compose.foundation.gestures.DefaultFlingBehavior
            if (r5 == 0) goto Lb
            goto L4a
        Lb:
            androidx.compose.foundation.gestures.Orientation r5 = r2.orientation
            androidx.compose.foundation.gestures.Orientation r0 = androidx.compose.foundation.gestures.Orientation.Horizontal
            r1 = 0
            if (r5 != r0) goto L18
            r5 = 1
        L13:
            long r3 = androidx.compose.ui.unit.Velocity.m776copyOhffZ5M$default(r1, r1, r5, r3)
            goto L1a
        L18:
            r5 = 2
            goto L13
        L1a:
            androidx.compose.foundation.gestures.ScrollingLogic$onScrollStopped$performFling$1 r5 = new androidx.compose.foundation.gestures.ScrollingLogic$onScrollStopped$performFling$1
            r0 = 0
            r5.<init>(r2, r0)
            androidx.compose.foundation.OverscrollEffect r0 = r2.overscrollEffect
            if (r0 == 0) goto L3d
            androidx.compose.foundation.gestures.ScrollableState r1 = r2.scrollableState
            boolean r1 = r1.getCanScrollForward()
            if (r1 != 0) goto L34
            androidx.compose.foundation.gestures.ScrollableState r2 = r2.scrollableState
            boolean r2 = r2.getCanScrollBackward()
            if (r2 == 0) goto L3d
        L34:
            java.lang.Object r2 = r0.mo24applyToFlingBMRW4eQ(r3, r5, r6)
            kotlin.coroutines.intrinsics.CoroutineSingletons r3 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            if (r2 != r3) goto L4a
            return r2
        L3d:
            androidx.compose.ui.unit.Velocity r2 = androidx.compose.ui.unit.Velocity.m775boximpl(r3)
            java.lang.Object r2 = r5.invoke(r2, r6)
            kotlin.coroutines.intrinsics.CoroutineSingletons r3 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            if (r2 != r3) goto L4a
            return r2
        L4a:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.ScrollingLogic.m84onScrollStoppedBMRW4eQ(long, boolean, kotlin.coroutines.jvm.internal.SuspendLambda):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v22, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v25, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r9v26, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v27 */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v29 */
    /* JADX WARN: Type inference failed for: r9v30 */
    /* JADX WARN: Type inference failed for: r9v31 */
    /* JADX WARN: Type inference failed for: r9v32 */
    /* JADX INFO: renamed from: performScroll-3eAAhYA, reason: not valid java name */
    public final long m85performScroll3eAAhYA(ScrollScope scrollScope, long j, int i) {
        NestedScrollNode nestedScrollNode;
        TraversableNode traversableNode;
        NodeChain nodeChain;
        NestedScrollNode nestedScrollNode2 = this.nestedScrollDispatcher.nestedScrollNode;
        if (nestedScrollNode2 == null || !nestedScrollNode2.isAttached) {
            nestedScrollNode = null;
        } else {
            if (!nestedScrollNode2.node.isAttached) {
                InlineClassHelperKt.throwIllegalStateException("visitAncestors called on an unattached node");
            }
            Modifier.Node node = nestedScrollNode2.node.parent;
            LayoutNode layoutNodeRequireLayoutNode = DelegatableNodeKt.requireLayoutNode(nestedScrollNode2);
            loop0: while (true) {
                if (layoutNodeRequireLayoutNode == null) {
                    traversableNode = null;
                    break;
                }
                if ((layoutNodeRequireLayoutNode.nodes.head.aggregateChildKindSet & LineageHardwareManager.FEATURE_PICTURE_ADJUSTMENT) != 0) {
                    while (node != null) {
                        if ((node.kindSet & LineageHardwareManager.FEATURE_PICTURE_ADJUSTMENT) != 0) {
                            ?? mutableVector = 0;
                            ?? Access$pop = node;
                            while (Access$pop != 0) {
                                if (Access$pop instanceof TraversableNode) {
                                    traversableNode = (TraversableNode) Access$pop;
                                    if (Intrinsics.areEqual(nestedScrollNode2.getTraverseKey(), traversableNode.getTraverseKey()) && NestedScrollNode.class == traversableNode.getClass()) {
                                        break loop0;
                                    }
                                } else if ((Access$pop.kindSet & LineageHardwareManager.FEATURE_PICTURE_ADJUSTMENT) != 0 && (Access$pop instanceof DelegatingNode)) {
                                    Modifier.Node node2 = ((DelegatingNode) Access$pop).delegate;
                                    int i2 = 0;
                                    Access$pop = Access$pop;
                                    mutableVector = mutableVector;
                                    while (node2 != null) {
                                        if ((node2.kindSet & LineageHardwareManager.FEATURE_PICTURE_ADJUSTMENT) != 0) {
                                            i2++;
                                            mutableVector = mutableVector;
                                            if (i2 == 1) {
                                                Access$pop = node2;
                                            } else {
                                                if (mutableVector == 0) {
                                                    mutableVector = new MutableVector(0, new Modifier.Node[16]);
                                                }
                                                if (Access$pop != 0) {
                                                    mutableVector.add(Access$pop);
                                                    Access$pop = 0;
                                                }
                                                mutableVector.add(node2);
                                            }
                                        }
                                        node2 = node2.child;
                                        Access$pop = Access$pop;
                                        mutableVector = mutableVector;
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                                Access$pop = DelegatableNodeKt.access$pop(mutableVector);
                            }
                        }
                        node = node.parent;
                    }
                }
                layoutNodeRequireLayoutNode = layoutNodeRequireLayoutNode.getParent$ui_release();
                node = (layoutNodeRequireLayoutNode == null || (nodeChain = layoutNodeRequireLayoutNode.nodes) == null) ? null : nodeChain.tail;
            }
            nestedScrollNode = (NestedScrollNode) traversableNode;
        }
        long jMo171onPreScrollOzD1aCk = nestedScrollNode != null ? nestedScrollNode.mo171onPreScrollOzD1aCk(i, j) : 0L;
        long jM383minusMKHz9U = Offset.m383minusMKHz9U(j, jMo171onPreScrollOzD1aCk);
        long jM86reverseIfNeededMKHz9U = m86reverseIfNeededMKHz9U(m88toOffsettuRUvjQ(scrollScope.scrollBy(m87toFloatk4lQ0M(m86reverseIfNeededMKHz9U(this.orientation == Orientation.Horizontal ? Offset.m380copydBAh8RU$default(jM383minusMKHz9U, 0.0f, 1) : Offset.m380copydBAh8RU$default(jM383minusMKHz9U, 0.0f, 2))))));
        ScrollableNode scrollableNode = this.onScrollChangedDispatcher;
        if (scrollableNode.isAttached) {
            ViewTreeObserver viewTreeObserver = ((AndroidComposeView) DelegatableNodeKt.requireOwner(scrollableNode)).getViewTreeObserver();
            try {
                if (AndroidComposeView.dispatchOnScrollChangedMethod == null) {
                    Class[] clsArr = new Class[0];
                    Method declaredMethod = viewTreeObserver.getClass().getDeclaredMethod("dispatchOnScrollChanged", null);
                    declaredMethod.setAccessible(true);
                    AndroidComposeView.dispatchOnScrollChangedMethod = declaredMethod;
                }
                Method method = AndroidComposeView.dispatchOnScrollChangedMethod;
                if (method != null) {
                    method.invoke(viewTreeObserver, null);
                }
            } catch (Exception unused) {
            }
        }
        return Offset.m384plusMKHz9U(Offset.m384plusMKHz9U(jMo171onPreScrollOzD1aCk, jM86reverseIfNeededMKHz9U), this.nestedScrollDispatcher.m527dispatchPostScrollDzOQY0M(i, jM86reverseIfNeededMKHz9U, Offset.m383minusMKHz9U(jM383minusMKHz9U, jM86reverseIfNeededMKHz9U)));
    }

    public final float reverseIfNeeded(float f) {
        return this.reverseDirection ? f * (-1) : f;
    }

    /* JADX INFO: renamed from: reverseIfNeeded-MK-Hz9U, reason: not valid java name */
    public final long m86reverseIfNeededMKHz9U(long j) {
        return this.reverseDirection ? Offset.m385timestuRUvjQ(-1.0f, j) : j;
    }

    public final Object scroll(MutatePriority mutatePriority, Function2 function2, ContinuationImpl continuationImpl) {
        Object objScroll = this.scrollableState.scroll(mutatePriority, new AnonymousClass2(null, function2), continuationImpl);
        return objScroll == CoroutineSingletons.COROUTINE_SUSPENDED ? objScroll : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: toFloat-k-4lQ0M, reason: not valid java name */
    public final float m87toFloatk4lQ0M(long j) {
        return Float.intBitsToFloat((int) (this.orientation == Orientation.Horizontal ? j >> 32 : j & 4294967295L));
    }

    /* JADX INFO: renamed from: toOffset-tuRUvjQ, reason: not valid java name */
    public final long m88toOffsettuRUvjQ(float f) {
        if (f == 0.0f) {
            return 0L;
        }
        if (this.orientation == Orientation.Horizontal) {
            return (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L);
        }
        return (((long) Float.floatToRawIntBits(f)) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32);
    }
}
