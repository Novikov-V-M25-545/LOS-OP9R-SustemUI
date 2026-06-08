package androidx.compose.foundation.draganddrop;

import androidx.compose.ui.draganddrop.DragAndDropNode;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.LayoutAwareModifierNode;
import androidx.compose.ui.platform.ViewConfiguration;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LegacyDragAndDropSourceNode extends DelegatingNode implements LayoutAwareModifierNode {
    public Function2 dragAndDropSourceHandler;
    public LegacyDragSourceNodeWithDefaultPainter$$ExternalSyntheticLambda0 drawDragDecoration;

    /* JADX INFO: renamed from: androidx.compose.foundation.draganddrop.LegacyDragAndDropSourceNode$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements PointerInputEventHandler {
        public /* synthetic */ DragAndDropNode $dragAndDropModifierNode;
        public /* synthetic */ LegacyDragAndDropSourceNode this$0;

        /* JADX INFO: renamed from: androidx.compose.foundation.draganddrop.LegacyDragAndDropSourceNode$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class C00001 implements PointerInputScope {
            public /* synthetic */ PointerInputScope $$delegate_0;
            public /* synthetic */ DragAndDropNode $dragAndDropModifierNode;
            public /* synthetic */ LegacyDragAndDropSourceNode this$0;

            @Override // androidx.compose.ui.input.pointer.PointerInputScope
            public final Object awaitPointerEventScope(Continuation continuation, Function2 function2) {
                return this.$$delegate_0.awaitPointerEventScope(continuation, function2);
            }

            @Override // androidx.compose.ui.unit.Density
            public final float getDensity() {
                return this.$$delegate_0.getDensity();
            }

            @Override // androidx.compose.ui.unit.Density
            public final float getFontScale() {
                return this.$$delegate_0.getFontScale();
            }

            @Override // androidx.compose.ui.input.pointer.PointerInputScope
            /* JADX INFO: renamed from: getSize-YbymL2g, reason: not valid java name */
            public final long mo51getSizeYbymL2g() {
                return this.$$delegate_0.mo51getSizeYbymL2g();
            }

            @Override // androidx.compose.ui.input.pointer.PointerInputScope
            public final ViewConfiguration getViewConfiguration() {
                return this.$$delegate_0.getViewConfiguration();
            }

            @Override // androidx.compose.ui.unit.Density
            /* JADX INFO: renamed from: roundToPx-0680j_4, reason: not valid java name */
            public final int mo52roundToPx0680j_4(float f) {
                return this.$$delegate_0.mo52roundToPx0680j_4(f);
            }

            @Override // androidx.compose.ui.input.pointer.PointerInputScope
            public final void setInterceptOutOfBoundsChildEvents() {
                this.$$delegate_0.setInterceptOutOfBoundsChildEvents();
            }

            @Override // androidx.compose.ui.unit.Density
            /* JADX INFO: renamed from: toDp-GaN1DYA, reason: not valid java name */
            public final float mo53toDpGaN1DYA(long j) {
                return this.$$delegate_0.mo53toDpGaN1DYA(j);
            }

            @Override // androidx.compose.ui.unit.Density
            /* JADX INFO: renamed from: toDp-u2uoSUM, reason: not valid java name */
            public final float mo54toDpu2uoSUM(float f) {
                return this.$$delegate_0.mo54toDpu2uoSUM(f);
            }

            @Override // androidx.compose.ui.unit.Density
            /* JADX INFO: renamed from: toDpSize-k-rfVVM, reason: not valid java name */
            public final long mo56toDpSizekrfVVM(long j) {
                return this.$$delegate_0.mo56toDpSizekrfVVM(j);
            }

            @Override // androidx.compose.ui.unit.Density
            /* JADX INFO: renamed from: toPx--R2X_6o, reason: not valid java name */
            public final float mo57toPxR2X_6o(long j) {
                return this.$$delegate_0.mo57toPxR2X_6o(j);
            }

            @Override // androidx.compose.ui.unit.Density
            /* JADX INFO: renamed from: toPx-0680j_4, reason: not valid java name */
            public final float mo58toPx0680j_4(float f) {
                return this.$$delegate_0.mo58toPx0680j_4(f);
            }

            @Override // androidx.compose.ui.unit.Density
            /* JADX INFO: renamed from: toSize-XkaWNTQ, reason: not valid java name */
            public final long mo59toSizeXkaWNTQ(long j) {
                return this.$$delegate_0.mo59toSizeXkaWNTQ(j);
            }

            @Override // androidx.compose.ui.unit.Density
            /* JADX INFO: renamed from: toSp-0xMU5do, reason: not valid java name */
            public final long mo60toSp0xMU5do(float f) {
                return this.$$delegate_0.mo60toSp0xMU5do(f);
            }

            @Override // androidx.compose.ui.unit.Density
            /* JADX INFO: renamed from: toSp-kPz2Gy4, reason: not valid java name */
            public final long mo61toSpkPz2Gy4(float f) {
                return this.$$delegate_0.mo61toSpkPz2Gy4(f);
            }

            @Override // androidx.compose.ui.unit.Density
            /* JADX INFO: renamed from: toDp-u2uoSUM, reason: not valid java name */
            public final float mo55toDpu2uoSUM(int i) {
                return this.$$delegate_0.mo55toDpu2uoSUM(i);
            }
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
            LegacyDragAndDropSourceNode legacyDragAndDropSourceNode = this.this$0;
            Function2 function2 = legacyDragAndDropSourceNode.dragAndDropSourceHandler;
            DragAndDropNode dragAndDropNode = this.$dragAndDropModifierNode;
            C00001 c00001 = new C00001();
            c00001.$dragAndDropModifierNode = dragAndDropNode;
            c00001.this$0 = legacyDragAndDropSourceNode;
            c00001.$$delegate_0 = pointerInputScope;
            VarHandle.storeStoreFence();
            Object objInvoke = function2.invoke(c00001, continuation);
            return objInvoke == CoroutineSingletons.COROUTINE_SUSPENDED ? objInvoke : Unit.INSTANCE;
        }
    }

    @Override // androidx.compose.ui.node.LayoutAwareModifierNode
    /* JADX INFO: renamed from: onRemeasured-ozmzZPI, reason: not valid java name */
    public final void mo50onRemeasuredozmzZPI(long j) {
    }
}
