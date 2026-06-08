package androidx.compose.foundation;

import android.view.View;
import android.widget.Magnifier;
import androidx.compose.foundation.PlatformMagnifierFactoryApi29Impl;
import androidx.compose.runtime.DerivedSnapshotState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DelegatableNode_androidKt;
import androidx.compose.ui.node.DrawModifierNode;
import androidx.compose.ui.node.GlobalPositionAwareModifierNode;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.node.ObserverModifierNode;
import androidx.compose.ui.node.ObserverModifierNodeKt;
import androidx.compose.ui.node.SemanticsModifierNode;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DpSize;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.math.MathKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ChannelResult;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class MagnifierNode extends Modifier.Node implements GlobalPositionAwareModifierNode, DrawModifierNode, SemanticsModifierNode, ObserverModifierNode {
    public DerivedSnapshotState anchorPositionInRootState;
    public boolean clippingEnabled;
    public float cornerRadius;
    public Density density;
    public BufferedChannel drawSignalChannel;
    public float elevation;
    public PlatformMagnifierFactoryApi29Impl.PlatformMagnifierImpl magnifier;
    public Function1 onSizeChanged;
    public PlatformMagnifierFactoryApi29Impl platformMagnifierFactory;
    public IntSize previousSize;
    public long size;
    public Function1 sourceCenter;
    public boolean useTextDefault;
    public View view;
    public float zoom;
    public final ParcelableSnapshotMutableState layoutCoordinates$delegate = new ParcelableSnapshotMutableState(null, NeverEqualPolicy.INSTANCE);
    public long sourceCenterInRoot = 9205357640488583168L;

    /* JADX INFO: renamed from: androidx.compose.foundation.MagnifierNode$onAttach$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return MagnifierNode.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x003f, code lost:
        
            if (androidx.compose.runtime.MonotonicFrameClockKt.withFrameMillis(r5, r4) == r0) goto L20;
         */
        /* JADX WARN: Path cross not found for [B:13:0x0025, B:16:0x002e], limit reached: 23 */
        /* JADX WARN: Path cross not found for [B:16:0x002e, B:13:0x0025], limit reached: 23 */
        /* JADX WARN: Removed duplicated region for block: B:11:0x001f  */
        /* JADX WARN: Removed duplicated region for block: B:13:0x0025  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x0034  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0032 -> B:11:0x001f). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x003f -> B:21:0x0042). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r4.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1c
                if (r1 == r3) goto L18
                if (r1 != r2) goto L10
                kotlin.ResultKt.throwOnFailure(r5)
                goto L42
            L10:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L18:
                kotlin.ResultKt.throwOnFailure(r5)
                goto L2e
            L1c:
                kotlin.ResultKt.throwOnFailure(r5)
            L1f:
                androidx.compose.foundation.MagnifierNode r5 = androidx.compose.foundation.MagnifierNode.this
                kotlinx.coroutines.channels.BufferedChannel r5 = r5.drawSignalChannel
                if (r5 == 0) goto L2e
                r4.label = r3
                java.lang.Object r5 = r5.receive(r4)
                if (r5 != r0) goto L2e
                goto L41
            L2e:
                androidx.compose.foundation.MagnifierNode r5 = androidx.compose.foundation.MagnifierNode.this
                androidx.compose.foundation.PlatformMagnifierFactoryApi29Impl$PlatformMagnifierImpl r5 = r5.magnifier
                if (r5 == 0) goto L1f
                androidx.compose.foundation.MagnifierNode$onAttach$1$$ExternalSyntheticLambda0 r5 = new androidx.compose.foundation.MagnifierNode$onAttach$1$$ExternalSyntheticLambda0
                r5.<init>()
                r4.label = r2
                java.lang.Object r5 = androidx.compose.runtime.MonotonicFrameClockKt.withFrameMillis(r5, r4)
                if (r5 != r0) goto L42
            L41:
                return r0
            L42:
                androidx.compose.foundation.MagnifierNode r5 = androidx.compose.foundation.MagnifierNode.this
                androidx.compose.foundation.PlatformMagnifierFactoryApi29Impl$PlatformMagnifierImpl r5 = r5.magnifier
                if (r5 == 0) goto L1f
                android.widget.Magnifier r5 = r5.magnifier
                r5.update()
                goto L1f
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.MagnifierNode.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public MagnifierNode(Function1 function1, Function1 function12, float f, boolean z, long j, float f2, float f3, boolean z2, PlatformMagnifierFactoryApi29Impl platformMagnifierFactoryApi29Impl) {
        this.sourceCenter = function1;
        this.onSizeChanged = function12;
        this.zoom = f;
        this.useTextDefault = z;
        this.size = j;
        this.cornerRadius = f2;
        this.elevation = f3;
        this.clippingEnabled = z2;
        this.platformMagnifierFactory = platformMagnifierFactoryApi29Impl;
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public final void applySemantics(SemanticsConfiguration semanticsConfiguration) {
        SemanticsPropertyKey semanticsPropertyKey = Magnifier_androidKt.MagnifierPositionInRoot;
        MagnifierNode$$ExternalSyntheticLambda0 magnifierNode$$ExternalSyntheticLambda0 = new MagnifierNode$$ExternalSyntheticLambda0(1);
        magnifierNode$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        semanticsConfiguration.set(semanticsPropertyKey, magnifierNode$$ExternalSyntheticLambda0);
    }

    @Override // androidx.compose.ui.node.DrawModifierNode
    public final void draw(ContentDrawScope contentDrawScope) {
        ((LayoutNodeDrawScope) contentDrawScope).drawContent();
        BufferedChannel bufferedChannel = this.drawSignalChannel;
        if (bufferedChannel != null) {
            ChannelResult.m2677boximpl(bufferedChannel.mo2676trySendJP2dKIU(Unit.INSTANCE));
        }
    }

    /* JADX INFO: renamed from: getAnchorPositionInRoot-F1C5BW0, reason: not valid java name */
    public final long m47getAnchorPositionInRootF1C5BW0() {
        if (this.anchorPositionInRootState == null) {
            MagnifierNode$$ExternalSyntheticLambda0 magnifierNode$$ExternalSyntheticLambda0 = new MagnifierNode$$ExternalSyntheticLambda0(2);
            magnifierNode$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            this.anchorPositionInRootState = SnapshotStateKt.derivedStateOf(magnifierNode$$ExternalSyntheticLambda0);
        }
        DerivedSnapshotState derivedSnapshotState = this.anchorPositionInRootState;
        if (derivedSnapshotState != null) {
            return ((Offset) derivedSnapshotState.getValue()).packedValue;
        }
        return 9205357640488583168L;
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onAttach() {
        onObservedReadsChanged();
        this.drawSignalChannel = ChannelKt.Channel$default(0, 7, null);
        BuildersKt.launch$default(getCoroutineScope(), null, CoroutineStart.UNDISPATCHED, new AnonymousClass1(null), 1);
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onDetach() {
        PlatformMagnifierFactoryApi29Impl.PlatformMagnifierImpl platformMagnifierImpl = this.magnifier;
        if (platformMagnifierImpl != null) {
            platformMagnifierImpl.magnifier.dismiss();
        }
        this.magnifier = null;
    }

    @Override // androidx.compose.ui.node.GlobalPositionAwareModifierNode
    public final void onGloballyPositioned(NodeCoordinator nodeCoordinator) {
        this.layoutCoordinates$delegate.setValue(nodeCoordinator);
    }

    @Override // androidx.compose.ui.node.ObserverModifierNode
    public final void onObservedReadsChanged() {
        MagnifierNode$$ExternalSyntheticLambda0 magnifierNode$$ExternalSyntheticLambda0 = new MagnifierNode$$ExternalSyntheticLambda0(0);
        magnifierNode$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        ObserverModifierNodeKt.observeReads(this, magnifierNode$$ExternalSyntheticLambda0);
    }

    public final void recreateMagnifier() {
        PlatformMagnifierFactoryApi29Impl.PlatformMagnifierImpl platformMagnifierImpl;
        PlatformMagnifierFactoryApi29Impl.PlatformMagnifierImpl platformMagnifierImpl2 = this.magnifier;
        if (platformMagnifierImpl2 != null) {
            platformMagnifierImpl2.magnifier.dismiss();
        }
        View viewRequireView = this.view;
        if (viewRequireView == null) {
            viewRequireView = DelegatableNode_androidKt.requireView(this);
        }
        this.view = viewRequireView;
        Density density = this.density;
        if (density == null) {
            density = DelegatableNodeKt.requireLayoutNode(this).density;
        }
        this.density = density;
        PlatformMagnifierFactoryApi29Impl platformMagnifierFactoryApi29Impl = this.platformMagnifierFactory;
        boolean z = this.useTextDefault;
        long j = this.size;
        float f = this.cornerRadius;
        float f2 = this.elevation;
        boolean z2 = this.clippingEnabled;
        float f3 = this.zoom;
        platformMagnifierFactoryApi29Impl.getClass();
        if (z) {
            platformMagnifierImpl = new PlatformMagnifierFactoryApi29Impl.PlatformMagnifierImpl(new Magnifier(viewRequireView));
        } else {
            long jMo59toSizeXkaWNTQ = density.mo59toSizeXkaWNTQ(j);
            float fMo58toPx0680j_4 = density.mo58toPx0680j_4(f);
            float fMo58toPx0680j_42 = density.mo58toPx0680j_4(f2);
            Magnifier.Builder builder = new Magnifier.Builder(viewRequireView);
            if (jMo59toSizeXkaWNTQ != 9205357640488583168L) {
                builder.setSize(MathKt.roundToInt(Float.intBitsToFloat((int) (jMo59toSizeXkaWNTQ >> 32))), MathKt.roundToInt(Float.intBitsToFloat((int) (jMo59toSizeXkaWNTQ & 4294967295L))));
            }
            if (!Float.isNaN(fMo58toPx0680j_4)) {
                builder.setCornerRadius(fMo58toPx0680j_4);
            }
            if (!Float.isNaN(fMo58toPx0680j_42)) {
                builder.setElevation(fMo58toPx0680j_42);
            }
            if (!Float.isNaN(f3)) {
                builder.setInitialZoom(f3);
            }
            builder.setClippingEnabled(z2);
            platformMagnifierImpl = new PlatformMagnifierFactoryApi29Impl.PlatformMagnifierImpl(builder.build());
        }
        this.magnifier = platformMagnifierImpl;
        updateSizeIfNecessary();
    }

    public final void updateMagnifier() {
        Density density = this.density;
        if (density == null) {
            density = DelegatableNodeKt.requireLayoutNode(this).density;
            this.density = density;
        }
        long j = ((Offset) this.sourceCenter.invoke(density)).packedValue;
        if ((j & 9223372034707292159L) == 9205357640488583168L || (m47getAnchorPositionInRootF1C5BW0() & 9223372034707292159L) == 9205357640488583168L) {
            this.sourceCenterInRoot = 9205357640488583168L;
            PlatformMagnifierFactoryApi29Impl.PlatformMagnifierImpl platformMagnifierImpl = this.magnifier;
            if (platformMagnifierImpl != null) {
                platformMagnifierImpl.magnifier.dismiss();
                return;
            }
            return;
        }
        this.sourceCenterInRoot = Offset.m384plusMKHz9U(m47getAnchorPositionInRootF1C5BW0(), j);
        if (this.magnifier == null) {
            recreateMagnifier();
        }
        PlatformMagnifierFactoryApi29Impl.PlatformMagnifierImpl platformMagnifierImpl2 = this.magnifier;
        if (platformMagnifierImpl2 != null) {
            long j2 = this.sourceCenterInRoot;
            float f = this.zoom;
            if (!Float.isNaN(f)) {
                platformMagnifierImpl2.magnifier.setZoom(f);
            }
            if ((9205357640488583168L & 9223372034707292159L) != 9205357640488583168L) {
                platformMagnifierImpl2.magnifier.show(Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)), Float.intBitsToFloat((int) (9205357640488583168L >> 32)), Float.intBitsToFloat((int) (4294967295L & 9205357640488583168L)));
            } else {
                platformMagnifierImpl2.magnifier.show(Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (4294967295L & j2)));
            }
        }
        updateSizeIfNecessary();
    }

    public final void updateSizeIfNecessary() {
        Density density;
        PlatformMagnifierFactoryApi29Impl.PlatformMagnifierImpl platformMagnifierImpl = this.magnifier;
        if (platformMagnifierImpl == null || (density = this.density) == null || IntSize.m761equalsimpl(platformMagnifierImpl.m48getSizeYbymL2g(), this.previousSize)) {
            return;
        }
        Function1 function1 = this.onSizeChanged;
        if (function1 != null) {
            long jMo56toDpSizekrfVVM = density.mo56toDpSizekrfVVM(IntSizeKt.m764toSizeozmzZPI(platformMagnifierImpl.m48getSizeYbymL2g()));
            DpSize dpSize = new DpSize();
            dpSize.packedValue = jMo56toDpSizekrfVVM;
            VarHandle.storeStoreFence();
            function1.invoke(dpSize);
        }
        this.previousSize = IntSize.m760boximpl(platformMagnifierImpl.m48getSizeYbymL2g());
    }
}
