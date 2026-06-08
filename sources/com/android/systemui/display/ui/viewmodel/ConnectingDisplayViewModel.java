package com.android.systemui.display.ui.viewmodel;

import android.content.Context;
import com.android.systemui.CoreStartable;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.display.data.repository.KioskModeRepositoryImpl;
import com.android.systemui.display.domain.interactor.ConnectedDisplayInteractor$PendingDisplay;
import com.android.systemui.display.domain.interactor.ConnectedDisplayInteractorImpl;
import com.android.systemui.display.ui.view.MirroringConfirmationDialogDelegate;
import com.android.systemui.statusbar.phone.SystemUIBottomSheetDialog;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.util.settings.SecureSettings;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ConnectingDisplayViewModel implements CoreStartable {
    public CoroutineDispatcher bgDispatcher;
    public MirroringConfirmationDialogDelegate.Factory bottomSheetFactoryDeprecated;
    public ConnectedDisplayInteractorImpl connectedDisplayInteractor;
    public Context context;
    public DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass178 delegateFactory;
    public DesktopState desktopState;
    public SystemUIBottomSheetDialog dialog;
    public SystemUIBottomSheetDialog.Factory dialogFactory;
    public SystemUIBottomSheetDialog.WindowLayout.ExternalDisplayDialogWindowLayout externalDisplayDialogWindowLayout;
    public KioskModeRepositoryImpl kioskModeRepository;
    public CoroutineScope scope;
    public SecureSettings secureSettings;

    /* JADX INFO: renamed from: com.android.systemui.display.ui.viewmodel.ConnectingDisplayViewModel$start$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function4 {
        /* synthetic */ Object L$0;
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(4, continuation);
        }

        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            boolean zBooleanValue = ((Boolean) obj2).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
            AnonymousClass1 anonymousClass1 = ConnectingDisplayViewModel.this.new AnonymousClass1((Continuation) obj4);
            anonymousClass1.L$0 = (ConnectedDisplayInteractor$PendingDisplay) obj;
            anonymousClass1.Z$0 = zBooleanValue;
            anonymousClass1.Z$1 = zBooleanValue2;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ConnectedDisplayInteractor$PendingDisplay connectedDisplayInteractor$PendingDisplay = (ConnectedDisplayInteractor$PendingDisplay) this.L$0;
            boolean z = this.Z$0;
            boolean z2 = this.Z$1;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (connectedDisplayInteractor$PendingDisplay == null) {
                    ConnectingDisplayViewModel.this.dismissDialog$1();
                } else {
                    ConnectingDisplayViewModel connectingDisplayViewModel = ConnectingDisplayViewModel.this;
                    this.L$0 = null;
                    this.Z$0 = z;
                    this.Z$1 = z2;
                    this.label = 1;
                    if (ConnectingDisplayViewModel.access$handleNewPendingDisplay(connectingDisplayViewModel, connectedDisplayInteractor$PendingDisplay, z, z2, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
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

    /* JADX WARN: Removed duplicated region for block: B:28:0x008f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0090 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$applyConnectionChoice(com.android.systemui.display.ui.viewmodel.ConnectingDisplayViewModel r8, com.android.systemui.display.domain.interactor.ConnectedDisplayInteractor$PendingDisplay r9, boolean r10, kotlin.coroutines.jvm.internal.ContinuationImpl r11) throws java.lang.Throwable {
        /*
            r8.getClass()
            boolean r0 = r11 instanceof com.android.systemui.display.ui.viewmodel.ConnectingDisplayViewModel$applyConnectionChoice$1
            if (r0 == 0) goto L16
            r0 = r11
            com.android.systemui.display.ui.viewmodel.ConnectingDisplayViewModel$applyConnectionChoice$1 r0 = (com.android.systemui.display.ui.viewmodel.ConnectingDisplayViewModel$applyConnectionChoice$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.android.systemui.display.ui.viewmodel.ConnectingDisplayViewModel$applyConnectionChoice$1 r0 = new com.android.systemui.display.ui.viewmodel.ConnectingDisplayViewModel$applyConnectionChoice$1
            r0.<init>(r8, r11)
        L1b:
            java.lang.Object r11 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            r4 = 3
            r5 = 2
            r6 = 1
            r7 = 0
            if (r2 == 0) goto L4a
            if (r2 == r6) goto L3f
            if (r2 == r5) goto L2f
            if (r2 != r4) goto L37
        L2f:
            java.lang.Object r8 = r0.L$0
            com.android.systemui.display.domain.interactor.ConnectedDisplayInteractor$PendingDisplay r8 = (com.android.systemui.display.domain.interactor.ConnectedDisplayInteractor$PendingDisplay) r8
            kotlin.ResultKt.throwOnFailure(r11)
            return r3
        L37:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3f:
            boolean r10 = r0.Z$0
            java.lang.Object r8 = r0.L$0
            r9 = r8
            com.android.systemui.display.domain.interactor.ConnectedDisplayInteractor$PendingDisplay r9 = (com.android.systemui.display.domain.interactor.ConnectedDisplayInteractor$PendingDisplay) r9
            kotlin.ResultKt.throwOnFailure(r11)
            goto L61
        L4a:
            kotlin.ResultKt.throwOnFailure(r11)
            r0.L$0 = r9
            r0.Z$0 = r10
            r0.label = r6
            kotlinx.coroutines.CoroutineDispatcher r11 = r8.bgDispatcher
            com.android.systemui.display.ui.viewmodel.ConnectingDisplayViewModel$setDisplayMirrorSetting$2 r2 = new com.android.systemui.display.ui.viewmodel.ConnectingDisplayViewModel$setDisplayMirrorSetting$2
            r2.<init>(r10, r8, r7)
            java.lang.Object r11 = kotlinx.coroutines.BuildersKt.withContext(r11, r2, r0)
            if (r11 != r1) goto L61
            goto L8f
        L61:
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r8 = r11.booleanValue()
            if (r8 == 0) goto L77
            r0.L$0 = r7
            r0.Z$0 = r10
            r0.label = r5
            com.android.systemui.display.domain.interactor.ConnectedDisplayInteractorImpl$toInteractorPendingDisplay$1 r9 = (com.android.systemui.display.domain.interactor.ConnectedDisplayInteractorImpl$toInteractorPendingDisplay$1) r9
            r9.enable(r0)
            if (r3 != r1) goto L90
            goto L8f
        L77:
            com.android.systemui.display.domain.interactor.ConnectedDisplayInteractorImpl$toInteractorPendingDisplay$1 r9 = (com.android.systemui.display.domain.interactor.ConnectedDisplayInteractorImpl$toInteractorPendingDisplay$1) r9
            int r8 = r9.id
            java.lang.String r11 = "Failed to update display mirroring, so ignore display "
            java.lang.String r2 = "ConnectingDisplayViewModel"
            androidx.compose.foundation.text.input.internal.RecordingInputConnection$$ExternalSyntheticOutline0.m(r8, r11, r2)
            r0.L$0 = r7
            r0.Z$0 = r10
            r0.label = r4
            com.android.app.displaylib.DisplayRepositoryImpl$pendingDisplay$1$1 r8 = r9.$this_toInteractorPendingDisplay
            r8.ignore()
            if (r3 != r1) goto L90
        L8f:
            return r1
        L90:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.display.ui.viewmodel.ConnectingDisplayViewModel.access$applyConnectionChoice(com.android.systemui.display.ui.viewmodel.ConnectingDisplayViewModel, com.android.systemui.display.domain.interactor.ConnectedDisplayInteractor$PendingDisplay, boolean, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x0126, code lost:
    
        if (r1 == r6) goto L75;
     */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0183 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$handleNewPendingDisplay(com.android.systemui.display.ui.viewmodel.ConnectingDisplayViewModel r20, com.android.systemui.display.domain.interactor.ConnectedDisplayInteractor$PendingDisplay r21, boolean r22, boolean r23, kotlin.coroutines.jvm.internal.ContinuationImpl r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 393
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.display.ui.viewmodel.ConnectingDisplayViewModel.access$handleNewPendingDisplay(com.android.systemui.display.ui.viewmodel.ConnectingDisplayViewModel, com.android.systemui.display.domain.interactor.ConnectedDisplayInteractor$PendingDisplay, boolean, boolean, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final void dismissDialog$1() {
        SystemUIBottomSheetDialog systemUIBottomSheetDialog = this.dialog;
        if (systemUIBottomSheetDialog != null) {
            systemUIBottomSheetDialog.dismiss();
        }
        this.dialog = null;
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
    public final void showNewDialog(ConnectedDisplayInteractor$PendingDisplay connectedDisplayInteractor$PendingDisplay, boolean z, boolean z2) {
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        dismissDialog$1();
        DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass178 anonymousClass178 = this.delegateFactory;
        ConnectingDisplayViewModel$showNewDialog$delegate$1 connectingDisplayViewModel$showNewDialog$delegate$1 = new ConnectingDisplayViewModel$showNewDialog$delegate$1();
        connectingDisplayViewModel$showNewDialog$delegate$1.$saveChoice = ref$BooleanRef;
        VarHandle.storeStoreFence();
        ConnectingDisplayViewModel$showNewDialog$delegate$2 connectingDisplayViewModel$showNewDialog$delegate$2 = new ConnectingDisplayViewModel$showNewDialog$delegate$2(0);
        connectingDisplayViewModel$showNewDialog$delegate$2.this$0 = this;
        connectingDisplayViewModel$showNewDialog$delegate$2.$this_showNewDialog = connectedDisplayInteractor$PendingDisplay;
        connectingDisplayViewModel$showNewDialog$delegate$2.$saveChoice = ref$BooleanRef;
        VarHandle.storeStoreFence();
        ConnectingDisplayViewModel$showNewDialog$delegate$2 connectingDisplayViewModel$showNewDialog$delegate$22 = new ConnectingDisplayViewModel$showNewDialog$delegate$2(1);
        connectingDisplayViewModel$showNewDialog$delegate$22.this$0 = this;
        connectingDisplayViewModel$showNewDialog$delegate$22.$this_showNewDialog = connectedDisplayInteractor$PendingDisplay;
        connectingDisplayViewModel$showNewDialog$delegate$22.$saveChoice = ref$BooleanRef;
        VarHandle.storeStoreFence();
        ConnectingDisplayViewModel$showMirroringDialog$2 connectingDisplayViewModel$showMirroringDialog$2 = new ConnectingDisplayViewModel$showMirroringDialog$2(2);
        connectingDisplayViewModel$showMirroringDialog$2.this$0 = this;
        connectingDisplayViewModel$showMirroringDialog$2.$pendingDisplay = connectedDisplayInteractor$PendingDisplay;
        VarHandle.storeStoreFence();
        ConnectingDisplayViewModel$$ExternalSyntheticLambda0 connectingDisplayViewModel$$ExternalSyntheticLambda0 = new ConnectingDisplayViewModel$$ExternalSyntheticLambda0(0);
        connectingDisplayViewModel$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        SystemUIBottomSheetDialog systemUIBottomSheetDialogCreate$default = SystemUIBottomSheetDialog.Factory.create$default(this.dialogFactory, anonymousClass178.create(z, z2, connectingDisplayViewModel$showNewDialog$delegate$1, connectingDisplayViewModel$showNewDialog$delegate$2, connectingDisplayViewModel$showNewDialog$delegate$22, connectingDisplayViewModel$showMirroringDialog$2, connectingDisplayViewModel$$ExternalSyntheticLambda0), this.externalDisplayDialogWindowLayout, 4);
        SystemUIDialog.registerDismissListener(systemUIBottomSheetDialogCreate$default, null);
        systemUIBottomSheetDialogCreate$default.show();
        this.dialog = systemUIBottomSheetDialogCreate$default;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        ConnectedDisplayInteractorImpl connectedDisplayInteractorImpl = this.connectedDisplayInteractor;
        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1 = connectedDisplayInteractorImpl.pendingDisplay;
        ReadonlyStateFlow readonlyStateFlow = this.kioskModeRepository.isInKioskMode;
        Flow flow = connectedDisplayInteractorImpl.concurrentDisplaysInProgress;
        int i = Duration.$r8$clinit;
        FlowKt.launchIn(FlowKt.combine(FlowKt.debounce(flowKt__ZipKt$combine$$inlined$unsafeFlow$1, DelayKt.m2669toDelayMillisLRDsOJo(DurationKt.toDuration(200, DurationUnit.MILLISECONDS))), readonlyStateFlow, flow, new AnonymousClass1(null)), this.scope);
    }
}
