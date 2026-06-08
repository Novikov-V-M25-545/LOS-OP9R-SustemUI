package com.android.systemui.biometrics.data.repository;

import androidx.constraintlayout.widget.ConstraintSet;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PromptRepositoryImpl$special$$inlined$map$1 implements Flow {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object $this_unsafeTransform$inlined;

    /* JADX INFO: renamed from: com.android.systemui.biometrics.data.repository.PromptRepositoryImpl$special$$inlined$map$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;

        /* JADX INFO: renamed from: com.android.systemui.biometrics.data.repository.PromptRepositoryImpl$special$$inlined$map$1$2$1, reason: invalid class name */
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

        /* JADX WARN: Code restructure failed: missing block: B:26:0x0088, code lost:
        
            r2 = new com.android.systemui.biometrics.shared.model.FallbackOptionModel();
            r2.text = r4;
            r2.iconType = r5;
            java.lang.invoke.VarHandle.storeStoreFence();
            r11.add(r2);
         */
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
        public final java.lang.Object emit(java.lang.Object r10, kotlin.coroutines.Continuation r11) {
            /*
                r9 = this;
                boolean r0 = r11 instanceof com.android.systemui.biometrics.data.repository.PromptRepositoryImpl$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r11
                com.android.systemui.biometrics.data.repository.PromptRepositoryImpl$special$$inlined$map$1$2$1 r0 = (com.android.systemui.biometrics.data.repository.PromptRepositoryImpl$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.biometrics.data.repository.PromptRepositoryImpl$special$$inlined$map$1$2$1 r0 = new com.android.systemui.biometrics.data.repository.PromptRepositoryImpl$special$$inlined$map$1$2$1
                r0.<init>(r11)
            L18:
                java.lang.Object r11 = r0.result
                kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L38
                if (r2 != r3) goto L30
                java.lang.Object r9 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r9 = (kotlinx.coroutines.flow.FlowCollector) r9
                java.lang.Object r9 = r0.L$1
                com.android.systemui.biometrics.data.repository.PromptRepositoryImpl$special$$inlined$map$1$2$1 r9 = (com.android.systemui.biometrics.data.repository.PromptRepositoryImpl$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r9
                kotlin.ResultKt.throwOnFailure(r11)
                goto Lb7
            L30:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L38:
                kotlin.ResultKt.throwOnFailure(r11)
                kotlinx.coroutines.flow.FlowCollector r9 = r9.$this_unsafeFlow
                android.hardware.biometrics.PromptInfo r10 = (android.hardware.biometrics.PromptInfo) r10
                if (r10 == 0) goto La0
                java.util.List r10 = r10.getFallbackOptions()
                if (r10 == 0) goto La0
                java.util.ArrayList r11 = new java.util.ArrayList
                r2 = 10
                int r2 = kotlin.collections.CollectionsKt__IterablesKt.collectionSizeOrDefault(r10, r2)
                r11.<init>(r2)
                java.util.Iterator r10 = r10.iterator()
            L56:
                boolean r2 = r10.hasNext()
                if (r2 == 0) goto La2
                java.lang.Object r2 = r10.next()
                android.hardware.biometrics.FallbackOption r2 = (android.hardware.biometrics.FallbackOption) r2
                java.lang.CharSequence r4 = r2.getText()
                kotlin.enums.EnumEntries r5 = com.android.systemui.biometrics.shared.model.IconType.$ENTRIES
                kotlin.collections.AbstractList r5 = (kotlin.collections.AbstractList) r5
                r5.getClass()
                kotlin.collections.AbstractList$IteratorImpl r6 = new kotlin.collections.AbstractList$IteratorImpl
                r6.<init>()
            L72:
                boolean r5 = r6.hasNext()
                if (r5 == 0) goto L98
                java.lang.Object r5 = r6.next()
                com.android.systemui.biometrics.shared.model.IconType r5 = (com.android.systemui.biometrics.shared.model.IconType) r5
                int r7 = r5.ordinal()
                int r8 = r2.getIconType()
                if (r7 != r8) goto L72
                com.android.systemui.biometrics.shared.model.FallbackOptionModel r2 = new com.android.systemui.biometrics.shared.model.FallbackOptionModel
                r2.<init>()
                r2.text = r4
                r2.iconType = r5
                java.lang.invoke.VarHandle.storeStoreFence()
                r11.add(r2)
                goto L56
            L98:
                java.util.NoSuchElementException r9 = new java.util.NoSuchElementException
                java.lang.String r10 = "Collection contains no element matching the predicate."
                r9.<init>(r10)
                throw r9
            La0:
                kotlin.collections.EmptyList r11 = kotlin.collections.EmptyList.INSTANCE
            La2:
                r10 = 0
                r0.L$0 = r10
                r0.L$1 = r10
                r0.L$2 = r10
                r0.L$3 = r10
                r10 = 0
                r0.I$0 = r10
                r0.label = r3
                java.lang.Object r9 = r9.emit(r11, r0)
                if (r9 != r1) goto Lb7
                return r1
            Lb7:
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.biometrics.data.repository.PromptRepositoryImpl$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public /* synthetic */ PromptRepositoryImpl$special$$inlined$map$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                ReadonlyStateFlow readonlyStateFlow = (ReadonlyStateFlow) this.$this_unsafeTransform$inlined;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect = readonlyStateFlow.$$delegate_0.collect(anonymousClass2, continuation);
                return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.INSTANCE;
            default:
                StateFlowImpl stateFlowImpl = (StateFlowImpl) this.$this_unsafeTransform$inlined;
                PromptRepositoryImpl$special$$inlined$map$3$2 promptRepositoryImpl$special$$inlined$map$3$2 = new PromptRepositoryImpl$special$$inlined$map$3$2();
                promptRepositoryImpl$special$$inlined$map$3$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                stateFlowImpl.collect(promptRepositoryImpl$special$$inlined$map$3$2, continuation);
                return CoroutineSingletons.COROUTINE_SUSPENDED;
        }
    }
}
