package com.android.systemui.inputdevice.tutorial.data.repository;

import android.content.Context;
import androidx.compose.foundation.text.input.TextUndoManager$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.datastore.core.DataStoreFactory;
import androidx.datastore.core.FileStorage;
import androidx.datastore.core.handlers.ReplaceFileCorruptionHandler;
import androidx.datastore.preferences.PreferenceDataStoreDelegateKt$$ExternalSyntheticLambda0;
import androidx.datastore.preferences.PreferenceDataStoreSingletonDelegate;
import androidx.datastore.preferences.PreferenceDataStoreSingletonDelegate$$ExternalSyntheticLambda0;
import androidx.datastore.preferences.core.MutablePreferences;
import androidx.datastore.preferences.core.PreferenceDataStore;
import androidx.datastore.preferences.core.PreferenceDataStoreFactory$$ExternalSyntheticLambda0;
import androidx.datastore.preferences.core.Preferences$Key;
import androidx.datastore.preferences.core.PreferencesFileSerializer;
import androidx.datastore.preferences.core.PreferencesKt;
import com.android.systemui.inputdevice.tutorial.data.model.DeviceSchedulerInfo;
import java.lang.invoke.VarHandle;
import java.time.Instant;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.PropertyReference2Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TutorialSchedulerRepository {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    public final Context applicationContext;
    public final PreferenceDataStoreSingletonDelegate dataStore$delegate;

    /* JADX INFO: renamed from: com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository$clear$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(2, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass2 anonymousClass2 = (AnonymousClass2) create((MutablePreferences) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass2.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MutablePreferences mutablePreferences = (MutablePreferences) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            mutablePreferences.checkNotFrozen$datastore_preferences_core();
            mutablePreferences.preferencesMap.clear();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository$getFirstConnectionTime$1, reason: invalid class name */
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
            return TutorialSchedulerRepository.this.getFirstConnectionTime(null, this);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository$getNotifiedTime$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C06561 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C06561(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return TutorialSchedulerRepository.this.getNotifiedTime(null, this);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository$getScheduledTutorialLaunchTime$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C06571 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C06571(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return TutorialSchedulerRepository.this.getScheduledTutorialLaunchTime(null, this);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository$isNotified$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C06581 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C06581(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return TutorialSchedulerRepository.this.isNotified(null, this);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository$updateData$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C06592 extends SuspendLambda implements Function2 {
        final /* synthetic */ Preferences$Key $key;
        final /* synthetic */ Object $value;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06592(Preferences$Key preferences$Key, Object obj, Continuation continuation) {
            super(2, continuation);
            this.$key = preferences$Key;
            this.$value = obj;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C06592 c06592 = new C06592(this.$key, this.$value, continuation);
            c06592.L$0 = obj;
            return c06592;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            C06592 c06592 = (C06592) create((MutablePreferences) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            c06592.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MutablePreferences mutablePreferences = (MutablePreferences) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            mutablePreferences.setUnchecked$datastore_preferences_core(this.$key, this.$value);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository$wasEverConnected$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C06601 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C06601(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return TutorialSchedulerRepository.this.wasEverConnected(null, this);
        }
    }

    static {
        PropertyReference2Impl propertyReference2Impl = new PropertyReference2Impl(CallableReference.NO_RECEIVER, TutorialSchedulerRepository.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0);
        Reflection.factory.getClass();
        $$delegatedProperties = new KProperty[]{propertyReference2Impl};
    }

    public TutorialSchedulerRepository(Context context, CoroutineScope coroutineScope) {
        this.applicationContext = context;
        ReplaceFileCorruptionHandler replaceFileCorruptionHandler = new ReplaceFileCorruptionHandler(new TutorialSchedulerRepository$$ExternalSyntheticLambda0());
        PreferenceDataStoreDelegateKt$$ExternalSyntheticLambda0 preferenceDataStoreDelegateKt$$ExternalSyntheticLambda0 = new PreferenceDataStoreDelegateKt$$ExternalSyntheticLambda0();
        PreferenceDataStoreSingletonDelegate preferenceDataStoreSingletonDelegate = new PreferenceDataStoreSingletonDelegate();
        preferenceDataStoreSingletonDelegate.corruptionHandler = replaceFileCorruptionHandler;
        preferenceDataStoreSingletonDelegate.produceMigrations = preferenceDataStoreDelegateKt$$ExternalSyntheticLambda0;
        preferenceDataStoreSingletonDelegate.scope = coroutineScope;
        preferenceDataStoreSingletonDelegate.lock = new Object();
        VarHandle.storeStoreFence();
        this.dataStore$delegate = preferenceDataStoreSingletonDelegate;
    }

    public static DeviceSchedulerInfo getDeviceSchedulerInfo(MutablePreferences mutablePreferences, DeviceType deviceType) {
        Long l = (Long) mutablePreferences.get(new Preferences$Key(TextUndoManager$$ExternalSyntheticOutline0.m(deviceType.name(), "_LAUNCHED_TIME")));
        Long l2 = (Long) mutablePreferences.get(new Preferences$Key(TextUndoManager$$ExternalSyntheticOutline0.m(deviceType.name(), "_CONNECTED_TIME")));
        Long l3 = (Long) mutablePreferences.get(new Preferences$Key(TextUndoManager$$ExternalSyntheticOutline0.m(deviceType.name(), "_NOTIFIED_TIME")));
        Instant instantOfEpochSecond = l != null ? Instant.ofEpochSecond(l.longValue()) : null;
        Instant instantOfEpochSecond2 = l2 != null ? Instant.ofEpochSecond(l2.longValue()) : null;
        Instant instantOfEpochSecond3 = l3 != null ? Instant.ofEpochSecond(l3.longValue()) : null;
        DeviceSchedulerInfo deviceSchedulerInfo = new DeviceSchedulerInfo();
        deviceSchedulerInfo.launchedTime = instantOfEpochSecond;
        deviceSchedulerInfo.firstConnectionTime = instantOfEpochSecond2;
        deviceSchedulerInfo.notifiedTime = instantOfEpochSecond3;
        return deviceSchedulerInfo;
    }

    public final Object clear(Continuation continuation) {
        PreferenceDataStore preferenceDataStore;
        Context context = this.applicationContext;
        PreferenceDataStoreSingletonDelegate preferenceDataStoreSingletonDelegate = this.dataStore$delegate;
        KProperty kProperty = $$delegatedProperties[0];
        PreferenceDataStore preferenceDataStore2 = preferenceDataStoreSingletonDelegate.INSTANCE;
        if (preferenceDataStore2 == null) {
            synchronized (preferenceDataStoreSingletonDelegate.lock) {
                try {
                    if (preferenceDataStoreSingletonDelegate.INSTANCE == null) {
                        Context applicationContext = context.getApplicationContext();
                        ReplaceFileCorruptionHandler replaceFileCorruptionHandler = preferenceDataStoreSingletonDelegate.corruptionHandler;
                        applicationContext.getClass();
                        EmptyList emptyList = EmptyList.INSTANCE;
                        CoroutineScope coroutineScope = preferenceDataStoreSingletonDelegate.scope;
                        PreferenceDataStoreSingletonDelegate$$ExternalSyntheticLambda0 preferenceDataStoreSingletonDelegate$$ExternalSyntheticLambda0 = new PreferenceDataStoreSingletonDelegate$$ExternalSyntheticLambda0();
                        preferenceDataStoreSingletonDelegate$$ExternalSyntheticLambda0.f$0 = applicationContext;
                        preferenceDataStoreSingletonDelegate$$ExternalSyntheticLambda0.f$1 = preferenceDataStoreSingletonDelegate;
                        VarHandle.storeStoreFence();
                        PreferencesFileSerializer preferencesFileSerializer = PreferencesFileSerializer.INSTANCE;
                        PreferenceDataStoreFactory$$ExternalSyntheticLambda0 preferenceDataStoreFactory$$ExternalSyntheticLambda0 = new PreferenceDataStoreFactory$$ExternalSyntheticLambda0();
                        preferenceDataStoreFactory$$ExternalSyntheticLambda0.f$0 = preferenceDataStoreSingletonDelegate$$ExternalSyntheticLambda0;
                        VarHandle.storeStoreFence();
                        preferenceDataStoreSingletonDelegate.INSTANCE = new PreferenceDataStore(new PreferenceDataStore(DataStoreFactory.create(new FileStorage(preferencesFileSerializer, preferenceDataStoreFactory$$ExternalSyntheticLambda0), replaceFileCorruptionHandler, emptyList, coroutineScope)));
                    }
                    preferenceDataStore = preferenceDataStoreSingletonDelegate.INSTANCE;
                    preferenceDataStore.getClass();
                } catch (Throwable th) {
                    throw th;
                }
            }
            preferenceDataStore2 = preferenceDataStore;
        }
        Object objEdit = PreferencesKt.edit(preferenceDataStore2, new AnonymousClass2(2, null), (ContinuationImpl) continuation);
        return objEdit == CoroutineSingletons.COROUTINE_SUSPENDED ? objEdit : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object getFirstConnectionTime(com.android.systemui.inputdevice.tutorial.data.repository.DeviceType r5, kotlin.coroutines.jvm.internal.ContinuationImpl r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository$getFirstConnectionTime$1 r0 = (com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository$getFirstConnectionTime$1 r0 = new com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository$getFirstConnectionTime$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2c
            java.lang.Object r4 = r0.L$0
            r5 = r4
            com.android.systemui.inputdevice.tutorial.data.repository.DeviceType r5 = (com.android.systemui.inputdevice.tutorial.data.repository.DeviceType) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L42
        L2c:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L34:
            kotlin.ResultKt.throwOnFailure(r6)
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r6 = r4.loadData(r0)
            if (r6 != r1) goto L42
            return r1
        L42:
            java.util.Map r6 = (java.util.Map) r6
            java.lang.Object r4 = r6.get(r5)
            r4.getClass()
            com.android.systemui.inputdevice.tutorial.data.model.DeviceSchedulerInfo r4 = (com.android.systemui.inputdevice.tutorial.data.model.DeviceSchedulerInfo) r4
            java.time.Instant r4 = r4.firstConnectionTime
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository.getFirstConnectionTime(com.android.systemui.inputdevice.tutorial.data.repository.DeviceType, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object getNotifiedTime(com.android.systemui.inputdevice.tutorial.data.repository.DeviceType r5, kotlin.coroutines.jvm.internal.ContinuationImpl r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository.C06561
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository$getNotifiedTime$1 r0 = (com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository.C06561) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository$getNotifiedTime$1 r0 = new com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository$getNotifiedTime$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2c
            java.lang.Object r4 = r0.L$0
            r5 = r4
            com.android.systemui.inputdevice.tutorial.data.repository.DeviceType r5 = (com.android.systemui.inputdevice.tutorial.data.repository.DeviceType) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L42
        L2c:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L34:
            kotlin.ResultKt.throwOnFailure(r6)
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r6 = r4.loadData(r0)
            if (r6 != r1) goto L42
            return r1
        L42:
            java.util.Map r6 = (java.util.Map) r6
            java.lang.Object r4 = r6.get(r5)
            r4.getClass()
            com.android.systemui.inputdevice.tutorial.data.model.DeviceSchedulerInfo r4 = (com.android.systemui.inputdevice.tutorial.data.model.DeviceSchedulerInfo) r4
            java.time.Instant r4 = r4.notifiedTime
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository.getNotifiedTime(com.android.systemui.inputdevice.tutorial.data.repository.DeviceType, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object getScheduledTutorialLaunchTime(com.android.systemui.inputdevice.tutorial.data.repository.DeviceType r5, kotlin.coroutines.jvm.internal.ContinuationImpl r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository.C06571
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository$getScheduledTutorialLaunchTime$1 r0 = (com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository.C06571) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository$getScheduledTutorialLaunchTime$1 r0 = new com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository$getScheduledTutorialLaunchTime$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2c
            java.lang.Object r4 = r0.L$0
            r5 = r4
            com.android.systemui.inputdevice.tutorial.data.repository.DeviceType r5 = (com.android.systemui.inputdevice.tutorial.data.repository.DeviceType) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L42
        L2c:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L34:
            kotlin.ResultKt.throwOnFailure(r6)
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r6 = r4.loadData(r0)
            if (r6 != r1) goto L42
            return r1
        L42:
            java.util.Map r6 = (java.util.Map) r6
            java.lang.Object r4 = r6.get(r5)
            r4.getClass()
            com.android.systemui.inputdevice.tutorial.data.model.DeviceSchedulerInfo r4 = (com.android.systemui.inputdevice.tutorial.data.model.DeviceSchedulerInfo) r4
            java.time.Instant r4 = r4.launchedTime
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository.getScheduledTutorialLaunchTime(com.android.systemui.inputdevice.tutorial.data.repository.DeviceType, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object isNotified(com.android.systemui.inputdevice.tutorial.data.repository.DeviceType r5, kotlin.coroutines.jvm.internal.ContinuationImpl r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository.C06581
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository$isNotified$1 r0 = (com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository.C06581) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository$isNotified$1 r0 = new com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository$isNotified$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2c
            java.lang.Object r4 = r0.L$0
            r5 = r4
            com.android.systemui.inputdevice.tutorial.data.repository.DeviceType r5 = (com.android.systemui.inputdevice.tutorial.data.repository.DeviceType) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L42
        L2c:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L34:
            kotlin.ResultKt.throwOnFailure(r6)
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r6 = r4.loadData(r0)
            if (r6 != r1) goto L42
            return r1
        L42:
            java.util.Map r6 = (java.util.Map) r6
            java.lang.Object r4 = r6.get(r5)
            r4.getClass()
            com.android.systemui.inputdevice.tutorial.data.model.DeviceSchedulerInfo r4 = (com.android.systemui.inputdevice.tutorial.data.model.DeviceSchedulerInfo) r4
            java.time.Instant r4 = r4.notifiedTime
            if (r4 == 0) goto L52
            goto L53
        L52:
            r3 = 0
        L53:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r3)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository.isNotified(com.android.systemui.inputdevice.tutorial.data.repository.DeviceType, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final Object loadData(ContinuationImpl continuationImpl) {
        PreferenceDataStore preferenceDataStore;
        Context context = this.applicationContext;
        PreferenceDataStoreSingletonDelegate preferenceDataStoreSingletonDelegate = this.dataStore$delegate;
        KProperty kProperty = $$delegatedProperties[0];
        PreferenceDataStore preferenceDataStore2 = preferenceDataStoreSingletonDelegate.INSTANCE;
        if (preferenceDataStore2 == null) {
            synchronized (preferenceDataStoreSingletonDelegate.lock) {
                try {
                    if (preferenceDataStoreSingletonDelegate.INSTANCE == null) {
                        Context applicationContext = context.getApplicationContext();
                        ReplaceFileCorruptionHandler replaceFileCorruptionHandler = preferenceDataStoreSingletonDelegate.corruptionHandler;
                        applicationContext.getClass();
                        EmptyList emptyList = EmptyList.INSTANCE;
                        CoroutineScope coroutineScope = preferenceDataStoreSingletonDelegate.scope;
                        PreferenceDataStoreSingletonDelegate$$ExternalSyntheticLambda0 preferenceDataStoreSingletonDelegate$$ExternalSyntheticLambda0 = new PreferenceDataStoreSingletonDelegate$$ExternalSyntheticLambda0();
                        preferenceDataStoreSingletonDelegate$$ExternalSyntheticLambda0.f$0 = applicationContext;
                        preferenceDataStoreSingletonDelegate$$ExternalSyntheticLambda0.f$1 = preferenceDataStoreSingletonDelegate;
                        VarHandle.storeStoreFence();
                        PreferencesFileSerializer preferencesFileSerializer = PreferencesFileSerializer.INSTANCE;
                        PreferenceDataStoreFactory$$ExternalSyntheticLambda0 preferenceDataStoreFactory$$ExternalSyntheticLambda0 = new PreferenceDataStoreFactory$$ExternalSyntheticLambda0();
                        preferenceDataStoreFactory$$ExternalSyntheticLambda0.f$0 = preferenceDataStoreSingletonDelegate$$ExternalSyntheticLambda0;
                        VarHandle.storeStoreFence();
                        preferenceDataStoreSingletonDelegate.INSTANCE = new PreferenceDataStore(new PreferenceDataStore(DataStoreFactory.create(new FileStorage(preferencesFileSerializer, preferenceDataStoreFactory$$ExternalSyntheticLambda0), replaceFileCorruptionHandler, emptyList, coroutineScope)));
                    }
                    preferenceDataStore = preferenceDataStoreSingletonDelegate.INSTANCE;
                    preferenceDataStore.getClass();
                } catch (Throwable th) {
                    throw th;
                }
            }
            preferenceDataStore2 = preferenceDataStore;
        }
        Flow data = preferenceDataStore2.delegate.getData();
        TutorialSchedulerRepository$loadData$$inlined$map$1 tutorialSchedulerRepository$loadData$$inlined$map$1 = new TutorialSchedulerRepository$loadData$$inlined$map$1();
        tutorialSchedulerRepository$loadData$$inlined$map$1.$this_unsafeTransform$inlined = data;
        tutorialSchedulerRepository$loadData$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        return FlowKt.first(continuationImpl, tutorialSchedulerRepository$loadData$$inlined$map$1);
    }

    public final Object updateData(Preferences$Key preferences$Key, Object obj, ContinuationImpl continuationImpl) {
        PreferenceDataStore preferenceDataStore;
        Context context = this.applicationContext;
        PreferenceDataStoreSingletonDelegate preferenceDataStoreSingletonDelegate = this.dataStore$delegate;
        KProperty kProperty = $$delegatedProperties[0];
        PreferenceDataStore preferenceDataStore2 = preferenceDataStoreSingletonDelegate.INSTANCE;
        if (preferenceDataStore2 == null) {
            synchronized (preferenceDataStoreSingletonDelegate.lock) {
                try {
                    if (preferenceDataStoreSingletonDelegate.INSTANCE == null) {
                        Context applicationContext = context.getApplicationContext();
                        ReplaceFileCorruptionHandler replaceFileCorruptionHandler = preferenceDataStoreSingletonDelegate.corruptionHandler;
                        applicationContext.getClass();
                        EmptyList emptyList = EmptyList.INSTANCE;
                        CoroutineScope coroutineScope = preferenceDataStoreSingletonDelegate.scope;
                        PreferenceDataStoreSingletonDelegate$$ExternalSyntheticLambda0 preferenceDataStoreSingletonDelegate$$ExternalSyntheticLambda0 = new PreferenceDataStoreSingletonDelegate$$ExternalSyntheticLambda0();
                        preferenceDataStoreSingletonDelegate$$ExternalSyntheticLambda0.f$0 = applicationContext;
                        preferenceDataStoreSingletonDelegate$$ExternalSyntheticLambda0.f$1 = preferenceDataStoreSingletonDelegate;
                        VarHandle.storeStoreFence();
                        PreferencesFileSerializer preferencesFileSerializer = PreferencesFileSerializer.INSTANCE;
                        PreferenceDataStoreFactory$$ExternalSyntheticLambda0 preferenceDataStoreFactory$$ExternalSyntheticLambda0 = new PreferenceDataStoreFactory$$ExternalSyntheticLambda0();
                        preferenceDataStoreFactory$$ExternalSyntheticLambda0.f$0 = preferenceDataStoreSingletonDelegate$$ExternalSyntheticLambda0;
                        VarHandle.storeStoreFence();
                        preferenceDataStoreSingletonDelegate.INSTANCE = new PreferenceDataStore(new PreferenceDataStore(DataStoreFactory.create(new FileStorage(preferencesFileSerializer, preferenceDataStoreFactory$$ExternalSyntheticLambda0), replaceFileCorruptionHandler, emptyList, coroutineScope)));
                    }
                    preferenceDataStore = preferenceDataStoreSingletonDelegate.INSTANCE;
                    preferenceDataStore.getClass();
                } catch (Throwable th) {
                    throw th;
                }
            }
            preferenceDataStore2 = preferenceDataStore;
        }
        Object objEdit = PreferencesKt.edit(preferenceDataStore2, new C06592(preferences$Key, obj, null), continuationImpl);
        return objEdit == CoroutineSingletons.COROUTINE_SUSPENDED ? objEdit : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object wasEverConnected(com.android.systemui.inputdevice.tutorial.data.repository.DeviceType r5, kotlin.coroutines.jvm.internal.ContinuationImpl r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository.C06601
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository$wasEverConnected$1 r0 = (com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository.C06601) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository$wasEverConnected$1 r0 = new com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository$wasEverConnected$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2c
            java.lang.Object r4 = r0.L$0
            r5 = r4
            com.android.systemui.inputdevice.tutorial.data.repository.DeviceType r5 = (com.android.systemui.inputdevice.tutorial.data.repository.DeviceType) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L42
        L2c:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L34:
            kotlin.ResultKt.throwOnFailure(r6)
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r6 = r4.loadData(r0)
            if (r6 != r1) goto L42
            return r1
        L42:
            java.util.Map r6 = (java.util.Map) r6
            java.lang.Object r4 = r6.get(r5)
            r4.getClass()
            com.android.systemui.inputdevice.tutorial.data.model.DeviceSchedulerInfo r4 = (com.android.systemui.inputdevice.tutorial.data.model.DeviceSchedulerInfo) r4
            java.time.Instant r4 = r4.firstConnectionTime
            if (r4 == 0) goto L52
            goto L53
        L52:
            r3 = 0
        L53:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r3)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository.wasEverConnected(com.android.systemui.inputdevice.tutorial.data.repository.DeviceType, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
