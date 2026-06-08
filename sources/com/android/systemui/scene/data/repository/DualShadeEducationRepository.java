package com.android.systemui.scene.data.repository;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import androidx.compose.ui.unit.IntRect;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.datastore.preferences.core.Preferences$Key;
import com.android.systemui.common.data.datastore.DataStoreWrapper;
import com.android.systemui.common.data.datastore.DataStoreWrapperFactoryImpl;
import com.android.systemui.common.data.datastore.DataStoreWrapperImpl;
import com.android.systemui.common.data.datastore.DataStoreWrapperImpl$special$$inlined$map$1;
import com.android.systemui.scene.data.model.DualShadeEducationImpressionModel;
import com.android.systemui.scene.shared.model.DualShadeEducationElement;
import java.lang.invoke.VarHandle;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DualShadeEducationRepository {
    public final SnapshotStateMap _elementBounds;
    public final CoroutineScope backgroundScope;
    public DataStoreWrapperImpl dataStore;
    public Job dataStoreJob;
    public final DataStoreWrapperFactoryImpl dataStoreWrapperFactory;
    public final ParcelableSnapshotMutableState impressions$delegate = SnapshotStateKt.mutableStateOf$default(new DualShadeEducationImpressionModel(false, false, false, false));

    /* JADX INFO: renamed from: com.android.systemui.scene.data.repository.DualShadeEducationRepository$activateFor$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return DualShadeEducationRepository.this.activateFor(0, this);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.scene.data.repository.DualShadeEducationRepository$activateFor$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ DataStoreWrapper $newDataStore;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(DataStoreWrapper dataStoreWrapper, Continuation continuation) {
            super(2, continuation);
            this.$newDataStore = dataStoreWrapper;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = DualShadeEducationRepository.this.new AnonymousClass2(this.$newDataStore, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            Unit unit = Unit.INSTANCE;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return unit;
            }
            ResultKt.throwOnFailure(obj);
            DualShadeEducationRepository dualShadeEducationRepository = DualShadeEducationRepository.this;
            DataStoreWrapper dataStoreWrapper = this.$newDataStore;
            DualShadeEducationRepository$activateFor$2$$ExternalSyntheticLambda0 dualShadeEducationRepository$activateFor$2$$ExternalSyntheticLambda0 = new DualShadeEducationRepository$activateFor$2$$ExternalSyntheticLambda0();
            dualShadeEducationRepository$activateFor$2$$ExternalSyntheticLambda0.f$0 = coroutineScope;
            dualShadeEducationRepository$activateFor$2$$ExternalSyntheticLambda0.f$1 = dualShadeEducationRepository;
            VarHandle.storeStoreFence();
            this.L$0 = null;
            this.label = 1;
            dualShadeEducationRepository.getClass();
            DataStoreWrapperImpl$special$$inlined$map$1 dataStoreWrapperImpl$special$$inlined$map$1 = ((DataStoreWrapperImpl) dataStoreWrapper).data;
            DualShadeEducationRepository$repeatWhenPrefsChange$2 dualShadeEducationRepository$repeatWhenPrefsChange$2 = new DualShadeEducationRepository$repeatWhenPrefsChange$2();
            dualShadeEducationRepository$repeatWhenPrefsChange$2.$receiver = dualShadeEducationRepository$activateFor$2$$ExternalSyntheticLambda0;
            VarHandle.storeStoreFence();
            Object objCollect = dataStoreWrapperImpl$special$$inlined$map$1.collect(dualShadeEducationRepository$repeatWhenPrefsChange$2, this);
            if (objCollect != coroutineSingletons) {
                objCollect = unit;
            }
            return objCollect == coroutineSingletons ? coroutineSingletons : unit;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.scene.data.repository.DualShadeEducationRepository$persist$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C07452 extends SuspendLambda implements Function2 {
        final /* synthetic */ Preferences$Key $key;
        final /* synthetic */ boolean $value;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C07452(Preferences$Key preferences$Key, boolean z, Continuation continuation) {
            super(2, continuation);
            this.$key = preferences$Key;
            this.$value = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return DualShadeEducationRepository.this.new C07452(this.$key, this.$value, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C07452) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DataStoreWrapperImpl dataStoreWrapperImpl = DualShadeEducationRepository.this.dataStore;
                if (dataStoreWrapperImpl == null) {
                    throw new IllegalStateException("Cannot persist values to a null data store. Call activateFor before doing so");
                }
                Preferences$Key preferences$Key = this.$key;
                boolean z = this.$value;
                DualShadeEducationRepository$persist$2$$ExternalSyntheticLambda0 dualShadeEducationRepository$persist$2$$ExternalSyntheticLambda0 = new DualShadeEducationRepository$persist$2$$ExternalSyntheticLambda0();
                dualShadeEducationRepository$persist$2$$ExternalSyntheticLambda0.f$0 = preferences$Key;
                dualShadeEducationRepository$persist$2$$ExternalSyntheticLambda0.f$1 = z;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (dataStoreWrapperImpl.edit(dualShadeEducationRepository$persist$2$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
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

    public DualShadeEducationRepository(CoroutineScope coroutineScope, DataStoreWrapperFactoryImpl dataStoreWrapperFactoryImpl) {
        this.backgroundScope = coroutineScope;
        this.dataStoreWrapperFactory = dataStoreWrapperFactoryImpl;
        DualShadeEducationElement dualShadeEducationElement = DualShadeEducationElement.Notifications;
        IntRect intRect = IntRect.Zero;
        Pair[] pairArr = {new Pair(dualShadeEducationElement, intRect), new Pair(DualShadeEducationElement.QuickSettings, intRect)};
        SnapshotStateMap snapshotStateMap = new SnapshotStateMap();
        snapshotStateMap.putAll(MapsKt.toMap(pairArr));
        this._elementBounds = snapshotStateMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object activateFor(int r5, kotlin.coroutines.jvm.internal.ContinuationImpl r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.android.systemui.scene.data.repository.DualShadeEducationRepository.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.scene.data.repository.DualShadeEducationRepository$activateFor$1 r0 = (com.android.systemui.scene.data.repository.DualShadeEducationRepository.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.scene.data.repository.DualShadeEducationRepository$activateFor$1 r0 = new com.android.systemui.scene.data.repository.DualShadeEducationRepository$activateFor$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            int r5 = r0.I$0
            kotlin.ResultKt.throwOnFailure(r6)
            goto L43
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlinx.coroutines.Job r6 = r4.dataStoreJob
            if (r6 == 0) goto L43
            r0.I$0 = r5
            r0.label = r3
            java.lang.Object r6 = kotlinx.coroutines.JobKt.cancelAndJoin(r6, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            kotlinx.coroutines.CoroutineScope r6 = r4.backgroundScope
            kotlin.coroutines.CoroutineContext r0 = r6.getCoroutineContext()
            kotlin.coroutines.CoroutineContext r6 = r6.getCoroutineContext()
            kotlinx.coroutines.Job$Key r1 = kotlinx.coroutines.Job.Key.$$INSTANCE
            kotlin.coroutines.CoroutineContext$Element r6 = r6.get(r1)
            kotlinx.coroutines.Job r6 = (kotlinx.coroutines.Job) r6
            kotlinx.coroutines.JobImpl r2 = new kotlinx.coroutines.JobImpl
            r2.<init>(r6)
            kotlin.coroutines.CoroutineContext r6 = r0.plus(r2)
            kotlinx.coroutines.internal.ContextScope r6 = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(r6)
            kotlin.coroutines.CoroutineContext r0 = r6.coroutineContext
            kotlin.coroutines.CoroutineContext$Element r0 = r0.get(r1)
            kotlinx.coroutines.Job r0 = (kotlinx.coroutines.Job) r0
            r4.dataStoreJob = r0
            com.android.systemui.common.data.datastore.DataStoreWrapperImpl r0 = new com.android.systemui.common.data.datastore.DataStoreWrapperImpl
            androidx.datastore.core.handlers.ReplaceFileCorruptionHandler r1 = new androidx.datastore.core.handlers.ReplaceFileCorruptionHandler
            com.android.systemui.common.data.datastore.DataStoreWrapperFactoryImpl$$ExternalSyntheticLambda0 r2 = new com.android.systemui.common.data.datastore.DataStoreWrapperFactoryImpl$$ExternalSyntheticLambda0
            r2.<init>()
            r1.<init>(r2)
            com.android.systemui.common.data.datastore.DataStoreWrapperFactoryImpl$$ExternalSyntheticLambda1 r2 = new com.android.systemui.common.data.datastore.DataStoreWrapperFactoryImpl$$ExternalSyntheticLambda1
            r2.<init>()
            com.android.systemui.common.data.datastore.DataStoreWrapperFactoryImpl r3 = r4.dataStoreWrapperFactory
            r2.f$0 = r3
            r2.f$2 = r5
            java.lang.invoke.VarHandle.storeStoreFence()
            androidx.datastore.preferences.core.PreferenceDataStore r5 = androidx.datastore.preferences.core.PreferenceDataStoreFactory.create$default(r1, r6, r2)
            r0.<init>()
            r0.dataStore = r5
            androidx.datastore.core.DataStore r5 = r5.delegate
            kotlinx.coroutines.flow.Flow r5 = r5.getData()
            com.android.systemui.common.data.datastore.DataStoreWrapperImpl$special$$inlined$map$1 r1 = new com.android.systemui.common.data.datastore.DataStoreWrapperImpl$special$$inlined$map$1
            r1.<init>()
            r1.$this_unsafeTransform$inlined = r5
            r1.this$0 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            r0.data = r1
            java.lang.invoke.VarHandle.storeStoreFence()
            r4.dataStore = r0
            com.android.systemui.scene.data.repository.DualShadeEducationRepository$activateFor$2 r5 = new com.android.systemui.scene.data.repository.DualShadeEducationRepository$activateFor$2
            r1 = 0
            r5.<init>(r0, r1)
            r4 = 3
            kotlinx.coroutines.BuildersKt.launch$default(r6, r1, r1, r5, r4)
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.scene.data.repository.DualShadeEducationRepository.activateFor(int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final Object persist(Preferences$Key preferences$Key, SuspendLambda suspendLambda) throws Throwable {
        Object objWithContext = BuildersKt.withContext(this.backgroundScope.getCoroutineContext(), new C07452(preferences$Key, true, null), suspendLambda);
        return objWithContext == CoroutineSingletons.COROUTINE_SUSPENDED ? objWithContext : Unit.INSTANCE;
    }
}
