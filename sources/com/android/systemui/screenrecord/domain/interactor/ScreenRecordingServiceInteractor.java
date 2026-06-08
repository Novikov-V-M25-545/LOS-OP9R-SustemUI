package com.android.systemui.screenrecord.domain.interactor;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.app.tracing.coroutines.flow.FlowExtKt;
import com.android.systemui.biometrics.domain.interactor.UdfpsOverlayInteractor$$ExternalSyntheticOutline0;
import com.android.systemui.screenrecord.ScreenRecordUxController;
import com.android.systemui.screenrecord.domain.ScreenRecordingParameters;
import com.android.systemui.screenrecord.domain.interactor.Status;
import com.android.systemui.screenrecord.service.IScreenRecordingService;
import com.android.systemui.screenrecord.service.IScreenRecordingService$Stub$Proxy;
import com.android.systemui.screenrecord.service.IScreenRecordingServiceCallback;
import com.android.systemui.screenrecord.service.ScreenRecordingService;
import com.android.systemui.user.data.repository.UserRepositoryImpl;
import com.android.systemui.util.kotlin.FlowKt;
import java.lang.invoke.VarHandle;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenRecordingServiceInteractor implements ScreenRecordingStartStopInteractor {
    public final StateFlowImpl _status;
    public final Context context;
    public final StateFlowImpl isServiceBound;
    public final ScreenRecordUxController screenRecordUxController;
    public final StateFlow service;
    public final ServiceCallback serviceCallback = new ServiceCallback();
    public final StateFlow status;
    public final UserRepositoryImpl userRepository;

    /* JADX INFO: renamed from: com.android.systemui.screenrecord.domain.interactor.ScreenRecordingServiceInteractor$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = ScreenRecordingServiceInteractor.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass1 anonymousClass1 = (AnonymousClass1) create((Status) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass1.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Status status = (Status) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            UdfpsOverlayInteractor$$ExternalSyntheticOutline0.m(status instanceof Status.Started, ScreenRecordingServiceInteractor.this.isServiceBound, null);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.screenrecord.domain.interactor.ScreenRecordingServiceInteractor$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function3 {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(3, (Continuation) obj3);
            anonymousClass2.L$0 = (Status) obj;
            anonymousClass2.L$1 = (IScreenRecordingService) obj2;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Status status = (Status) this.L$0;
            IScreenRecordingService iScreenRecordingService = (IScreenRecordingService) this.L$1;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            RecordingContext recordingContext = new RecordingContext();
            recordingContext.status = status;
            recordingContext.service = iScreenRecordingService;
            VarHandle.storeStoreFence();
            return recordingContext;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.screenrecord.domain.interactor.ScreenRecordingServiceInteractor$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        public AnonymousClass3(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass3 anonymousClass3 = ScreenRecordingServiceInteractor.this.new AnonymousClass3(continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass3 anonymousClass3 = (AnonymousClass3) create((RecordingContext) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass3.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            RecordingContext recordingContext = (RecordingContext) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ScreenRecordingServiceInteractor screenRecordingServiceInteractor = ScreenRecordingServiceInteractor.this;
            IScreenRecordingService iScreenRecordingService = recordingContext.service;
            if (iScreenRecordingService != null) {
                Status status = recordingContext.status;
                if (status instanceof Status.Started) {
                    ScreenRecordingParameters screenRecordingParameters = ((Status.Started) status).parameters;
                    iScreenRecordingService.startRecording(screenRecordingParameters.captureTarget, screenRecordingParameters.audioSource.ordinal(), screenRecordingParameters.displayId, screenRecordingParameters.shouldShowTaps, screenRecordingParameters.lowQuality, screenRecordingParameters.longerDuration, screenRecordingParameters.hevc);
                    screenRecordingServiceInteractor.screenRecordUxController.updateState(true);
                } else if (status instanceof Status.Stopped) {
                    iScreenRecordingService.stopRecording(((Status.Stopped) status).reason);
                    screenRecordingServiceInteractor.screenRecordUxController.updateState(false);
                } else if (!(status instanceof Status.Initial)) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Connection implements ServiceConnection {
        public ScreenRecordingServiceInteractor$bindService$1$$ExternalSyntheticLambda0 onServiceReceived;

        @Override // android.content.ServiceConnection
        public final void onBindingDied(ComponentName componentName) {
            this.onServiceReceived.invoke(null);
        }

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
        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            IScreenRecordingService iScreenRecordingService;
            ScreenRecordingServiceInteractor$bindService$1$$ExternalSyntheticLambda0 screenRecordingServiceInteractor$bindService$1$$ExternalSyntheticLambda0 = this.onServiceReceived;
            int i = ScreenRecordingService.BinderInterface.$r8$clinit;
            if (iBinder == null) {
                iScreenRecordingService = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.android.systemui.screenrecord.service.IScreenRecordingService");
                if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IScreenRecordingService)) {
                    IScreenRecordingService$Stub$Proxy iScreenRecordingService$Stub$Proxy = new IScreenRecordingService$Stub$Proxy();
                    iScreenRecordingService$Stub$Proxy.mRemote = iBinder;
                    iScreenRecordingService = iScreenRecordingService$Stub$Proxy;
                } else {
                    iScreenRecordingService = (IScreenRecordingService) iInterfaceQueryLocalInterface;
                }
            }
            screenRecordingServiceInteractor$bindService$1$$ExternalSyntheticLambda0.invoke(iScreenRecordingService);
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            this.onServiceReceived.invoke(null);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class RecordingContext {
        public IScreenRecordingService service;
        public Status status;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RecordingContext)) {
                return false;
            }
            RecordingContext recordingContext = (RecordingContext) obj;
            return Intrinsics.areEqual(this.status, recordingContext.status) && Intrinsics.areEqual(this.service, recordingContext.service);
        }

        public final int hashCode() {
            int iHashCode = this.status.hashCode() * 31;
            IScreenRecordingService iScreenRecordingService = this.service;
            return iHashCode + (iScreenRecordingService == null ? 0 : iScreenRecordingService.hashCode());
        }

        public final String toString() {
            return "RecordingContext(status=" + this.status + ", service=" + this.service + ")";
        }
    }

    public ScreenRecordingServiceInteractor(Context context, CoroutineScope coroutineScope, UserRepositoryImpl userRepositoryImpl, ScreenRecordUxController screenRecordUxController) {
        this.context = context;
        this.userRepository = userRepositoryImpl;
        this.screenRecordUxController = screenRecordUxController;
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this.isServiceBound = stateFlowImplMutableStateFlow;
        StateFlow stateFlowStateInTraced = FlowExtKt.stateInTraced(FlowKt.pairwiseBy(kotlinx.coroutines.flow.FlowKt.transformLatest(stateFlowImplMutableStateFlow, new ScreenRecordingServiceInteractor$special$$inlined$flatMapLatest$1(this, null)), new ScreenRecordingServiceInteractor$service$2(this, null)), "ScreenRecordingServiceInteractor#service", coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), null);
        this.service = stateFlowStateInTraced;
        StateFlowImpl stateFlowImplMutableStateFlow2 = StateFlowKt.MutableStateFlow(Status.Initial.INSTANCE);
        this._status = stateFlowImplMutableStateFlow2;
        StateFlow stateFlowTraceAs = FlowExtKt.traceAs("ScreenRecordingServiceInteractor#status", (StateFlow) new ReadonlyStateFlow(stateFlowImplMutableStateFlow2));
        this.status = stateFlowTraceAs;
        CoroutineTracingKt.launchInTraced(kotlinx.coroutines.flow.FlowKt.onEach(kotlinx.coroutines.flow.FlowKt.flowCombine(kotlinx.coroutines.flow.FlowKt.onEach(stateFlowTraceAs, new AnonymousClass1(null)), stateFlowStateInTraced, new AnonymousClass2(3, null)), new AnonymousClass3(null)), "ScreenRecordingServiceInteractor#_status", coroutineScope);
    }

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
    @Override // com.android.systemui.screenrecord.domain.interactor.ScreenRecordingStartStopInteractor
    public final void startRecording(ScreenRecordingParameters screenRecordingParameters) {
        StateFlowImpl stateFlowImpl;
        Object value;
        Object obj;
        do {
            stateFlowImpl = this._status;
            value = stateFlowImpl.getValue();
            Status status = (Status) value;
            boolean z = status instanceof Status.Started;
            obj = status;
            if (!z) {
                Status.Started started = new Status.Started();
                started.parameters = screenRecordingParameters;
                VarHandle.storeStoreFence();
                obj = started;
            }
        } while (!stateFlowImpl.compareAndSet(value, obj));
    }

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
    @Override // com.android.systemui.screenrecord.domain.interactor.ScreenRecordingStartStopInteractor
    public final void stopRecording(int i) {
        StateFlowImpl stateFlowImpl;
        Object value;
        Object obj;
        do {
            stateFlowImpl = this._status;
            value = stateFlowImpl.getValue();
            Status status = (Status) value;
            boolean z = status instanceof Status.Stopped;
            obj = status;
            if (!z) {
                Status.Stopped stopped = new Status.Stopped();
                stopped.reason = i;
                VarHandle.storeStoreFence();
                obj = stopped;
            }
        } while (!stateFlowImpl.compareAndSet(value, obj));
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ServiceCallback extends Binder implements IScreenRecordingServiceCallback {
        public ServiceCallback() {
            attachInterface(this, "com.android.systemui.screenrecord.service.IScreenRecordingServiceCallback");
        }

        @Override // com.android.systemui.screenrecord.service.IScreenRecordingServiceCallback
        public final void onRecordingInterrupted(int i, int i2) {
            ScreenRecordingServiceInteractor.this.stopRecording(i2);
        }

        @Override // android.os.Binder
        public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface("com.android.systemui.screenrecord.service.IScreenRecordingServiceCallback");
            }
            if (i == 1598968902) {
                parcel2.writeString("com.android.systemui.screenrecord.service.IScreenRecordingServiceCallback");
                return true;
            }
            if (i != 1) {
                if (i == 2) {
                    int i3 = parcel.readInt();
                    int i4 = parcel.readInt();
                    parcel.enforceNoDataAvail();
                    onRecordingInterrupted(i3, i4);
                } else {
                    if (i != 3) {
                        return super.onTransact(i, parcel, parcel2, i2);
                    }
                    parcel.enforceNoDataAvail();
                }
            }
            return true;
        }

        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return this;
        }

        @Override // com.android.systemui.screenrecord.service.IScreenRecordingServiceCallback
        public final void onRecordingStarted() {
        }

        @Override // com.android.systemui.screenrecord.service.IScreenRecordingServiceCallback
        public final void onRecordingSaved(Uri uri, Icon icon) {
        }
    }
}
