package com.android.systemui.reardisplay;

import android.content.Context;
import android.hardware.devicestate.DeviceStateManager;
import android.os.Handler;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.systemui.CoreStartable;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.display.domain.interactor.RearDisplayStateInteractor$State;
import com.android.systemui.display.domain.interactor.RearDisplayStateInteractorImpl;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import java.lang.invoke.VarHandle;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.StandaloneCoroutine;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RearDisplayCoreStartable implements CoreStartable, AutoCloseable {
    public final AccessibilityManager accessibilityManager;
    public final LogBuffer buffer;
    public final Context context;
    public final DeviceStateManager deviceStateManager;
    public final Handler handler;
    public final KeyguardUpdateMonitorCallback keyguardCallback;
    public final KeyguardUpdateMonitor keyguardUpdateMonitor;
    public final StateFlowImpl keyguardVisible;
    public final ReadonlyStateFlow keyguardVisibleFlow;
    public final DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass184 rearDisplayInnerDialogDelegateFactory;
    public final RearDisplayStateInteractorImpl rearDisplayStateInteractor;
    public final CoroutineScope scope;
    public StandaloneCoroutine stateChangeListener;

    /* JADX INFO: renamed from: com.android.systemui.reardisplay.RearDisplayCoreStartable$start$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements AccessibilityManager.TouchExplorationStateChangeListener {
        public /* synthetic */ Ref$ObjectRef $touchExplorationEnabled;

        @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
        public final void onTouchExplorationStateChanged(boolean z) {
            ((AtomicBoolean) this.$touchExplorationEnabled.element).set(z);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.reardisplay.RearDisplayCoreStartable$start$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ Ref$ObjectRef $dialog;
        final /* synthetic */ Ref$ObjectRef $touchExplorationEnabled;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.reardisplay.RearDisplayCoreStartable$start$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass1 extends SuspendLambda implements Function3 {
            /* synthetic */ Object L$0;
            /* synthetic */ boolean Z$0;
            int label;

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(3, (Continuation) obj3);
                anonymousClass1.L$0 = (RearDisplayStateInteractor$State) obj;
                anonymousClass1.Z$0 = zBooleanValue;
                return anonymousClass1.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                RearDisplayStateInteractor$State rearDisplayStateInteractor$State = (RearDisplayStateInteractor$State) this.L$0;
                boolean z = this.Z$0;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return new Pair(rearDisplayStateInteractor$State, Boolean.valueOf(z));
            }
        }

        /* JADX INFO: renamed from: com.android.systemui.reardisplay.RearDisplayCoreStartable$start$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C02972 extends SuspendLambda implements Function2 {
            final /* synthetic */ Ref$ObjectRef $dialog;
            final /* synthetic */ Ref$ObjectRef $touchExplorationEnabled;
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ RearDisplayCoreStartable this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C02972(RearDisplayCoreStartable rearDisplayCoreStartable, Ref$ObjectRef ref$ObjectRef, Ref$ObjectRef ref$ObjectRef2, Continuation continuation) {
                super(2, continuation);
                this.this$0 = rearDisplayCoreStartable;
                this.$touchExplorationEnabled = ref$ObjectRef;
                this.$dialog = ref$ObjectRef2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C02972 c02972 = new C02972(this.this$0, this.$touchExplorationEnabled, this.$dialog, continuation);
                c02972.L$0 = obj;
                return c02972;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                C02972 c02972 = (C02972) create((Pair) obj, (Continuation) obj2);
                Unit unit = Unit.INSTANCE;
                c02972.invokeSuspend(unit);
                return unit;
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Pair pair = (Pair) this.L$0;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                RearDisplayStateInteractor$State rearDisplayStateInteractor$State = (RearDisplayStateInteractor$State) pair.component1();
                boolean zBooleanValue = ((Boolean) pair.component2()).booleanValue();
                if (rearDisplayStateInteractor$State instanceof RearDisplayStateInteractor$State.Enabled) {
                    if (!zBooleanValue) {
                        Context contextCreateDisplayContext = this.this$0.context.createDisplayContext(((RearDisplayStateInteractor$State.Enabled) rearDisplayStateInteractor$State).innerDisplay);
                        DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass184 anonymousClass184 = this.this$0.rearDisplayInnerDialogDelegateFactory;
                        contextCreateDisplayContext.getClass();
                        DeviceStateManager deviceStateManager = this.this$0.deviceStateManager;
                        RearDisplayCoreStartable$start$2$2$delegate$1 rearDisplayCoreStartable$start$2$2$delegate$1 = new RearDisplayCoreStartable$start$2$2$delegate$1();
                        rearDisplayCoreStartable$start$2$2$delegate$1.$tmp0 = deviceStateManager;
                        VarHandle.storeStoreFence();
                        RearDisplayInnerDialogDelegate rearDisplayInnerDialogDelegateCreate = anonymousClass184.create(contextCreateDisplayContext, rearDisplayCoreStartable$start$2$2$delegate$1, ((AtomicBoolean) this.$touchExplorationEnabled.element).get());
                        try {
                            Ref$ObjectRef ref$ObjectRef = this.$dialog;
                            SystemUIDialog systemUIDialogCreateDialog = rearDisplayInnerDialogDelegateCreate.createDialog();
                            systemUIDialogCreateDialog.show();
                            ref$ObjectRef.element = systemUIDialogCreateDialog;
                        } catch (WindowManager.InvalidDisplayException e) {
                            this.this$0.buffer.log("RearDisplayCoreStartable", LogLevel.ERROR, "Rear display provided was unavailable", e);
                        }
                    }
                } else {
                    if (!(rearDisplayStateInteractor$State instanceof RearDisplayStateInteractor$State.Disabled)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    SystemUIDialog systemUIDialog = (SystemUIDialog) this.$dialog.element;
                    if (systemUIDialog != null) {
                        systemUIDialog.dismiss();
                    }
                    this.$dialog.element = null;
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Ref$ObjectRef ref$ObjectRef, Ref$ObjectRef ref$ObjectRef2, Continuation continuation) {
            super(2, continuation);
            this.$touchExplorationEnabled = ref$ObjectRef;
            this.$dialog = ref$ObjectRef2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return RearDisplayCoreStartable.this.new AnonymousClass2(this.$touchExplorationEnabled, this.$dialog, continuation);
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
                RearDisplayCoreStartable rearDisplayCoreStartable = RearDisplayCoreStartable.this;
                FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine = FlowKt.flowCombine(rearDisplayCoreStartable.rearDisplayStateInteractor.state, rearDisplayCoreStartable.keyguardVisibleFlow, new AnonymousClass1(3, null));
                C02972 c02972 = new C02972(RearDisplayCoreStartable.this, this.$touchExplorationEnabled, this.$dialog, null);
                this.label = 1;
                if (FlowKt.collectLatest(flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine, c02972, this) == coroutineSingletons) {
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

    public RearDisplayCoreStartable(Context context, DeviceStateManager deviceStateManager, RearDisplayStateInteractorImpl rearDisplayStateInteractorImpl, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass184 anonymousClass184, CoroutineScope coroutineScope, KeyguardUpdateMonitor keyguardUpdateMonitor, AccessibilityManager accessibilityManager, Handler handler, LogBuffer logBuffer) {
        this.context = context;
        this.deviceStateManager = deviceStateManager;
        this.rearDisplayStateInteractor = rearDisplayStateInteractorImpl;
        this.rearDisplayInnerDialogDelegateFactory = anonymousClass184;
        this.scope = coroutineScope;
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        this.accessibilityManager = accessibilityManager;
        this.handler = handler;
        this.buffer = logBuffer;
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this.keyguardVisible = stateFlowImplMutableStateFlow;
        this.keyguardVisibleFlow = new ReadonlyStateFlow(stateFlowImplMutableStateFlow);
        RearDisplayCoreStartable$keyguardCallback$1 rearDisplayCoreStartable$keyguardCallback$1 = new RearDisplayCoreStartable$keyguardCallback$1();
        rearDisplayCoreStartable$keyguardCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.keyguardCallback = rearDisplayCoreStartable$keyguardCallback$1;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        StandaloneCoroutine standaloneCoroutine = this.stateChangeListener;
        if (standaloneCoroutine != null) {
            standaloneCoroutine.cancel(null);
        }
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
        ref$ObjectRef2.element = new AtomicBoolean(false);
        AccessibilityManager accessibilityManager = this.accessibilityManager;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$touchExplorationEnabled = ref$ObjectRef2;
        VarHandle.storeStoreFence();
        accessibilityManager.addTouchExplorationStateChangeListener(anonymousClass1, this.handler);
        this.keyguardUpdateMonitor.registerCallback(this.keyguardCallback);
        this.stateChangeListener = BuildersKt.launch$default(this.scope, null, null, new AnonymousClass2(ref$ObjectRef2, ref$ObjectRef, null), 3);
    }

    public static /* synthetic */ void getKeyguardCallback$annotations() {
    }

    public static /* synthetic */ void getStateChangeListener$annotations() {
    }
}
