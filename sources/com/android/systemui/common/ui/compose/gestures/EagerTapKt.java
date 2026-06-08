package com.android.systemui.common.ui.compose.gestures;

import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl;
import com.android.systemui.qs.panels.ui.compose.selection.MutableSelectionStateKt$selectableTile$1$1$$ExternalSyntheticLambda0;
import com.android.systemui.qs.panels.ui.compose.selection.MutableSelectionStateKt$selectableTile$1$1$$ExternalSyntheticLambda1;
import com.android.systemui.qs.panels.ui.compose.selection.MutableSelectionStateKt$selectableTile$1$1$$ExternalSyntheticLambda2;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class EagerTapKt {

    /* JADX INFO: renamed from: com.android.systemui.common.ui.compose.gestures.EagerTapKt$detectEagerTapGestures$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function0 $doubleTapEnabled;
        final /* synthetic */ MutableInteractionSource $interactionSource;
        final /* synthetic */ Function1 $onDoubleTap;
        final /* synthetic */ Function0 $onTap;
        final /* synthetic */ PointerInputScope $this_detectEagerTapGestures;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.common.ui.compose.gestures.EagerTapKt$detectEagerTapGestures$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2 {
            final /* synthetic */ Function0 $doubleTapEnabled;
            final /* synthetic */ MutableInteractionSource $interactionSource;
            final /* synthetic */ Function1 $onDoubleTap;
            final /* synthetic */ Function0 $onTap;
            private /* synthetic */ Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            boolean Z$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(MutableInteractionSource mutableInteractionSource, Function0 function0, Function0 function02, Function1 function1, Continuation continuation) {
                super(continuation);
                this.$interactionSource = mutableInteractionSource;
                this.$doubleTapEnabled = function0;
                this.$onTap = function02;
                this.$onDoubleTap = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$interactionSource, this.$doubleTapEnabled, this.$onTap, this.$onDoubleTap, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Removed duplicated region for block: B:38:0x00ac A[Catch: all -> 0x0058, TRY_LEAVE, TryCatch #2 {all -> 0x0058, blocks: (B:21:0x0054, B:36:0x00a8, B:38:0x00ac), top: B:76:0x0054 }] */
            /* JADX WARN: Removed duplicated region for block: B:45:0x00e4 A[Catch: all -> 0x0046, TRY_LEAVE, TryCatch #1 {all -> 0x0046, blocks: (B:16:0x0041, B:43:0x00e0, B:45:0x00e4, B:40:0x00c2, B:25:0x005d, B:31:0x0070, B:28:0x0064), top: B:74:0x000d }] */
            /* JADX WARN: Removed duplicated region for block: B:52:0x0110 A[Catch: all -> 0x002c, TRY_LEAVE, TryCatch #3 {all -> 0x002c, blocks: (B:9:0x0027, B:50:0x010c, B:52:0x0110), top: B:78:0x0027 }] */
            /* JADX WARN: Removed duplicated region for block: B:57:0x0130  */
            /* JADX WARN: Removed duplicated region for block: B:59:0x0134  */
            /* JADX WARN: Removed duplicated region for block: B:61:0x0142  */
            /* JADX WARN: Removed duplicated region for block: B:68:0x0158  */
            /* JADX WARN: Removed duplicated region for block: B:70:0x0166  */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r12) throws java.lang.Throwable {
                /*
                    Method dump skipped, instruction units count: 371
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.common.ui.compose.gestures.EagerTapKt.AnonymousClass2.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(PointerInputScope pointerInputScope, MutableInteractionSource mutableInteractionSource, Function0 function0, Function0 function02, Function1 function1, Continuation continuation) {
            super(2, continuation);
            this.$this_detectEagerTapGestures = pointerInputScope;
            this.$interactionSource = mutableInteractionSource;
            this.$doubleTapEnabled = function0;
            this.$onTap = function02;
            this.$onDoubleTap = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$this_detectEagerTapGestures, this.$interactionSource, this.$doubleTapEnabled, this.$onTap, this.$onDoubleTap, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                PointerInputScope pointerInputScope = this.$this_detectEagerTapGestures;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$interactionSource, this.$doubleTapEnabled, this.$onTap, this.$onDoubleTap, null);
                this.label = 1;
                if (ForEachGestureKt.awaitEachGesture(pointerInputScope, anonymousClass1, this) == coroutineSingletons) {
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

    public static final Object detectEagerTapGestures(PointerInputScope pointerInputScope, MutableInteractionSource mutableInteractionSource, MutableSelectionStateKt$selectableTile$1$1$$ExternalSyntheticLambda0 mutableSelectionStateKt$selectableTile$1$1$$ExternalSyntheticLambda0, MutableSelectionStateKt$selectableTile$1$1$$ExternalSyntheticLambda1 mutableSelectionStateKt$selectableTile$1$1$$ExternalSyntheticLambda1, MutableSelectionStateKt$selectableTile$1$1$$ExternalSyntheticLambda2 mutableSelectionStateKt$selectableTile$1$1$$ExternalSyntheticLambda2, Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(continuation, new AnonymousClass2(pointerInputScope, mutableInteractionSource, mutableSelectionStateKt$selectableTile$1$1$$ExternalSyntheticLambda0, mutableSelectionStateKt$selectableTile$1$1$$ExternalSyntheticLambda2, mutableSelectionStateKt$selectableTile$1$1$$ExternalSyntheticLambda1, null));
        return objCoroutineScope == CoroutineSingletons.COROUTINE_SUSPENDED ? objCoroutineScope : Unit.INSTANCE;
    }
}
