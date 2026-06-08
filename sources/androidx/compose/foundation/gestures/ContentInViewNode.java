package androidx.compose.foundation.gestures;

import androidx.compose.animation.core.SpringSpec;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.foundation.gestures.BringIntoViewSpec;
import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt;
import androidx.compose.ui.node.LayoutAwareModifierNode;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import java.lang.invoke.VarHandle;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ContentInViewNode extends Modifier.Node implements CompositionLocalConsumerModifierNode, LayoutAwareModifierNode {
    public BringIntoViewRequestPriorityQueue bringIntoViewRequests;
    public BringIntoViewSpec bringIntoViewSpec;
    public ScrollableNode$$ExternalSyntheticLambda0 getFocusedRect;
    public boolean isAnimationRunning;
    public Orientation orientation;
    public boolean reverseDirection;
    public ScrollingLogic scrollingLogic;
    public boolean trackingFocusedChild;
    public long viewportSize;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Request {
        public CancellableContinuationImpl continuation;
        public Function0 currentBounds;

        public final String toString() {
            CancellableContinuationImpl cancellableContinuationImpl = this.continuation;
            CoroutineName coroutineName = (CoroutineName) cancellableContinuationImpl.context.get(CoroutineName.Key);
            String str = coroutineName != null ? coroutineName.name : null;
            StringBuilder sb = new StringBuilder("Request@");
            int iHashCode = hashCode();
            CharsKt.checkRadix(16);
            sb.append(Integer.toString(iHashCode, 16));
            sb.append(str != null ? ContentInViewNode$Request$$ExternalSyntheticOutline0.m("[", str, "](") : "(");
            sb.append("currentBounds()=");
            sb.append(this.currentBounds.invoke());
            sb.append(", continuation=");
            sb.append(cancellableContinuationImpl);
            sb.append(')');
            return sb.toString();
        }
    }

    /* JADX INFO: renamed from: access$calculateScrollDelta-I_oMVgE, reason: not valid java name */
    public static final float m64access$calculateScrollDeltaI_oMVgE(ContentInViewNode contentInViewNode, BringIntoViewSpec bringIntoViewSpec, long j) {
        Rect rect;
        int iCompare;
        if (IntSize.m762equalsimpl0(contentInViewNode.viewportSize, 0L)) {
            return 0.0f;
        }
        MutableVector mutableVector = contentInViewNode.bringIntoViewRequests.requests;
        int i = mutableVector.size - 1;
        Object[] objArr = mutableVector.content;
        if (i < objArr.length) {
            rect = null;
            while (true) {
                if (i < 0) {
                    break;
                }
                Rect rect2 = (Rect) ((Request) objArr[i]).currentBounds.invoke();
                if (rect2 != null) {
                    long jM392getSizeNHjbRc = rect2.m392getSizeNHjbRc();
                    long jM764toSizeozmzZPI = IntSizeKt.m764toSizeozmzZPI(contentInViewNode.viewportSize);
                    int iOrdinal = contentInViewNode.orientation.ordinal();
                    if (iOrdinal == 0) {
                        iCompare = Float.compare(Float.intBitsToFloat((int) (jM392getSizeNHjbRc & 4294967295L)), Float.intBitsToFloat((int) (jM764toSizeozmzZPI & 4294967295L)));
                    } else {
                        if (iOrdinal != 1) {
                            throw new NoWhenBranchMatchedException();
                        }
                        iCompare = Float.compare(Float.intBitsToFloat((int) (jM392getSizeNHjbRc >> 32)), Float.intBitsToFloat((int) (jM764toSizeozmzZPI >> 32)));
                    }
                    if (iCompare <= 0) {
                        rect = rect2;
                    } else if (rect == null) {
                        rect = rect2;
                    }
                }
                i--;
            }
        } else {
            rect = null;
        }
        if (rect == null) {
            Rect rect3 = contentInViewNode.trackingFocusedChild ? (Rect) contentInViewNode.getFocusedRect.invoke() : null;
            if (rect3 == null) {
                return 0.0f;
            }
            rect = rect3;
        }
        long jM764toSizeozmzZPI2 = IntSizeKt.m764toSizeozmzZPI(contentInViewNode.viewportSize);
        int iOrdinal2 = contentInViewNode.orientation.ordinal();
        if (iOrdinal2 == 0) {
            float f = rect.top;
            return bringIntoViewSpec.calculateScrollDistance(f - ((int) (j & 4294967295L)), rect.bottom - f, Float.intBitsToFloat((int) (jM764toSizeozmzZPI2 & 4294967295L)));
        }
        if (iOrdinal2 != 1) {
            throw new NoWhenBranchMatchedException();
        }
        float f2 = rect.left;
        return bringIntoViewSpec.calculateScrollDistance(f2 - ((int) (j >> 32)), rect.right - f2, Float.intBitsToFloat((int) (jM764toSizeozmzZPI2 >> 32)));
    }

    /* JADX INFO: renamed from: isMaxVisible--EQwtKw$default, reason: not valid java name */
    public static boolean m65isMaxVisibleEQwtKw$default(ContentInViewNode contentInViewNode, Rect rect, long j, long j2, int i) {
        if ((i & 1) != 0) {
            j = contentInViewNode.viewportSize;
        }
        long j3 = j;
        if ((i & 2) != 0) {
            j2 = 0;
        }
        long jM67relocationOffsetfbGrOKE = contentInViewNode.m67relocationOffsetfbGrOKE(rect, j3, j2);
        return Math.abs(Float.intBitsToFloat((int) (jM67relocationOffsetfbGrOKE >> 32))) <= 0.5f && Math.abs(Float.intBitsToFloat((int) (jM67relocationOffsetfbGrOKE & 4294967295L))) <= 0.5f;
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final boolean getShouldAutoInvalidate() {
        return false;
    }

    /* JADX INFO: renamed from: launchAnimation--gyyYBs, reason: not valid java name */
    public final void m66launchAnimationgyyYBs(long j) {
        BringIntoViewSpec bringIntoViewSpec = this.bringIntoViewSpec;
        if (bringIntoViewSpec == null) {
            bringIntoViewSpec = (BringIntoViewSpec) CompositionLocalConsumerModifierNodeKt.currentValueOf(this, BringIntoViewSpec_androidKt.LocalBringIntoViewSpec);
        }
        BringIntoViewSpec bringIntoViewSpec2 = bringIntoViewSpec;
        if (this.isAnimationRunning) {
            InlineClassHelperKt.throwIllegalStateException("launchAnimation called when previous animation was running");
        }
        BringIntoViewSpec bringIntoViewSpec3 = this.bringIntoViewSpec;
        if (bringIntoViewSpec3 == null) {
            bringIntoViewSpec3 = (BringIntoViewSpec) CompositionLocalConsumerModifierNodeKt.currentValueOf(this, BringIntoViewSpec_androidKt.LocalBringIntoViewSpec);
        }
        bringIntoViewSpec3.getClass();
        BringIntoViewSpec.Companion.getClass();
        SpringSpec springSpec = BringIntoViewSpec.Companion.DefaultScrollAnimationSpec;
        UpdatableAnimationState updatableAnimationState = new UpdatableAnimationState();
        updatableAnimationState.vectorizedSpec = springSpec.vectorize(VectorConvertersKt.FloatToVector);
        updatableAnimationState.lastFrameTime = Long.MIN_VALUE;
        updatableAnimationState.lastVelocity = UpdatableAnimationState.ZeroVector;
        VarHandle.storeStoreFence();
        BuildersKt.launch$default(getCoroutineScope(), null, CoroutineStart.UNDISPATCHED, new ContentInViewNode$launchAnimation$2(this, updatableAnimationState, bringIntoViewSpec2, j, null), 1);
    }

    @Override // androidx.compose.ui.node.LayoutAwareModifierNode
    /* JADX INFO: renamed from: onRemeasured-ozmzZPI */
    public final void mo50onRemeasuredozmzZPI(long j) {
        int iCompare;
        long j2;
        long j3;
        long j4;
        long j5 = this.viewportSize;
        this.viewportSize = j;
        int iOrdinal = this.orientation.ordinal();
        if (iOrdinal == 0) {
            iCompare = Intrinsics.compare((int) (j & 4294967295L), (int) (j5 & 4294967295L));
        } else {
            if (iOrdinal != 1) {
                throw new NoWhenBranchMatchedException();
            }
            iCompare = Intrinsics.compare((int) (j >> 32), (int) (j5 >> 32));
        }
        if (iCompare >= 0) {
            return;
        }
        if (this.reverseDirection) {
            j2 = 0;
        } else {
            if (this.orientation == Orientation.Vertical) {
                j3 = ((long) 0) << 32;
                j4 = ((int) (j5 & 4294967295L)) - ((int) (j & 4294967295L));
            } else {
                j3 = ((long) (((int) (j5 >> 32)) - ((int) (j >> 32)))) << 32;
                j4 = 0;
            }
            j2 = j3 | (j4 & 4294967295L);
        }
        long j6 = j2;
        Rect rect = (Rect) this.getFocusedRect.invoke();
        if (rect == null || this.isAnimationRunning || this.trackingFocusedChild || !m65isMaxVisibleEQwtKw$default(this, rect, j5, 0L, 2) || m65isMaxVisibleEQwtKw$default(this, rect, 0L, j6, 1)) {
            return;
        }
        this.trackingFocusedChild = true;
        m66launchAnimationgyyYBs(j6);
    }

    /* JADX INFO: renamed from: relocationOffset-fbGrOKE, reason: not valid java name */
    public final long m67relocationOffsetfbGrOKE(Rect rect, long j, long j2) {
        long jFloatToRawIntBits;
        long jFloatToRawIntBits2;
        long jM764toSizeozmzZPI = IntSizeKt.m764toSizeozmzZPI(j);
        int iOrdinal = this.orientation.ordinal();
        if (iOrdinal == 0) {
            BringIntoViewSpec bringIntoViewSpec = this.bringIntoViewSpec;
            if (bringIntoViewSpec == null) {
                bringIntoViewSpec = (BringIntoViewSpec) CompositionLocalConsumerModifierNodeKt.currentValueOf(this, BringIntoViewSpec_androidKt.LocalBringIntoViewSpec);
            }
            float f = rect.top;
            float fCalculateScrollDistance = bringIntoViewSpec.calculateScrollDistance(f - ((int) (j2 & 4294967295L)), rect.bottom - f, Float.intBitsToFloat((int) (jM764toSizeozmzZPI & 4294967295L)));
            long jFloatToRawIntBits3 = Float.floatToRawIntBits(0.0f);
            long jFloatToRawIntBits4 = Float.floatToRawIntBits(fCalculateScrollDistance);
            jFloatToRawIntBits = jFloatToRawIntBits3 << 32;
            jFloatToRawIntBits2 = jFloatToRawIntBits4 & 4294967295L;
        } else {
            if (iOrdinal != 1) {
                throw new NoWhenBranchMatchedException();
            }
            BringIntoViewSpec bringIntoViewSpec2 = this.bringIntoViewSpec;
            if (bringIntoViewSpec2 == null) {
                bringIntoViewSpec2 = (BringIntoViewSpec) CompositionLocalConsumerModifierNodeKt.currentValueOf(this, BringIntoViewSpec_androidKt.LocalBringIntoViewSpec);
            }
            float f2 = rect.left;
            jFloatToRawIntBits = ((long) Float.floatToRawIntBits(bringIntoViewSpec2.calculateScrollDistance(f2 - ((int) (j2 >> 32)), rect.right - f2, Float.intBitsToFloat((int) (jM764toSizeozmzZPI >> 32))))) << 32;
            jFloatToRawIntBits2 = ((long) Float.floatToRawIntBits(0.0f)) & 4294967295L;
        }
        return jFloatToRawIntBits | jFloatToRawIntBits2;
    }
}
