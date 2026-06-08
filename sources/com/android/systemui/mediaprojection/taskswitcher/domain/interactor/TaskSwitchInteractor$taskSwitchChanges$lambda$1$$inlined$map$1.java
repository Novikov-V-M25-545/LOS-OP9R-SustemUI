package com.android.systemui.mediaprojection.taskswitcher.domain.interactor;

import android.app.ActivityManager;
import androidx.constraintlayout.widget.ConstraintSet;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.ReadonlySharedFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TaskSwitchInteractor$taskSwitchChanges$lambda$1$$inlined$map$1 implements Flow {
    public /* synthetic */ ActivityManager.RunningTaskInfo $projectedTask$inlined;
    public /* synthetic */ ReadonlySharedFlow $this_unsafeTransform$inlined;
    public /* synthetic */ TaskSwitchInteractor this$0;

    /* JADX INFO: renamed from: com.android.systemui.mediaprojection.taskswitcher.domain.interactor.TaskSwitchInteractor$taskSwitchChanges$lambda$1$$inlined$map$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ ActivityManager.RunningTaskInfo $projectedTask$inlined;
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ TaskSwitchInteractor this$0;

        /* JADX INFO: renamed from: com.android.systemui.mediaprojection.taskswitcher.domain.interactor.TaskSwitchInteractor$taskSwitchChanges$lambda$1$$inlined$map$1$2$1, reason: invalid class name */
        public final class AnonymousClass1 extends ContinuationImpl {
            int I$0;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            int label;
            /* synthetic */ Object result;

            public AnonymousClass1(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
                return AnonymousClass2.this.emit(null, this);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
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
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
            /*
                r5 = this;
                boolean r0 = r7 instanceof com.android.systemui.mediaprojection.taskswitcher.domain.interactor.TaskSwitchInteractor$taskSwitchChanges$lambda$1$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r7
                com.android.systemui.mediaprojection.taskswitcher.domain.interactor.TaskSwitchInteractor$taskSwitchChanges$lambda$1$$inlined$map$1$2$1 r0 = (com.android.systemui.mediaprojection.taskswitcher.domain.interactor.TaskSwitchInteractor$taskSwitchChanges$lambda$1$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.mediaprojection.taskswitcher.domain.interactor.TaskSwitchInteractor$taskSwitchChanges$lambda$1$$inlined$map$1$2$1 r0 = new com.android.systemui.mediaprojection.taskswitcher.domain.interactor.TaskSwitchInteractor$taskSwitchChanges$lambda$1$$inlined$map$1$2$1
                r0.<init>(r7)
            L18:
                java.lang.Object r7 = r0.result
                kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L37
                if (r2 != r3) goto L2f
                java.lang.Object r5 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r5 = (kotlinx.coroutines.flow.FlowCollector) r5
                java.lang.Object r5 = r0.L$1
                com.android.systemui.mediaprojection.taskswitcher.domain.interactor.TaskSwitchInteractor$taskSwitchChanges$lambda$1$$inlined$map$1$2$1 r5 = (com.android.systemui.mediaprojection.taskswitcher.domain.interactor.TaskSwitchInteractor$taskSwitchChanges$lambda$1$$inlined$map$1.AnonymousClass2.AnonymousClass1) r5
                kotlin.ResultKt.throwOnFailure(r7)
                goto L8a
            L2f:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L37:
                kotlin.ResultKt.throwOnFailure(r7)
                kotlinx.coroutines.flow.FlowCollector r7 = r5.$this_unsafeFlow
                android.app.ActivityManager$RunningTaskInfo r6 = (android.app.ActivityManager.RunningTaskInfo) r6
                com.android.systemui.mediaprojection.taskswitcher.domain.interactor.TaskSwitchInteractor r2 = r5.this$0
                android.app.ActivityManager$RunningTaskInfo r4 = r5.$projectedTask$inlined
                r2.getClass()
                int r2 = r4.taskId
                int r4 = r6.taskId
                if (r2 == r4) goto L73
                android.content.Intent r2 = r6.baseIntent
                java.lang.String r4 = "android.intent.category.HOME"
                boolean r2 = r2.hasCategory(r4)
                if (r2 == 0) goto L64
                android.content.Intent r2 = r6.baseIntent
                java.lang.String r2 = r2.getAction()
                java.lang.String r4 = "android.intent.action.MAIN"
                boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r4)
                if (r2 == 0) goto L64
                goto L73
            L64:
                com.android.systemui.mediaprojection.taskswitcher.domain.model.TaskSwitchState$TaskSwitched r2 = new com.android.systemui.mediaprojection.taskswitcher.domain.model.TaskSwitchState$TaskSwitched
                android.app.ActivityManager$RunningTaskInfo r5 = r5.$projectedTask$inlined
                r2.<init>()
                r2.projectedTask = r5
                r2.foregroundTask = r6
                java.lang.invoke.VarHandle.storeStoreFence()
                goto L75
            L73:
                com.android.systemui.mediaprojection.taskswitcher.domain.model.TaskSwitchState$TaskUnchanged r2 = com.android.systemui.mediaprojection.taskswitcher.domain.model.TaskSwitchState.TaskUnchanged.INSTANCE
            L75:
                r5 = 0
                r0.L$0 = r5
                r0.L$1 = r5
                r0.L$2 = r5
                r0.L$3 = r5
                r5 = 0
                r0.I$0 = r5
                r0.label = r3
                java.lang.Object r5 = r7.emit(r2, r0)
                if (r5 != r1) goto L8a
                return r1
            L8a:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.mediaprojection.taskswitcher.domain.interactor.TaskSwitchInteractor$taskSwitchChanges$lambda$1$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        ReadonlySharedFlow readonlySharedFlow = this.$this_unsafeTransform$inlined;
        TaskSwitchInteractor taskSwitchInteractor = this.this$0;
        ActivityManager.RunningTaskInfo runningTaskInfo = this.$projectedTask$inlined;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        anonymousClass2.this$0 = taskSwitchInteractor;
        anonymousClass2.$projectedTask$inlined = runningTaskInfo;
        VarHandle.storeStoreFence();
        Object objCollect = readonlySharedFlow.$$delegate_0.collect(anonymousClass2, continuation);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.INSTANCE;
    }
}
