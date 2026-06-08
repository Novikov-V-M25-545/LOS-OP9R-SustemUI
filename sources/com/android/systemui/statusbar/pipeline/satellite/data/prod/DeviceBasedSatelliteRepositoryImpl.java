package com.android.systemui.statusbar.pipeline.satellite.data.prod;

import android.content.res.Resources;
import android.telephony.TelephonyManager;
import android.telephony.satellite.SatelliteManager;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.pipeline.satellite.data.DeviceBasedSatelliteRepository;
import com.android.systemui.statusbar.pipeline.satellite.data.prod.SatelliteSupport;
import com.android.systemui.statusbar.pipeline.satellite.shared.model.SatelliteConnectionState;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.Optional;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StartedEagerly;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DeviceBasedSatelliteRepositoryImpl implements DeviceBasedSatelliteRepository {
    public static final Companion Companion = null;
    public final CoroutineDispatcher bgDispatcher;
    public final ReadonlyStateFlow connectionState;
    public final boolean isOpportunisticSatelliteIconEnabled;
    public final ReadonlyStateFlow isSatelliteAllowedForCurrentLocation;
    public final ReadonlyStateFlow isSatelliteProvisioned;
    public final LogBuffer logBuffer;
    public final ReadonlyStateFlow radioPowerState;
    public final Flow satelliteIsSupportedCallback;
    public final SatelliteManager satelliteManager;
    public final StateFlowImpl satelliteSupport;
    public final CoroutineScope scope;
    public final ReadonlyStateFlow signalStrength;
    public final SystemClock systemClock;
    public final FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 telephonyProcessCrashedEvent;
    public final LogBuffer verboseLogBuffer;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.satellite.data.prod.DeviceBasedSatelliteRepositoryImpl$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.satellite.data.prod.DeviceBasedSatelliteRepositoryImpl$1$3, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass3 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ DeviceBasedSatelliteRepositoryImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(DeviceBasedSatelliteRepositoryImpl deviceBasedSatelliteRepositoryImpl, Continuation continuation) {
                super(2, continuation);
                this.this$0 = deviceBasedSatelliteRepositoryImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass3(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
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
                DeviceBasedSatelliteRepositoryImpl deviceBasedSatelliteRepositoryImpl = this.this$0;
                SatelliteManager satelliteManager = deviceBasedSatelliteRepositoryImpl.satelliteManager;
                this.label = 1;
                Object objCollectLatest = FlowKt.collectLatest(deviceBasedSatelliteRepositoryImpl.telephonyProcessCrashedEvent, new DeviceBasedSatelliteRepositoryImpl$listenForChangesToSatelliteSupport$2(satelliteManager, deviceBasedSatelliteRepositoryImpl, null), this);
                if (objCollectLatest != coroutineSingletons) {
                    objCollectLatest = unit;
                }
                return objCollectLatest == coroutineSingletons ? coroutineSingletons : unit;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return DeviceBasedSatelliteRepositoryImpl.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MutableStateFlow mutableStateFlow;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MutableStateFlow satelliteSupport = DeviceBasedSatelliteRepositoryImpl.this.getSatelliteSupport();
                DeviceBasedSatelliteRepositoryImpl deviceBasedSatelliteRepositoryImpl = DeviceBasedSatelliteRepositoryImpl.this;
                SatelliteManager satelliteManager = deviceBasedSatelliteRepositoryImpl.satelliteManager;
                this.L$0 = satelliteSupport;
                this.label = 1;
                Object objAccess$checkSatelliteSupportAfterMinUptime = DeviceBasedSatelliteRepositoryImpl.access$checkSatelliteSupportAfterMinUptime(deviceBasedSatelliteRepositoryImpl, satelliteManager, this);
                if (objAccess$checkSatelliteSupportAfterMinUptime == coroutineSingletons) {
                    return coroutineSingletons;
                }
                mutableStateFlow = satelliteSupport;
                obj = objAccess$checkSatelliteSupportAfterMinUptime;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutableStateFlow = (MutableStateFlow) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            mutableStateFlow.setValue(obj);
            DeviceBasedSatelliteRepositoryImpl deviceBasedSatelliteRepositoryImpl2 = DeviceBasedSatelliteRepositoryImpl.this;
            LogBuffer logBuffer = deviceBasedSatelliteRepositoryImpl2.logBuffer;
            LogMessage logMessageObtain = logBuffer.obtain("DeviceBasedSatelliteRepo", LogLevel.INFO, new DeviceBasedSatelliteRepositoryImpl$$ExternalSyntheticLambda0(2), null);
            ((LogMessageImpl) logMessageObtain).str1 = deviceBasedSatelliteRepositoryImpl2.getSatelliteSupport().getValue().toString();
            logBuffer.commit(logMessageObtain);
            DeviceBasedSatelliteRepositoryImpl deviceBasedSatelliteRepositoryImpl3 = DeviceBasedSatelliteRepositoryImpl.this;
            CoroutineTracingKt.launchTraced$default(deviceBasedSatelliteRepositoryImpl3.scope, null, deviceBasedSatelliteRepositoryImpl3.bgDispatcher, null, new AnonymousClass3(deviceBasedSatelliteRepositoryImpl3, null), 5);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
        public static final void access$e(LogBuffer logBuffer, String str, Throwable th) {
            logBuffer.log("DeviceBasedSatelliteRepo", LogLevel.ERROR, str, th);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.satellite.data.prod.DeviceBasedSatelliteRepositoryImpl$isSatelliteAllowedForCurrentLocation$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final /* synthetic */ class C07981 extends FunctionReferenceImpl implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        public final Flow invoke(SatelliteManager satelliteManager) {
            DeviceBasedSatelliteRepositoryImpl deviceBasedSatelliteRepositoryImpl = (DeviceBasedSatelliteRepositoryImpl) this.receiver;
            deviceBasedSatelliteRepositoryImpl.getClass();
            return FlowKt.flowOn(FlowConflatedKt.conflatedCallbackFlow(new DeviceBasedSatelliteRepositoryImpl$isSatelliteAvailableFlow$1(satelliteManager, deviceBasedSatelliteRepositoryImpl, null)), deviceBasedSatelliteRepositoryImpl.bgDispatcher);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.satellite.data.prod.DeviceBasedSatelliteRepositoryImpl$isSatelliteProvisioned$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final /* synthetic */ class C07991 extends FunctionReferenceImpl implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        public final Flow invoke(SatelliteManager satelliteManager) {
            DeviceBasedSatelliteRepositoryImpl deviceBasedSatelliteRepositoryImpl = (DeviceBasedSatelliteRepositoryImpl) this.receiver;
            deviceBasedSatelliteRepositoryImpl.getClass();
            return FlowKt.flowOn(FlowConflatedKt.conflatedCallbackFlow(new DeviceBasedSatelliteRepositoryImpl$satelliteProvisioned$1(satelliteManager, deviceBasedSatelliteRepositoryImpl, null)), deviceBasedSatelliteRepositoryImpl.bgDispatcher);
        }
    }

    public DeviceBasedSatelliteRepositoryImpl(Optional optional, TelephonyManager telephonyManager, CoroutineDispatcher coroutineDispatcher, CoroutineScope coroutineScope, LogBuffer logBuffer, LogBuffer logBuffer2, SystemClock systemClock, Resources resources) {
        CoroutineScope coroutineScope2;
        this.bgDispatcher = coroutineDispatcher;
        this.scope = coroutineScope;
        this.logBuffer = logBuffer;
        this.verboseLogBuffer = logBuffer2;
        this.systemClock = systemClock;
        this.isOpportunisticSatelliteIconEnabled = resources.getBoolean(R.bool.config_showOpportunisticSatelliteIcon);
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(SatelliteSupport.Unknown.INSTANCE);
        this.satelliteSupport = stateFlowImplMutableStateFlow;
        ReadonlyStateFlow readonlyStateFlowStateIn = FlowKt.stateIn(FlowKt.flowOn(FlowConflatedKt.conflatedCallbackFlow(new DeviceBasedSatelliteRepositoryImpl$radioPowerState$1(telephonyManager, this, null)), coroutineDispatcher), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), 2);
        this.radioPowerState = readonlyStateFlowStateIn;
        SafeFlow safeFlowPairwise = com.android.systemui.util.kotlin.FlowKt.pairwise(readonlyStateFlowStateIn);
        DeviceBasedSatelliteRepositoryImpl$special$$inlined$mapNotNull$1 deviceBasedSatelliteRepositoryImpl$special$$inlined$mapNotNull$1 = new DeviceBasedSatelliteRepositoryImpl$special$$inlined$mapNotNull$1();
        deviceBasedSatelliteRepositoryImpl$special$$inlined$mapNotNull$1.$this_unsafeTransform$inlined = safeFlowPairwise;
        VarHandle.storeStoreFence();
        FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart = FlowKt.onStart(deviceBasedSatelliteRepositoryImpl$special$$inlined$mapNotNull$1, new DeviceBasedSatelliteRepositoryImpl$telephonyProcessCrashedEvent$2(2, null));
        this.telephonyProcessCrashedEvent = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart;
        SatelliteManager satelliteManager = (SatelliteManager) optional.orElse(null);
        this.satelliteManager = satelliteManager;
        if (satelliteManager != null) {
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, coroutineDispatcher, null, new AnonymousClass1(null), 5);
            coroutineScope2 = coroutineScope;
        } else {
            coroutineScope2 = coroutineScope;
            logBuffer.commit(logBuffer.obtain("DeviceBasedSatelliteRepo", LogLevel.INFO, new DeviceBasedSatelliteRepositoryImpl$$ExternalSyntheticLambda0(0), null));
            stateFlowImplMutableStateFlow.updateState(null, SatelliteSupport.NotSupported.INSTANCE);
        }
        C07981 c07981 = new C07981(1, this, DeviceBasedSatelliteRepositoryImpl.class, "isSatelliteAvailableFlow", "isSatelliteAvailableFlow(Landroid/telephony/satellite/SatelliteManager;)Lkotlinx/coroutines/flow/Flow;", 0);
        Boolean bool = Boolean.FALSE;
        this.isSatelliteAllowedForCurrentLocation = FlowKt.stateIn(FlowKt.transformLatest(stateFlowImplMutableStateFlow, new SatelliteSupport$Companion$whenSupported$$inlined$flatMapLatest$1(null, flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart, FlowKt.flowOf(bool), c07981)), coroutineScope2, SharingStarted.Companion.Lazily, bool);
        this.satelliteIsSupportedCallback = satelliteManager == null ? FlowKt.flowOf(bool) : FlowConflatedKt.conflatedCallbackFlow(new DeviceBasedSatelliteRepositoryImpl$satelliteIsSupportedCallback$1(this, null));
        ChannelFlowTransformLatest channelFlowTransformLatestTransformLatest = FlowKt.transformLatest(stateFlowImplMutableStateFlow, new SatelliteSupport$Companion$whenSupported$$inlined$flatMapLatest$1(null, flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart, FlowKt.flowOf(bool), new C07991(1, this, DeviceBasedSatelliteRepositoryImpl.class, "satelliteProvisioned", "satelliteProvisioned(Landroid/telephony/satellite/SatelliteManager;)Lkotlinx/coroutines/flow/Flow;", 0)));
        StartedEagerly startedEagerly = SharingStarted.Companion.Eagerly;
        this.isSatelliteProvisioned = FlowKt.stateIn(channelFlowTransformLatestTransformLatest, coroutineScope2, startedEagerly, bool);
        DeviceBasedSatelliteRepositoryImpl$connectionState$1 deviceBasedSatelliteRepositoryImpl$connectionState$1 = new DeviceBasedSatelliteRepositoryImpl$connectionState$1(1, this, DeviceBasedSatelliteRepositoryImpl.class, "connectionStateFlow", "connectionStateFlow(Landroid/telephony/satellite/SatelliteManager;)Lkotlinx/coroutines/flow/Flow;", 0);
        SatelliteConnectionState satelliteConnectionState = SatelliteConnectionState.Off;
        this.connectionState = FlowKt.stateIn(FlowKt.transformLatest(stateFlowImplMutableStateFlow, new SatelliteSupport$Companion$whenSupported$$inlined$flatMapLatest$1(null, flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart, FlowKt.flowOf(satelliteConnectionState), deviceBasedSatelliteRepositoryImpl$connectionState$1)), coroutineScope2, startedEagerly, satelliteConnectionState);
        this.signalStrength = FlowKt.stateIn(FlowKt.transformLatest(stateFlowImplMutableStateFlow, new SatelliteSupport$Companion$whenSupported$$inlined$flatMapLatest$1(null, flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart, FlowKt.flowOf(0), new DeviceBasedSatelliteRepositoryImpl$signalStrength$1(1, this, DeviceBasedSatelliteRepositoryImpl.class, "signalStrengthFlow", "signalStrengthFlow(Landroid/telephony/satellite/SatelliteManager;)Lkotlinx/coroutines/flow/Flow;", 0))), coroutineScope2, startedEagerly, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$checkSatelliteSupportAfterMinUptime(com.android.systemui.statusbar.pipeline.satellite.data.prod.DeviceBasedSatelliteRepositoryImpl r11, android.telephony.satellite.SatelliteManager r12, kotlin.coroutines.jvm.internal.ContinuationImpl r13) {
        /*
            com.android.systemui.log.LogBuffer r0 = r11.logBuffer
            boolean r1 = r13 instanceof com.android.systemui.statusbar.pipeline.satellite.data.prod.DeviceBasedSatelliteRepositoryImpl$checkSatelliteSupportAfterMinUptime$1
            if (r1 == 0) goto L15
            r1 = r13
            com.android.systemui.statusbar.pipeline.satellite.data.prod.DeviceBasedSatelliteRepositoryImpl$checkSatelliteSupportAfterMinUptime$1 r1 = (com.android.systemui.statusbar.pipeline.satellite.data.prod.DeviceBasedSatelliteRepositoryImpl$checkSatelliteSupportAfterMinUptime$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.label = r2
            goto L1a
        L15:
            com.android.systemui.statusbar.pipeline.satellite.data.prod.DeviceBasedSatelliteRepositoryImpl$checkSatelliteSupportAfterMinUptime$1 r1 = new com.android.systemui.statusbar.pipeline.satellite.data.prod.DeviceBasedSatelliteRepositoryImpl$checkSatelliteSupportAfterMinUptime$1
            r1.<init>(r11, r13)
        L1a:
            java.lang.Object r13 = r1.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r3 = r1.label
            r4 = 0
            r5 = 2
            r6 = 1
            if (r3 == 0) goto L43
            if (r3 == r6) goto L39
            if (r3 != r5) goto L31
            java.lang.Object r11 = r1.L$0
            android.telephony.satellite.SatelliteManager r11 = (android.telephony.satellite.SatelliteManager) r11
            kotlin.ResultKt.throwOnFailure(r13)
            return r13
        L31:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L39:
            long r7 = r1.J$0
            java.lang.Object r12 = r1.L$0
            android.telephony.satellite.SatelliteManager r12 = (android.telephony.satellite.SatelliteManager) r12
            kotlin.ResultKt.throwOnFailure(r13)
            goto L82
        L43:
            kotlin.ResultKt.throwOnFailure(r13)
            com.android.systemui.util.time.SystemClock r13 = r11.systemClock
            com.android.systemui.util.time.impl.SystemClockImpl r13 = (com.android.systemui.util.time.impl.SystemClockImpl) r13
            r13.getClass()
            long r7 = android.os.SystemClock.uptimeMillis()
            long r9 = android.os.Process.getStartUptimeMillis()
            long r7 = r7 - r9
            r9 = 60000(0xea60, double:2.9644E-319)
            long r7 = r9 - r7
            r9 = 0
            int r13 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r13 <= 0) goto L82
            com.android.systemui.statusbar.pipeline.satellite.data.prod.DeviceBasedSatelliteRepositoryImpl$$ExternalSyntheticLambda0 r13 = new com.android.systemui.statusbar.pipeline.satellite.data.prod.DeviceBasedSatelliteRepositoryImpl$$ExternalSyntheticLambda0
            r13.<init>(r6)
            java.lang.String r3 = "DeviceBasedSatelliteRepo"
            com.android.systemui.log.core.LogLevel r9 = com.android.systemui.log.core.LogLevel.INFO
            com.android.systemui.log.core.LogMessage r13 = r0.obtain(r3, r9, r13, r4)
            com.android.systemui.log.LogMessageImpl r13 = (com.android.systemui.log.LogMessageImpl) r13
            r13.long1 = r7
            r0.commit(r13)
            r1.L$0 = r12
            r1.J$0 = r7
            r1.label = r6
            java.lang.Object r13 = kotlinx.coroutines.DelayKt.delay(r7, r1)
            if (r13 != r2) goto L82
            goto Lc1
        L82:
            r1.L$0 = r4
            r1.J$0 = r7
            r1.label = r5
            kotlinx.coroutines.CancellableContinuationImpl r13 = new kotlinx.coroutines.CancellableContinuationImpl
            kotlin.coroutines.Continuation r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r1)
            r13.<init>(r6, r1)
            r13.initCancellability()
            com.android.systemui.statusbar.pipeline.satellite.data.prod.DeviceBasedSatelliteRepositoryImpl$checkSatelliteSupported$2$cb$1 r1 = new com.android.systemui.statusbar.pipeline.satellite.data.prod.DeviceBasedSatelliteRepositoryImpl$checkSatelliteSupported$2$cb$1
            r1.<init>()
            r1.$continuation = r13
            r1.$this_checkSatelliteSupported = r12
            r1.this$0 = r11
            java.lang.invoke.VarHandle.storeStoreFence()
            kotlinx.coroutines.CoroutineDispatcher r11 = r11.bgDispatcher     // Catch: java.lang.Exception -> Lac
            java.util.concurrent.Executor r11 = kotlinx.coroutines.ExecutorsKt.asExecutor(r11)     // Catch: java.lang.Exception -> Lac
            r12.requestIsSupported(r11, r1)     // Catch: java.lang.Exception -> Lac
            goto Lb7
        Lac:
            r11 = move-exception
            java.lang.String r12 = "Exception when checking for satellite support. Assuming it is not supported for this device."
            com.android.systemui.statusbar.pipeline.satellite.data.prod.DeviceBasedSatelliteRepositoryImpl.Companion.access$e(r0, r12, r11)
            com.android.systemui.statusbar.pipeline.satellite.data.prod.SatelliteSupport$NotSupported r11 = com.android.systemui.statusbar.pipeline.satellite.data.prod.SatelliteSupport.NotSupported.INSTANCE
            r13.resumeWith(r11)
        Lb7:
            java.lang.Object r11 = r13.getResult()
            kotlin.coroutines.intrinsics.CoroutineSingletons r12 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            if (r11 != r2) goto Lc0
            goto Lc1
        Lc0:
            r2 = r11
        Lc1:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.pipeline.satellite.data.prod.DeviceBasedSatelliteRepositoryImpl.access$checkSatelliteSupportAfterMinUptime(com.android.systemui.statusbar.pipeline.satellite.data.prod.DeviceBasedSatelliteRepositoryImpl, android.telephony.satellite.SatelliteManager, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    @Override // com.android.systemui.statusbar.pipeline.satellite.data.DeviceBasedSatelliteRepository
    public final StateFlow getConnectionState() {
        return this.connectionState;
    }

    public final MutableStateFlow getSatelliteSupport() {
        return this.satelliteSupport;
    }

    @Override // com.android.systemui.statusbar.pipeline.satellite.data.DeviceBasedSatelliteRepository
    public final StateFlow getSignalStrength() {
        return this.signalStrength;
    }

    @Override // com.android.systemui.statusbar.pipeline.satellite.data.DeviceBasedSatelliteRepository
    public final boolean isOpportunisticSatelliteIconEnabled() {
        return this.isOpportunisticSatelliteIconEnabled;
    }

    @Override // com.android.systemui.statusbar.pipeline.satellite.data.DeviceBasedSatelliteRepository
    public final StateFlow isSatelliteAllowedForCurrentLocation() {
        return this.isSatelliteAllowedForCurrentLocation;
    }

    @Override // com.android.systemui.statusbar.pipeline.satellite.data.DeviceBasedSatelliteRepository
    public final StateFlow isSatelliteProvisioned() {
        return this.isSatelliteProvisioned;
    }
}
