package com.android.systemui.communal;

import android.app.DreamManager;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.CoreStartable;
import com.android.systemui.common.domain.interactor.BatteryInteractorDeprecated;
import com.android.systemui.communal.posturing.domain.interactor.PosturingInteractor;
import com.android.systemui.dreams.domain.interactor.DreamSettingsInteractor;
import com.android.systemui.log.table.DiffableExtensionsKt;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.statusbar.commandline.Command;
import com.android.systemui.statusbar.commandline.CommandRegistry;
import com.android.systemui.statusbar.pipeline.battery.domain.interactor.BatteryInteractor;
import com.android.systemui.util.kotlin.BooleanFlowOperators;
import com.android.systemui.util.wakelock.WakeLock;
import com.android.systemui.utils.coroutines.flow.LatestConflatedKt;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SafeFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DevicePosturingListener implements CoreStartable {
    public final CoroutineScope bgScope;
    public final DevicePosturingCommand command;
    public final CommandRegistry commandRegistry;
    public final DreamManager dreamManager;
    public final ReadonlyStateFlow isDevicePluggedIn;
    public final Flow mayBePosturedSoon;
    public final Flow postured;
    public final PosturingInteractor posturingInteractor;
    public final PowerInteractor powerInteractor;
    public final TableLogBuffer tableLogBuffer;
    public final Lazy wakeLock$delegate;
    public final WakeLock.Builder wakeLockBuilder;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DevicePosturingCommand implements Command {
        public /* synthetic */ DevicePosturingListener this$0;

        /* JADX WARN: Removed duplicated region for block: B:24:0x0057  */
        @Override // com.android.systemui.statusbar.commandline.Command
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void execute(java.io.PrintWriter r6, java.util.List r7) {
            /*
                r5 = this;
                r0 = 0
                java.lang.Object r7 = kotlin.collections.CollectionsKt.getOrNull(r0, r7)
                java.lang.String r7 = (java.lang.String) r7
                java.lang.String r1 = "Usage: $ adb shell cmd statusbar device-postured <true|false|clear>"
                if (r7 == 0) goto L72
                java.util.Locale r2 = java.util.Locale.ROOT
                java.lang.String r3 = r7.toLowerCase(r2)
                java.lang.String r4 = "help"
                boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r4)
                if (r3 == 0) goto L1a
                goto L72
            L1a:
                java.lang.String r7 = r7.toLowerCase(r2)
                int r2 = r7.hashCode()
                r3 = 3569038(0x36758e, float:5.001287E-39)
                r4 = 0
                if (r2 == r3) goto L4e
                r3 = 94746189(0x5a5b64d, float:1.5583492E-35)
                if (r2 == r3) goto L42
                r3 = 97196323(0x5cb1923, float:1.9099262E-35)
                if (r2 == r3) goto L33
                goto L57
            L33:
                java.lang.String r2 = "false"
                boolean r7 = r7.equals(r2)
                if (r7 != 0) goto L3c
                goto L57
            L3c:
                com.android.systemui.communal.posturing.shared.model.PosturedState$NotPostured r6 = new com.android.systemui.communal.posturing.shared.model.PosturedState$NotPostured
                r6.<init>(r0, r0)
                goto L63
            L42:
                java.lang.String r0 = "clear"
                boolean r7 = r7.equals(r0)
                if (r7 != 0) goto L4b
                goto L57
            L4b:
                com.android.systemui.communal.posturing.shared.model.PosturedState$Unknown r6 = com.android.systemui.communal.posturing.shared.model.PosturedState.Unknown.INSTANCE
                goto L63
            L4e:
                java.lang.String r0 = "true"
                boolean r7 = r7.equals(r0)
                if (r7 != 0) goto L61
            L57:
                java.lang.String r7 = "Invalid argument!"
                r6.println(r7)
                r6.println(r1)
                r6 = r4
                goto L63
            L61:
                com.android.systemui.communal.posturing.shared.model.PosturedState$Postured r6 = com.android.systemui.communal.posturing.shared.model.PosturedState.Postured.INSTANCE
            L63:
                if (r6 == 0) goto L71
                com.android.systemui.communal.DevicePosturingListener r5 = r5.this$0
                com.android.systemui.communal.posturing.domain.interactor.PosturingInteractor r5 = r5.posturingInteractor
                kotlinx.coroutines.flow.StateFlowImpl r5 = r5.debugPostured
                r5.getClass()
                r5.updateState(r4, r6)
            L71:
                return
            L72:
                r6.println(r1)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.DevicePosturingListener.DevicePosturingCommand.execute(java.io.PrintWriter, java.util.List):void");
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.communal.DevicePosturingListener$start$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        /* synthetic */ boolean Z$0;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = DevicePosturingListener.this.new AnonymousClass1(continuation);
            anonymousClass1.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            AnonymousClass1 anonymousClass1 = (AnonymousClass1) create(bool, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass1.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            DevicePosturingListener.this.dreamManager.setDevicePostured(z);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.communal.DevicePosturingListener$start$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.android.systemui.communal.DevicePosturingListener$start$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C01012 extends SuspendLambda implements Function2 {
            /* synthetic */ boolean Z$0;
            int label;

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C01012 c01012 = new C01012(2, continuation);
                c01012.Z$0 = ((Boolean) obj).booleanValue();
                return c01012;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return ((C01012) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                boolean z = this.Z$0;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Boolean.valueOf(!z);
            }
        }

        /* JADX INFO: renamed from: com.android.systemui.communal.DevicePosturingListener$start$2$3, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass3 implements FlowCollector {
            public /* synthetic */ DevicePosturingListener this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                DevicePosturingListener devicePosturingListener = this.this$0;
                if (zBooleanValue) {
                    ((WakeLock) devicePosturingListener.wakeLock$delegate.getValue()).acquire("DevicePosturingListener");
                } else {
                    ((WakeLock) devicePosturingListener.wakeLock$delegate.getValue()).release("DevicePosturingListener");
                }
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return DevicePosturingListener.this.new AnonymousClass2(continuation);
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
                Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(FlowKt.dropWhile(FlowKt.debounceDuration(DevicePosturingListener.this.mayBePosturedSoon, new DevicePosturingListener$start$2$$ExternalSyntheticLambda0()), new C01012(2, null)));
                DevicePosturingListener devicePosturingListener = DevicePosturingListener.this;
                AnonymousClass3 anonymousClass3 = new AnonymousClass3();
                anonymousClass3.this$0 = devicePosturingListener;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (flowDistinctUntilChanged.collect(anonymousClass3, this) == coroutineSingletons) {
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

    public DevicePosturingListener(CommandRegistry commandRegistry, DreamManager dreamManager, PosturingInteractor posturingInteractor, DreamSettingsInteractor dreamSettingsInteractor, BatteryInteractorDeprecated batteryInteractorDeprecated, BatteryInteractor batteryInteractor, CoroutineScope coroutineScope, TableLogBuffer tableLogBuffer, WakeLock.Builder builder, PowerInteractor powerInteractor) {
        this.commandRegistry = commandRegistry;
        this.dreamManager = dreamManager;
        this.posturingInteractor = posturingInteractor;
        this.bgScope = coroutineScope;
        this.tableLogBuffer = tableLogBuffer;
        this.wakeLockBuilder = builder;
        this.powerInteractor = powerInteractor;
        DevicePosturingCommand devicePosturingCommand = new DevicePosturingCommand();
        devicePosturingCommand.this$0 = this;
        VarHandle.storeStoreFence();
        this.command = devicePosturingCommand;
        DevicePosturingListener$$ExternalSyntheticLambda0 devicePosturingListener$$ExternalSyntheticLambda0 = new DevicePosturingListener$$ExternalSyntheticLambda0(0);
        devicePosturingListener$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.wakeLock$delegate = LazyKt__LazyJVMKt.lazy(devicePosturingListener$$ExternalSyntheticLambda0);
        ReadonlyStateFlow readonlyStateFlow = batteryInteractor.isPluggedIn;
        this.isDevicePluggedIn = readonlyStateFlow;
        Flow flow = dreamSettingsInteractor.whenToDream;
        DevicePosturingListener$special$$inlined$map$1 devicePosturingListener$special$$inlined$map$1 = new DevicePosturingListener$special$$inlined$map$1();
        devicePosturingListener$special$$inlined$map$1.$this_unsafeTransform$inlined = flow;
        VarHandle.storeStoreFence();
        Flow flowAllOf = BooleanFlowOperators.allOf(readonlyStateFlow, devicePosturingListener$special$$inlined$map$1);
        this.postured = LatestConflatedKt.flatMapLatestConflated(flowAllOf, new DevicePosturingListener$postured$1(this, null));
        this.mayBePosturedSoon = LatestConflatedKt.flatMapLatestConflated(flowAllOf, new DevicePosturingListener$mayBePosturedSoon$1(this, null));
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        SafeFlow safeFlowLogDiffsForTable = DiffableExtensionsKt.logDiffsForTable((Flow) this.isDevicePluggedIn, this.tableLogBuffer, "", "isDevicePluggedIn", false);
        CoroutineScope coroutineScope = this.bgScope;
        CoroutineTracingKt.launchInTraced(safeFlowLogDiffsForTable, "DevicePosturingListener#collectIsDevicePluggedIn", coroutineScope);
        CoroutineTracingKt.launchInTraced(FlowKt.onEach(FlowKt.distinctUntilChanged(this.postured), new AnonymousClass1(null)), "DevicePosturingListener#collectPostured", coroutineScope);
        CoroutineTracingKt.launchTraced$default(this.bgScope, "DevicePosturingListener#collectMayBePosturedSoon", null, null, new AnonymousClass2(null), 6);
        DevicePosturingListener$$ExternalSyntheticLambda0 devicePosturingListener$$ExternalSyntheticLambda0 = new DevicePosturingListener$$ExternalSyntheticLambda0(1);
        devicePosturingListener$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.commandRegistry.registerCommand("device-postured", devicePosturingListener$$ExternalSyntheticLambda0);
    }
}
