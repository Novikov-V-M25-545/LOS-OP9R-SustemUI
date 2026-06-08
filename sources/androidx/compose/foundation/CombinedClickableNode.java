package androidx.compose.foundation;

import android.view.KeyEvent;
import androidx.collection.MutableLongObjectMap;
import androidx.compose.foundation.gestures.PressGestureScope;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.key.KeyEvent_androidKt;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.StandaloneCoroutine;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CombinedClickableNode extends AbstractClickableNode {
    public MutableLongObjectMap doubleKeyClickStates;
    public boolean hapticFeedbackEnabled;
    public MutableLongObjectMap longKeyPressJobs;
    public Function0 onLongClick;
    public String onLongClickLabel;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class DoubleKeyClickState {
        public final StandaloneCoroutine job;
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.CombinedClickableNode$createPointerInputNodeIfNeeded$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements PointerInputEventHandler {
        public /* synthetic */ CombinedClickableNode this$0;

        /* JADX INFO: renamed from: androidx.compose.foundation.CombinedClickableNode$createPointerInputNodeIfNeeded$1$3, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass3 extends SuspendLambda implements Function3 {
            /* synthetic */ long J$0;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ CombinedClickableNode this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(CombinedClickableNode combinedClickableNode, Continuation continuation) {
                super(3, continuation);
                this.this$0 = combinedClickableNode;
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                long j = ((Offset) obj2).packedValue;
                AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.this$0, (Continuation) obj3);
                anonymousClass3.L$0 = (PressGestureScope) obj;
                anonymousClass3.J$0 = j;
                return anonymousClass3.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objCoroutineScope;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                Unit unit = Unit.INSTANCE;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    PressGestureScope pressGestureScope = (PressGestureScope) this.L$0;
                    long j = this.J$0;
                    CombinedClickableNode combinedClickableNode = this.this$0;
                    if (combinedClickableNode.enabled) {
                        this.label = 1;
                        MutableInteractionSource mutableInteractionSource = combinedClickableNode.interactionSource;
                        if (mutableInteractionSource == null || (objCoroutineScope = CoroutineScopeKt.coroutineScope(this, new AbstractClickableNode$handlePressInteraction$2$1(pressGestureScope, j, mutableInteractionSource, combinedClickableNode, null))) != coroutineSingletons) {
                            objCoroutineScope = unit;
                        }
                        if (objCoroutineScope == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return unit;
            }
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
            CombinedClickableNode$createPointerInputNodeIfNeeded$1$$ExternalSyntheticLambda0 combinedClickableNode$createPointerInputNodeIfNeeded$1$$ExternalSyntheticLambda0;
            CombinedClickableNode combinedClickableNode = this.this$0;
            if (!combinedClickableNode.enabled || combinedClickableNode.onLongClick == null) {
                combinedClickableNode$createPointerInputNodeIfNeeded$1$$ExternalSyntheticLambda0 = null;
            } else {
                CombinedClickableNode$createPointerInputNodeIfNeeded$1$$ExternalSyntheticLambda0 combinedClickableNode$createPointerInputNodeIfNeeded$1$$ExternalSyntheticLambda02 = new CombinedClickableNode$createPointerInputNodeIfNeeded$1$$ExternalSyntheticLambda0(0);
                combinedClickableNode$createPointerInputNodeIfNeeded$1$$ExternalSyntheticLambda02.f$0 = combinedClickableNode;
                VarHandle.storeStoreFence();
                combinedClickableNode$createPointerInputNodeIfNeeded$1$$ExternalSyntheticLambda0 = combinedClickableNode$createPointerInputNodeIfNeeded$1$$ExternalSyntheticLambda02;
            }
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(combinedClickableNode, null);
            CombinedClickableNode$createPointerInputNodeIfNeeded$1$$ExternalSyntheticLambda0 combinedClickableNode$createPointerInputNodeIfNeeded$1$$ExternalSyntheticLambda03 = new CombinedClickableNode$createPointerInputNodeIfNeeded$1$$ExternalSyntheticLambda0(1);
            combinedClickableNode$createPointerInputNodeIfNeeded$1$$ExternalSyntheticLambda03.f$0 = combinedClickableNode;
            VarHandle.storeStoreFence();
            Object objDetectTapGestures = TapGestureDetectorKt.detectTapGestures(pointerInputScope, continuation, null, combinedClickableNode$createPointerInputNodeIfNeeded$1$$ExternalSyntheticLambda0, combinedClickableNode$createPointerInputNodeIfNeeded$1$$ExternalSyntheticLambda03, anonymousClass3);
            return objDetectTapGestures == CoroutineSingletons.COROUTINE_SUSPENDED ? objDetectTapGestures : Unit.INSTANCE;
        }
    }

    @Override // androidx.compose.foundation.AbstractClickableNode
    public final void applyAdditionalSemantics(SemanticsConfiguration semanticsConfiguration) {
        if (this.onLongClick != null) {
            String str = this.onLongClickLabel;
            CombinedClickableNode$$ExternalSyntheticLambda0 combinedClickableNode$$ExternalSyntheticLambda0 = new CombinedClickableNode$$ExternalSyntheticLambda0();
            combinedClickableNode$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            SemanticsPropertiesKt.onLongClick(semanticsConfiguration, str, combinedClickableNode$$ExternalSyntheticLambda0);
        }
    }

    @Override // androidx.compose.foundation.AbstractClickableNode
    public final SuspendingPointerInputModifierNodeImpl createPointerInputNodeIfNeeded() {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        return SuspendingPointerInputFilterKt.SuspendingPointerInputModifierNode(anonymousClass1);
    }

    @Override // androidx.compose.foundation.AbstractClickableNode
    public final void onCancelKeyInput() {
        resetKeyPressState();
    }

    @Override // androidx.compose.foundation.AbstractClickableNode
    /* JADX INFO: renamed from: onClickKeyDownEvent-ZmokQxo */
    public final boolean mo18onClickKeyDownEventZmokQxo(KeyEvent keyEvent) {
        boolean z;
        MutableLongObjectMap mutableLongObjectMap = this.longKeyPressJobs;
        MutableLongObjectMap mutableLongObjectMap2 = this.doubleKeyClickStates;
        long jM524getKeyZmokQxo = KeyEvent_androidKt.m524getKeyZmokQxo(keyEvent);
        if (this.onLongClick == null || mutableLongObjectMap.get(jM524getKeyZmokQxo) != null) {
            z = false;
        } else {
            mutableLongObjectMap.set(jM524getKeyZmokQxo, BuildersKt.launch$default(getCoroutineScope(), null, null, new CombinedClickableNode$onClickKeyDownEvent$1(this, null), 3));
            z = true;
        }
        return z;
    }

    @Override // androidx.compose.foundation.AbstractClickableNode
    /* JADX INFO: renamed from: onClickKeyUpEvent-ZmokQxo */
    public final void mo19onClickKeyUpEventZmokQxo(KeyEvent keyEvent) {
        long jM524getKeyZmokQxo = KeyEvent_androidKt.m524getKeyZmokQxo(keyEvent);
        MutableLongObjectMap mutableLongObjectMap = this.longKeyPressJobs;
        boolean z = false;
        if (mutableLongObjectMap.get(jM524getKeyZmokQxo) != null) {
            Job job = (Job) mutableLongObjectMap.get(jM524getKeyZmokQxo);
            if (job != null) {
                if (job.isActive()) {
                    job.cancel(null);
                } else {
                    z = true;
                }
            }
            mutableLongObjectMap.remove(jM524getKeyZmokQxo);
        }
        if (z) {
            return;
        }
        this.onClick.invoke();
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onReset() {
        resetKeyPressState();
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void resetKeyPressState() {
        /*
            r24 = this;
            r0 = r24
            androidx.collection.MutableLongObjectMap r1 = r0.longKeyPressJobs
            java.lang.Object[] r2 = r1.values
            long[] r3 = r1.metadata
            int r4 = r3.length
            int r4 = r4 + (-2)
            r5 = 0
            r10 = 7
            r11 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            r13 = 8
            r14 = 0
            if (r4 < 0) goto L5c
            r15 = r14
            r16 = 128(0x80, double:6.3E-322)
        L1a:
            r6 = r3[r15]
            r18 = 255(0xff, double:1.26E-321)
            long r8 = ~r6
            long r8 = r8 << r10
            long r8 = r8 & r6
            long r8 = r8 & r11
            int r8 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            if (r8 == 0) goto L53
            int r8 = r15 - r4
            int r8 = ~r8
            int r8 = r8 >>> 31
            int r8 = 8 - r8
            r9 = r14
        L2e:
            if (r9 >= r8) goto L4e
            long r20 = r6 & r18
            int r20 = (r20 > r16 ? 1 : (r20 == r16 ? 0 : -1))
            if (r20 >= 0) goto L46
            int r20 = r15 << 3
            int r20 = r20 + r9
            r20 = r2[r20]
            r21 = r10
            r10 = r20
            kotlinx.coroutines.Job r10 = (kotlinx.coroutines.Job) r10
            r10.cancel(r5)
            goto L48
        L46:
            r21 = r10
        L48:
            long r6 = r6 >> r13
            int r9 = r9 + 1
            r10 = r21
            goto L2e
        L4e:
            r21 = r10
            if (r8 != r13) goto L62
            goto L55
        L53:
            r21 = r10
        L55:
            if (r15 == r4) goto L62
            int r15 = r15 + 1
            r10 = r21
            goto L1a
        L5c:
            r21 = r10
            r16 = 128(0x80, double:6.3E-322)
            r18 = 255(0xff, double:1.26E-321)
        L62:
            r1.clear()
            androidx.collection.MutableLongObjectMap r0 = r0.doubleKeyClickStates
            java.lang.Object[] r1 = r0.values
            long[] r2 = r0.metadata
            int r3 = r2.length
            int r3 = r3 + (-2)
            if (r3 < 0) goto La3
            r4 = r14
        L71:
            r6 = r2[r4]
            long r8 = ~r6
            long r8 = r8 << r21
            long r8 = r8 & r6
            long r8 = r8 & r11
            int r8 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            if (r8 == 0) goto L9e
            int r8 = r4 - r3
            int r8 = ~r8
            int r8 = r8 >>> 31
            int r8 = 8 - r8
            r9 = r14
        L84:
            if (r9 >= r8) goto L9c
            long r22 = r6 & r18
            int r10 = (r22 > r16 ? 1 : (r22 == r16 ? 0 : -1))
            if (r10 >= 0) goto L98
            int r10 = r4 << 3
            int r10 = r10 + r9
            r10 = r1[r10]
            androidx.compose.foundation.CombinedClickableNode$DoubleKeyClickState r10 = (androidx.compose.foundation.CombinedClickableNode.DoubleKeyClickState) r10
            kotlinx.coroutines.StandaloneCoroutine r10 = r10.job
            r10.cancel(r5)
        L98:
            long r6 = r6 >> r13
            int r9 = r9 + 1
            goto L84
        L9c:
            if (r8 != r13) goto La3
        L9e:
            if (r4 == r3) goto La3
            int r4 = r4 + 1
            goto L71
        La3:
            r0.clear()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.CombinedClickableNode.resetKeyPressState():void");
    }
}
