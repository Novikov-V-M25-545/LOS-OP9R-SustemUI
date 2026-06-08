package com.android.settingslib.media.data.repository;

import android.media.AudioDeviceAttributes;
import android.media.Spatializer;
import androidx.constraintlayout.widget.ConstraintSet;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SpatializerRepositoryImpl {
    public CoroutineContext backgroundContext;
    public Spatializer spatializer;

    /* JADX INFO: renamed from: com.android.settingslib.media.data.repository.SpatializerRepositoryImpl$addSpatialAudioCompatibleDevice$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ AudioDeviceAttributes $audioDeviceAttributes;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(AudioDeviceAttributes audioDeviceAttributes, Continuation continuation) {
            super(2, continuation);
            this.$audioDeviceAttributes = audioDeviceAttributes;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SpatializerRepositoryImpl.this.new AnonymousClass2(this.$audioDeviceAttributes, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass2 anonymousClass2 = (AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass2.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            SpatializerRepositoryImpl.this.spatializer.addCompatibleAudioDevice(this.$audioDeviceAttributes);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.settingslib.media.data.repository.SpatializerRepositoryImpl$getSpatialAudioCompatibleDevices$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return SpatializerRepositoryImpl.this.getSpatialAudioCompatibleDevices(this);
        }
    }

    /* JADX INFO: renamed from: com.android.settingslib.media.data.repository.SpatializerRepositoryImpl$getSpatialAudioCompatibleDevices$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C05622 extends SuspendLambda implements Function2 {
        int label;

        public C05622(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SpatializerRepositoryImpl.this.new C05622(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C05622) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return SpatializerRepositoryImpl.this.spatializer.getCompatibleAudioDevices();
        }
    }

    /* JADX INFO: renamed from: com.android.settingslib.media.data.repository.SpatializerRepositoryImpl$isHeadTrackingAvailableForDevice$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C05632 extends SuspendLambda implements Function2 {
        final /* synthetic */ AudioDeviceAttributes $audioDeviceAttributes;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C05632(AudioDeviceAttributes audioDeviceAttributes, Continuation continuation) {
            super(2, continuation);
            this.$audioDeviceAttributes = audioDeviceAttributes;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SpatializerRepositoryImpl.this.new C05632(this.$audioDeviceAttributes, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C05632) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boolean.valueOf(SpatializerRepositoryImpl.this.spatializer.hasHeadTracker(this.$audioDeviceAttributes));
        }
    }

    /* JADX INFO: renamed from: com.android.settingslib.media.data.repository.SpatializerRepositoryImpl$isHeadTrackingEnabled$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C05642 extends SuspendLambda implements Function2 {
        final /* synthetic */ AudioDeviceAttributes $audioDeviceAttributes;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C05642(AudioDeviceAttributes audioDeviceAttributes, Continuation continuation) {
            super(2, continuation);
            this.$audioDeviceAttributes = audioDeviceAttributes;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SpatializerRepositoryImpl.this.new C05642(this.$audioDeviceAttributes, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C05642) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boolean.valueOf(SpatializerRepositoryImpl.this.spatializer.isHeadTrackerEnabled(this.$audioDeviceAttributes));
        }
    }

    /* JADX INFO: renamed from: com.android.settingslib.media.data.repository.SpatializerRepositoryImpl$isSpatialAudioAvailableForDevice$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C05652 extends SuspendLambda implements Function2 {
        final /* synthetic */ AudioDeviceAttributes $audioDeviceAttributes;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C05652(AudioDeviceAttributes audioDeviceAttributes, Continuation continuation) {
            super(2, continuation);
            this.$audioDeviceAttributes = audioDeviceAttributes;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SpatializerRepositoryImpl.this.new C05652(this.$audioDeviceAttributes, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C05652) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boolean.valueOf(SpatializerRepositoryImpl.this.spatializer.isAvailableForDevice(this.$audioDeviceAttributes));
        }
    }

    /* JADX INFO: renamed from: com.android.settingslib.media.data.repository.SpatializerRepositoryImpl$removeSpatialAudioCompatibleDevice$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C05662 extends SuspendLambda implements Function2 {
        final /* synthetic */ AudioDeviceAttributes $audioDeviceAttributes;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C05662(AudioDeviceAttributes audioDeviceAttributes, Continuation continuation) {
            super(2, continuation);
            this.$audioDeviceAttributes = audioDeviceAttributes;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SpatializerRepositoryImpl.this.new C05662(this.$audioDeviceAttributes, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            C05662 c05662 = (C05662) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            c05662.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            SpatializerRepositoryImpl.this.spatializer.removeCompatibleAudioDevice(this.$audioDeviceAttributes);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.settingslib.media.data.repository.SpatializerRepositoryImpl$setHeadTrackingEnabled$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C05672 extends SuspendLambda implements Function2 {
        final /* synthetic */ AudioDeviceAttributes $audioDeviceAttributes;
        final /* synthetic */ boolean $isEnabled;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C05672(boolean z, AudioDeviceAttributes audioDeviceAttributes, Continuation continuation) {
            super(2, continuation);
            this.$isEnabled = z;
            this.$audioDeviceAttributes = audioDeviceAttributes;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SpatializerRepositoryImpl.this.new C05672(this.$isEnabled, this.$audioDeviceAttributes, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            C05672 c05672 = (C05672) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            c05672.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            SpatializerRepositoryImpl.this.spatializer.setHeadTrackerEnabled(this.$isEnabled, this.$audioDeviceAttributes);
            return Unit.INSTANCE;
        }
    }

    public final Object addSpatialAudioCompatibleDevice(AudioDeviceAttributes audioDeviceAttributes, Continuation continuation) throws Throwable {
        Object objWithContext = BuildersKt.withContext(this.backgroundContext, new AnonymousClass2(audioDeviceAttributes, null), continuation);
        return objWithContext == CoroutineSingletons.COROUTINE_SUSPENDED ? objWithContext : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object getSpatialAudioCompatibleDevices(kotlin.coroutines.jvm.internal.ContinuationImpl r6) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.android.settingslib.media.data.repository.SpatializerRepositoryImpl.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.settingslib.media.data.repository.SpatializerRepositoryImpl$getSpatialAudioCompatibleDevices$1 r0 = (com.android.settingslib.media.data.repository.SpatializerRepositoryImpl.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.settingslib.media.data.repository.SpatializerRepositoryImpl$getSpatialAudioCompatibleDevices$1 r0 = new com.android.settingslib.media.data.repository.SpatializerRepositoryImpl$getSpatialAudioCompatibleDevices$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            kotlin.ResultKt.throwOnFailure(r6)
            return r6
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2f:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlin.coroutines.CoroutineContext r6 = r5.backgroundContext
            com.android.settingslib.media.data.repository.SpatializerRepositoryImpl$getSpatialAudioCompatibleDevices$2 r2 = new com.android.settingslib.media.data.repository.SpatializerRepositoryImpl$getSpatialAudioCompatibleDevices$2
            r4 = 0
            r2.<init>(r4)
            r0.label = r3
            java.lang.Object r5 = kotlinx.coroutines.BuildersKt.withContext(r6, r2, r0)
            if (r5 != r1) goto L43
            return r1
        L43:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.media.data.repository.SpatializerRepositoryImpl.getSpatialAudioCompatibleDevices(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final Object isHeadTrackingAvailableForDevice(AudioDeviceAttributes audioDeviceAttributes, Continuation continuation) {
        return BuildersKt.withContext(this.backgroundContext, new C05632(audioDeviceAttributes, null), continuation);
    }

    public final Object isHeadTrackingEnabled(AudioDeviceAttributes audioDeviceAttributes, Continuation continuation) {
        return BuildersKt.withContext(this.backgroundContext, new C05642(audioDeviceAttributes, null), continuation);
    }

    public final Object isSpatialAudioAvailableForDevice(AudioDeviceAttributes audioDeviceAttributes, ContinuationImpl continuationImpl) {
        return BuildersKt.withContext(this.backgroundContext, new C05652(audioDeviceAttributes, null), continuationImpl);
    }

    public final Object removeSpatialAudioCompatibleDevice(AudioDeviceAttributes audioDeviceAttributes, Continuation continuation) throws Throwable {
        Object objWithContext = BuildersKt.withContext(this.backgroundContext, new C05662(audioDeviceAttributes, null), continuation);
        return objWithContext == CoroutineSingletons.COROUTINE_SUSPENDED ? objWithContext : Unit.INSTANCE;
    }

    public final Object setHeadTrackingEnabled(AudioDeviceAttributes audioDeviceAttributes, boolean z, Continuation continuation) throws Throwable {
        Object objWithContext = BuildersKt.withContext(this.backgroundContext, new C05672(z, audioDeviceAttributes, null), continuation);
        return objWithContext == CoroutineSingletons.COROUTINE_SUSPENDED ? objWithContext : Unit.INSTANCE;
    }
}
