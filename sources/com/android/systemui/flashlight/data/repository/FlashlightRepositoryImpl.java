package com.android.systemui.flashlight.data.repository;

import android.content.pm.PackageManager;
import android.hardware.camera2.CameraManager;
import android.os.Build;
import android.util.IndentingPrintWriter;
import android.util.Log;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.CoreStartable;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.flashlight.shared.logger.FlashlightLogger;
import com.android.systemui.flashlight.shared.model.FlashlightModel;
import com.android.systemui.plugins.keyguard.data.model.WeatherData;
import com.android.systemui.user.data.model.SelectedUserModel;
import com.android.systemui.user.data.repository.UserRepositoryImpl;
import com.android.systemui.util.DumpUtilsKt;
import com.android.systemui.util.settings.repository.UserAwareSecureSettingsRepository;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.io.PrintWriter;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FlashlightRepositoryImpl implements CoreStartable {
    public static final long RECONNECT_COOLDOWN;
    public static final long RECONNECT_TIMEOUT;
    public final Flow _state;
    public final CoroutineDispatcher bgDispatcher;
    public final CoroutineScope bgScope;
    public final CameraManager cameraManager;
    public final AtomicBoolean canAttemptReconnect;
    public final ConcurrentHashMap defaultEnabledLevelForUser;
    public final StateFlowImpl flashlightInfo;
    public final FlashlightLogger logger;
    public final PackageManager packageManager;
    public final UserAwareSecureSettingsRepository secureSettings;
    public final ReadonlyStateFlow state;
    public final UserRepositoryImpl userRepo;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface FlashlightInfo {

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class NotSupported implements FlashlightInfo {
            public static final NotSupported INSTANCE = new NotSupported();

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof NotSupported);
            }

            public final int hashCode() {
                return -226745216;
            }

            public final String toString() {
                return "NotSupported";
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl$loadFlashlightInfo$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return FlashlightRepositoryImpl.this.loadFlashlightInfo(this);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl$setEnabled$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C06521 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $enabled;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06521(boolean z, Continuation continuation) {
            super(2, continuation);
            this.$enabled = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return FlashlightRepositoryImpl.this.new C06521(this.$enabled, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C06521) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x0046, code lost:
        
            if (r8 == r0) goto L19;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                Method dump skipped, instruction units count: 249
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl.C06521.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl$setLevel$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C06531 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $level;
        final /* synthetic */ boolean $persist;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06531(int i, boolean z, Continuation continuation) {
            super(2, continuation);
            this.$level = i;
            this.$persist = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return FlashlightRepositoryImpl.this.new C06531(this.$level, this.$persist, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C06531) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x0046, code lost:
        
            if (r6 == r0) goto L19;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r5.label
                r2 = 2
                r3 = 1
                kotlin.Unit r4 = kotlin.Unit.INSTANCE
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r6)
                goto L49
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L1a:
                kotlin.ResultKt.throwOnFailure(r6)
                goto L2c
            L1e:
                kotlin.ResultKt.throwOnFailure(r6)
                com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl r6 = com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl.this
                r5.label = r3
                java.lang.Object r6 = com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl.access$connectToCameraLoadFlashlightInfo(r6, r5)
                if (r6 != r0) goto L2c
                goto L48
            L2c:
                java.lang.Boolean r6 = (java.lang.Boolean) r6
                boolean r6 = r6.booleanValue()
                if (r6 != 0) goto L3e
                com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl r5 = com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl.this
                com.android.systemui.flashlight.shared.logger.FlashlightLogger r5 = r5.logger
                java.lang.String r6 = "Could not connect to a flashlight"
                r5.w(r6)
                return r4
            L3e:
                com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl r6 = com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl.this
                r5.label = r2
                java.lang.Object r6 = com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl.access$waitForStateToBecomeAvailableOrPermanentLyUnavailable(r6, r5)
                if (r6 != r0) goto L49
            L48:
                return r0
            L49:
                com.android.systemui.flashlight.shared.model.FlashlightModel r6 = (com.android.systemui.flashlight.shared.model.FlashlightModel) r6
                boolean r0 = r6 instanceof com.android.systemui.flashlight.shared.model.FlashlightModel.Available.Level
                if (r0 != 0) goto L50
                goto L90
            L50:
                com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl r0 = com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl.this
                kotlinx.coroutines.flow.StateFlowImpl r0 = r0.flashlightInfo
                java.lang.Object r0 = r0.getValue()
                com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl$FlashlightInfo r0 = (com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl.FlashlightInfo) r0
                boolean r1 = r0 instanceof com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl$FlashlightInfo$Supported$LoadedSuccessfully
                if (r1 != 0) goto L5f
                goto L90
            L5f:
                int r1 = r5.$level     // Catch: android.hardware.camera2.CameraAccessException -> L73
                com.android.systemui.flashlight.shared.model.FlashlightModel$Available$Level r6 = (com.android.systemui.flashlight.shared.model.FlashlightModel.Available.Level) r6     // Catch: android.hardware.camera2.CameraAccessException -> L73
                int r6 = r6.level     // Catch: android.hardware.camera2.CameraAccessException -> L73
                if (r1 == r6) goto L75
                com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl r6 = com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl.this     // Catch: android.hardware.camera2.CameraAccessException -> L73
                android.hardware.camera2.CameraManager r6 = r6.cameraManager     // Catch: android.hardware.camera2.CameraAccessException -> L73
                com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl$FlashlightInfo$Supported$LoadedSuccessfully r0 = (com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl$FlashlightInfo$Supported$LoadedSuccessfully) r0     // Catch: android.hardware.camera2.CameraAccessException -> L73
                java.lang.String r0 = r0.cameraId     // Catch: android.hardware.camera2.CameraAccessException -> L73
                r6.turnOnTorchWithStrengthLevel(r0, r1)     // Catch: android.hardware.camera2.CameraAccessException -> L73
                goto L75
            L73:
                r6 = move-exception
                goto L91
            L75:
                boolean r6 = r5.$persist     // Catch: android.hardware.camera2.CameraAccessException -> L73
                if (r6 == 0) goto L90
                com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl r6 = com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl.this     // Catch: android.hardware.camera2.CameraAccessException -> L73
                java.util.concurrent.ConcurrentHashMap r0 = r6.defaultEnabledLevelForUser     // Catch: android.hardware.camera2.CameraAccessException -> L73
                int r6 = r6.getCurrentUserId$1()     // Catch: android.hardware.camera2.CameraAccessException -> L73
                java.lang.Integer r1 = new java.lang.Integer     // Catch: android.hardware.camera2.CameraAccessException -> L73
                r1.<init>(r6)     // Catch: android.hardware.camera2.CameraAccessException -> L73
                int r6 = r5.$level     // Catch: android.hardware.camera2.CameraAccessException -> L73
                java.lang.Integer r2 = new java.lang.Integer     // Catch: android.hardware.camera2.CameraAccessException -> L73
                r2.<init>(r6)     // Catch: android.hardware.camera2.CameraAccessException -> L73
                r0.put(r1, r2)     // Catch: android.hardware.camera2.CameraAccessException -> L73
            L90:
                return r4
            L91:
                r6.printStackTrace()
                com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl r0 = com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl.this
                com.android.systemui.flashlight.shared.logger.FlashlightLogger r0 = r0.logger
                int r5 = r5.$level
                java.lang.String r6 = r6.getMessage()
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "Error trying to setLevel to "
                r1.<init>(r2)
                r1.append(r5)
                java.lang.String r5 = ": "
                r1.append(r5)
                r1.append(r6)
                java.lang.String r5 = r1.toString()
                r0.w(r5)
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl.C06531.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    static {
        int i = Duration.$r8$clinit;
        DurationUnit durationUnit = DurationUnit.SECONDS;
        RECONNECT_COOLDOWN = DurationKt.toDuration(30, durationUnit);
        RECONNECT_TIMEOUT = DurationKt.toDuration(2, durationUnit);
    }

    public FlashlightRepositoryImpl(CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, UserAwareSecureSettingsRepository userAwareSecureSettingsRepository, CameraManager cameraManager, DumpManager dumpManager, PackageManager packageManager, FlashlightLogger flashlightLogger, UserRepositoryImpl userRepositoryImpl) {
        this.bgScope = coroutineScope;
        this.bgDispatcher = coroutineDispatcher;
        this.secureSettings = userAwareSecureSettingsRepository;
        this.cameraManager = cameraManager;
        this.packageManager = packageManager;
        this.logger = flashlightLogger;
        this.userRepo = userRepositoryImpl;
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(FlashlightInfo.NotSupported.INSTANCE);
        this.flashlightInfo = stateFlowImplMutableStateFlow;
        this.canAttemptReconnect = new AtomicBoolean(true);
        this.defaultEnabledLevelForUser = new ConcurrentHashMap();
        this._state = FlowConflatedKt.conflatedCallbackFlow(new FlashlightRepositoryImpl$_state$1(this, null));
        this.state = FlowKt.stateIn(FlowKt.onEach(FlowKt.transformLatest(stateFlowImplMutableStateFlow, new FlashlightRepositoryImpl$special$$inlined$flatMapLatest$1(this, null)), new FlashlightRepositoryImpl$state$2(this, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), FlashlightModel.Unavailable.Temporarily.Loading.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$connectToCameraLoadFlashlightInfo(com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl r11, kotlin.coroutines.jvm.internal.ContinuationImpl r12) {
        /*
            Method dump skipped, instruction units count: 231
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl.access$connectToCameraLoadFlashlightInfo(com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0084 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$updateSecureSettings(com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl r8, com.android.systemui.flashlight.shared.model.FlashlightModel r9, kotlin.coroutines.jvm.internal.ContinuationImpl r10) {
        /*
            com.android.systemui.util.settings.repository.UserAwareSecureSettingsRepository r0 = r8.secureSettings
            boolean r1 = r10 instanceof com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl$updateSecureSettings$1
            if (r1 == 0) goto L15
            r1 = r10
            com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl$updateSecureSettings$1 r1 = (com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl$updateSecureSettings$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.label = r2
            goto L1a
        L15:
            com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl$updateSecureSettings$1 r1 = new com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl$updateSecureSettings$1
            r1.<init>(r8, r10)
        L1a:
            java.lang.Object r8 = r1.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r10 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r1.label
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            r4 = 0
            r5 = 3
            r6 = 2
            r7 = 1
            if (r2 == 0) goto L46
            if (r2 == r7) goto L2e
            if (r2 == r6) goto L3e
            if (r2 != r5) goto L36
        L2e:
            java.lang.Object r9 = r1.L$0
            com.android.systemui.flashlight.shared.model.FlashlightModel r9 = (com.android.systemui.flashlight.shared.model.FlashlightModel) r9
            kotlin.ResultKt.throwOnFailure(r8)
            return r3
        L36:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3e:
            java.lang.Object r9 = r1.L$0
            com.android.systemui.flashlight.shared.model.FlashlightModel r9 = (com.android.systemui.flashlight.shared.model.FlashlightModel) r9
            kotlin.ResultKt.throwOnFailure(r8)
            goto L6f
        L46:
            kotlin.ResultKt.throwOnFailure(r8)
            boolean r8 = r9 instanceof com.android.systemui.flashlight.shared.model.FlashlightModel.Unavailable
            java.lang.String r2 = "flashlight_available"
            if (r8 == 0) goto L5d
            r1.L$0 = r4
            r1.label = r7
            com.android.systemui.util.settings.repository.UserAwareSettingsRepository r0 = (com.android.systemui.util.settings.repository.UserAwareSettingsRepository) r0
            r8 = 0
            java.lang.Object r8 = r0.setInt(r2, r8, r1)
            if (r8 != r10) goto L84
            goto L83
        L5d:
            boolean r8 = r9 instanceof com.android.systemui.flashlight.shared.model.FlashlightModel.Available
            if (r8 == 0) goto L85
            r1.L$0 = r9
            r1.label = r6
            r8 = r0
            com.android.systemui.util.settings.repository.UserAwareSettingsRepository r8 = (com.android.systemui.util.settings.repository.UserAwareSettingsRepository) r8
            java.lang.Object r8 = r8.setInt(r2, r7, r1)
            if (r8 != r10) goto L6f
            goto L83
        L6f:
            com.android.systemui.flashlight.shared.model.FlashlightModel$Available r9 = (com.android.systemui.flashlight.shared.model.FlashlightModel.Available) r9
            boolean r8 = r9.getEnabled()
            r1.L$0 = r4
            r1.label = r5
            com.android.systemui.util.settings.repository.UserAwareSettingsRepository r0 = (com.android.systemui.util.settings.repository.UserAwareSettingsRepository) r0
            java.lang.String r9 = "flashlight_enabled"
            java.lang.Object r8 = r0.setInt(r9, r8, r1)
            if (r8 != r10) goto L84
        L83:
            return r10
        L84:
            return r3
        L85:
            kotlin.NoWhenBranchMatchedException r8 = new kotlin.NoWhenBranchMatchedException
            r8.<init>()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl.access$updateSecureSettings(com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl, com.android.systemui.flashlight.shared.model.FlashlightModel, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$waitForStateToBecomeAvailableOrPermanentLyUnavailable(com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl r6, kotlin.coroutines.jvm.internal.ContinuationImpl r7) {
        /*
            r6.getClass()
            boolean r0 = r7 instanceof com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl$waitForStateToBecomeAvailableOrPermanentLyUnavailable$1
            if (r0 == 0) goto L16
            r0 = r7
            com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl$waitForStateToBecomeAvailableOrPermanentLyUnavailable$1 r0 = (com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl$waitForStateToBecomeAvailableOrPermanentLyUnavailable$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl$waitForStateToBecomeAvailableOrPermanentLyUnavailable$1 r0 = new com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl$waitForStateToBecomeAvailableOrPermanentLyUnavailable$1
            r0.<init>(r6, r7)
        L1b:
            java.lang.Object r7 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r7)
            goto L4a
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L32:
            kotlin.ResultKt.throwOnFailure(r7)
            long r4 = com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl.RECONNECT_TIMEOUT
            long r4 = kotlin.time.Duration.m2659getInWholeMillisecondsimpl(r4)
            com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl$waitForStateToBecomeAvailableOrPermanentLyUnavailable$2 r7 = new com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl$waitForStateToBecomeAvailableOrPermanentLyUnavailable$2
            r2 = 0
            r7.<init>(r6, r2)
            r0.label = r3
            java.lang.Object r7 = kotlinx.coroutines.TimeoutKt.withTimeoutOrNull(r4, r7, r0)
            if (r7 != r1) goto L4a
            return r1
        L4a:
            com.android.systemui.flashlight.shared.model.FlashlightModel r7 = (com.android.systemui.flashlight.shared.model.FlashlightModel) r7
            if (r7 != 0) goto L59
            kotlinx.coroutines.flow.ReadonlyStateFlow r6 = r6.state
            kotlinx.coroutines.flow.StateFlow r6 = r6.$$delegate_0
            java.lang.Object r6 = r6.getValue()
            com.android.systemui.flashlight.shared.model.FlashlightModel r6 = (com.android.systemui.flashlight.shared.model.FlashlightModel) r6
            return r6
        L59:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl.access$waitForStateToBecomeAvailableOrPermanentLyUnavailable(com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    @Override // com.android.systemui.CoreStartable, com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        IndentingPrintWriter indentingPrintWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        indentingPrintWriterAsIndenting.append("FlashlightRepository").println(":");
        indentingPrintWriterAsIndenting.increaseIndent();
        try {
            DumpUtilsKt.println(indentingPrintWriterAsIndenting, "flashlightInfo", this.flashlightInfo.getValue());
            DumpUtilsKt.println(indentingPrintWriterAsIndenting, WeatherData.STATE_KEY, this.state.$$delegate_0.getValue());
        } finally {
            indentingPrintWriterAsIndenting.decreaseIndent();
        }
    }

    public final int getCurrentUserId$1() {
        return ((SelectedUserModel) this.userRepo.selectedUser.$$delegate_0.getValue()).userInfo.id;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x010c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0110 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x0106 -> B:40:0x0107). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x0109 -> B:42:0x010a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object loadFlashlightInfo(kotlin.coroutines.jvm.internal.ContinuationImpl r17) throws android.hardware.camera2.CameraAccessException {
        /*
            Method dump skipped, instruction units count: 274
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl.loadFlashlightInfo(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final void setEnabled(boolean z) {
        BuildersKt.launch$default(this.bgScope, null, null, new C06521(false, null), 3);
    }

    public final void setLevel(int i, boolean z) {
        BuildersKt.launch$default(this.bgScope, null, null, new C06531(i, z, null), 3);
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        if (Log.isLoggable("RefactorFlagAssert", 7)) {
            Log.wtf("RefactorFlagAssert", "New code path expects com.android.systemui.flashlight_strength to be enabled.", Build.isDebuggable() ? new IllegalStateException("New code path expects com.android.systemui.flashlight_strength to be enabled.") : null);
        } else if (Log.isLoggable("RefactorFlag", 5)) {
            Log.w("RefactorFlag", "New code path expects com.android.systemui.flashlight_strength to be enabled.");
        }
    }
}
