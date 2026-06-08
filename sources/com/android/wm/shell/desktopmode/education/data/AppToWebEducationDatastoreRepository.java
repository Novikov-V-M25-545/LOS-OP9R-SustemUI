package com.android.wm.shell.desktopmode.education.data;

import androidx.constraintlayout.widget.ConstraintSet;
import androidx.datastore.core.DataStore;
import com.android.wm.shell.desktopmode.education.data.WindowingEducationProto;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AppToWebEducationDatastoreRepository {
    public final DataStore dataStore;
    public final FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1 dataStoreFlow;

    /* JADX INFO: renamed from: com.android.wm.shell.desktopmode.education.data.AppToWebEducationDatastoreRepository$updateEducationShownCount$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return AppToWebEducationDatastoreRepository.this.updateEducationShownCount(this);
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.desktopmode.education.data.AppToWebEducationDatastoreRepository$updateEducationShownCount$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ WindowingEducationProto.AppToWebEducation.Builder $currentAppHandleProto;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(WindowingEducationProto.AppToWebEducation.Builder builder, Continuation continuation) {
            super(2, continuation);
            this.$currentAppHandleProto = builder;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$currentAppHandleProto, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((WindowingEducationProto) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            WindowingEducationProto windowingEducationProto = (WindowingEducationProto) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            WindowingEducationProto.Builder builder = (WindowingEducationProto.Builder) windowingEducationProto.toBuilder();
            WindowingEducationProto.AppToWebEducation.Builder builder2 = this.$currentAppHandleProto;
            builder.copyOnWrite();
            WindowingEducationProto.m2634$$Nest$msetAppToWebEducation((WindowingEducationProto) builder.instance, (WindowingEducationProto.AppToWebEducation) builder2.build());
            return builder.build();
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.desktopmode.education.data.AppToWebEducationDatastoreRepository$updateFeatureUsedTimestampMillis$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C08742 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $isViewed;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C08742(boolean z, Continuation continuation) {
            super(2, continuation);
            this.$isViewed = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C08742 c08742 = new C08742(this.$isViewed, continuation);
            c08742.L$0 = obj;
            return c08742;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C08742) create((WindowingEducationProto) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            WindowingEducationProto windowingEducationProto = (WindowingEducationProto) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (!this.$isViewed) {
                WindowingEducationProto.Builder builder = (WindowingEducationProto.Builder) windowingEducationProto.toBuilder();
                builder.copyOnWrite();
                WindowingEducationProto.m2633$$Nest$mclearFeatureUsedTimestampMillis((WindowingEducationProto) builder.instance);
                return (WindowingEducationProto) builder.build();
            }
            WindowingEducationProto.Builder builder2 = (WindowingEducationProto.Builder) windowingEducationProto.toBuilder();
            long jCurrentTimeMillis = System.currentTimeMillis();
            builder2.copyOnWrite();
            WindowingEducationProto.m2635$$Nest$msetFeatureUsedTimestampMillis((WindowingEducationProto) builder2.instance, jCurrentTimeMillis);
            return (WindowingEducationProto) builder2.build();
        }
    }

    public AppToWebEducationDatastoreRepository(DataStore dataStore) {
        this.dataStore = dataStore;
        this.dataStoreFlow = FlowKt.m2681catch(dataStore.getData(), new AppToWebEducationDatastoreRepository$dataStoreFlow$1(3, null));
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0079, code lost:
    
        if (r8.dataStore.updateData(r0, r2) == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object updateEducationShownCount(kotlin.coroutines.jvm.internal.ContinuationImpl r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof com.android.wm.shell.desktopmode.education.data.AppToWebEducationDatastoreRepository.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r9
            com.android.wm.shell.desktopmode.education.data.AppToWebEducationDatastoreRepository$updateEducationShownCount$1 r0 = (com.android.wm.shell.desktopmode.education.data.AppToWebEducationDatastoreRepository.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.wm.shell.desktopmode.education.data.AppToWebEducationDatastoreRepository$updateEducationShownCount$1 r0 = new com.android.wm.shell.desktopmode.education.data.AppToWebEducationDatastoreRepository$updateEducationShownCount$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r8 = r0.L$0
            com.android.wm.shell.desktopmode.education.data.WindowingEducationProto$AppToWebEducation$Builder r8 = (com.android.wm.shell.desktopmode.education.data.WindowingEducationProto.AppToWebEducation.Builder) r8
            kotlin.ResultKt.throwOnFailure(r9)
            goto L7c
        L2e:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L36:
            kotlin.ResultKt.throwOnFailure(r9)
            goto L48
        L3a:
            kotlin.ResultKt.throwOnFailure(r9)
            r0.label = r4
            kotlinx.coroutines.flow.FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1 r9 = r8.dataStoreFlow
            java.lang.Object r9 = kotlinx.coroutines.flow.FlowKt.first(r0, r9)
            if (r9 != r1) goto L48
            goto L7b
        L48:
            com.android.wm.shell.desktopmode.education.data.WindowingEducationProto r9 = (com.android.wm.shell.desktopmode.education.data.WindowingEducationProto) r9
            com.android.wm.shell.desktopmode.education.data.WindowingEducationProto$AppToWebEducation r9 = r9.getAppToWebEducation()
            com.google.protobuf.GeneratedMessageLite$Builder r9 = r9.toBuilder()
            com.android.wm.shell.desktopmode.education.data.WindowingEducationProto$AppToWebEducation$Builder r9 = (com.android.wm.shell.desktopmode.education.data.WindowingEducationProto.AppToWebEducation.Builder) r9
            com.google.protobuf.GeneratedMessageLite r2 = r9.instance
            com.android.wm.shell.desktopmode.education.data.WindowingEducationProto$AppToWebEducation r2 = (com.android.wm.shell.desktopmode.education.data.WindowingEducationProto.AppToWebEducation) r2
            long r4 = r2.getEducationShownCount()
            r6 = 1
            long r4 = r4 + r6
            r9.copyOnWrite()
            com.google.protobuf.GeneratedMessageLite r2 = r9.instance
            com.android.wm.shell.desktopmode.education.data.WindowingEducationProto$AppToWebEducation r2 = (com.android.wm.shell.desktopmode.education.data.WindowingEducationProto.AppToWebEducation) r2
            com.android.wm.shell.desktopmode.education.data.WindowingEducationProto.AppToWebEducation.m2636$$Nest$msetEducationShownCount(r2, r4)
            com.android.wm.shell.desktopmode.education.data.AppToWebEducationDatastoreRepository$updateEducationShownCount$2 r2 = new com.android.wm.shell.desktopmode.education.data.AppToWebEducationDatastoreRepository$updateEducationShownCount$2
            r4 = 0
            r2.<init>(r9, r4)
            r0.L$0 = r4
            r0.label = r3
            androidx.datastore.core.DataStore r8 = r8.dataStore
            java.lang.Object r8 = r8.updateData(r0, r2)
            if (r8 != r1) goto L7c
        L7b:
            return r1
        L7c:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.education.data.AppToWebEducationDatastoreRepository.updateEducationShownCount(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final Object updateFeatureUsedTimestampMillis(Continuation continuation) {
        Object objUpdateData = this.dataStore.updateData(continuation, new C08742(true, null));
        return objUpdateData == CoroutineSingletons.COROUTINE_SUSPENDED ? objUpdateData : Unit.INSTANCE;
    }
}
