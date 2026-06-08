package com.android.systemui.bluetooth.qsdialog;

import android.bluetooth.BluetoothDevice;
import android.content.Intent;
import android.os.Bundle;
import com.android.internal.logging.UiEventLogger;
import com.android.settingslib.bluetooth.LocalBluetoothManager;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.TransitionAnimator;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AudioSharingDeviceItemActionInteractorImpl implements DeviceItemActionInteractor {
    public final ActivityStarter activityStarter;
    public final AudioSharingInteractor audioSharingInteractor;
    public final CoroutineDispatcher backgroundDispatcher;
    public final DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass57 delegateFactory;
    public final DeviceItemActionInteractorImpl deviceItemActionInteractorImpl;
    public final DialogTransitionAnimator dialogTransitionAnimator;
    public final LocalBluetoothManager localBluetoothManager;
    public final BluetoothTileDialogLogger logger;
    public final CoroutineDispatcher mainDispatcher;
    public final UiEventLogger uiEventLogger;

    /* JADX INFO: renamed from: com.android.systemui.bluetooth.qsdialog.AudioSharingDeviceItemActionInteractorImpl$onActionIconClick$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ DeviceItem $deviceItem;
        final /* synthetic */ Function1 $onIntent;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(DeviceItem deviceItem, Function1 function1, Continuation continuation) {
            super(2, continuation);
            this.$deviceItem = deviceItem;
            this.$onIntent = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AudioSharingDeviceItemActionInteractorImpl.this.new AnonymousClass2(this.$deviceItem, this.$onIntent, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:39:0x00bb A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:40:0x00bc A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r8.label
                kotlin.Unit r2 = kotlin.Unit.INSTANCE
                r3 = 5
                r4 = 4
                r5 = 3
                r6 = 2
                r7 = 1
                if (r1 == 0) goto L33
                if (r1 == r7) goto L2f
                if (r1 == r6) goto L2b
                if (r1 == r5) goto L27
                if (r1 == r4) goto L23
                if (r1 != r3) goto L1b
                kotlin.ResultKt.throwOnFailure(r9)
                return r2
            L1b:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L23:
                kotlin.ResultKt.throwOnFailure(r9)
                return r2
            L27:
                kotlin.ResultKt.throwOnFailure(r9)
                return r2
            L2b:
                kotlin.ResultKt.throwOnFailure(r9)
                return r2
            L2f:
                kotlin.ResultKt.throwOnFailure(r9)
                goto L44
            L33:
                kotlin.ResultKt.throwOnFailure(r9)
                com.android.systemui.bluetooth.qsdialog.AudioSharingDeviceItemActionInteractorImpl r9 = com.android.systemui.bluetooth.qsdialog.AudioSharingDeviceItemActionInteractorImpl.this
                com.android.systemui.bluetooth.qsdialog.AudioSharingInteractor r9 = r9.audioSharingInteractor
                r8.label = r7
                java.lang.Object r9 = r9.audioSharingAvailable(r8)
                if (r9 != r0) goto L44
                goto Lbb
            L44:
                java.lang.Boolean r9 = (java.lang.Boolean) r9
                boolean r9 = r9.booleanValue()
                if (r9 != 0) goto L5d
                com.android.systemui.bluetooth.qsdialog.AudioSharingDeviceItemActionInteractorImpl r9 = com.android.systemui.bluetooth.qsdialog.AudioSharingDeviceItemActionInteractorImpl.this
                com.android.systemui.bluetooth.qsdialog.DeviceItemActionInteractorImpl r9 = r9.deviceItemActionInteractorImpl
                com.android.systemui.bluetooth.qsdialog.DeviceItem r1 = r8.$deviceItem
                kotlin.jvm.functions.Function1 r3 = r8.$onIntent
                r8.label = r6
                java.lang.Object r8 = r9.onActionIconClick(r1, r3, r8)
                if (r8 != r0) goto Lbc
                goto Lbb
            L5d:
                com.android.systemui.bluetooth.qsdialog.DeviceItem r9 = r8.$deviceItem
                com.android.systemui.bluetooth.qsdialog.DeviceItemType r9 = r9.type
                int r9 = r9.ordinal()
                if (r9 == r7) goto L9b
                if (r9 == r6) goto L7a
                com.android.systemui.bluetooth.qsdialog.AudioSharingDeviceItemActionInteractorImpl r9 = com.android.systemui.bluetooth.qsdialog.AudioSharingDeviceItemActionInteractorImpl.this
                com.android.systemui.bluetooth.qsdialog.DeviceItemActionInteractorImpl r9 = r9.deviceItemActionInteractorImpl
                com.android.systemui.bluetooth.qsdialog.DeviceItem r1 = r8.$deviceItem
                kotlin.jvm.functions.Function1 r4 = r8.$onIntent
                r8.label = r3
                java.lang.Object r8 = r9.onActionIconClick(r1, r4, r8)
                if (r8 != r0) goto Lbc
                goto Lbb
            L7a:
                com.android.systemui.bluetooth.qsdialog.AudioSharingDeviceItemActionInteractorImpl r9 = com.android.systemui.bluetooth.qsdialog.AudioSharingDeviceItemActionInteractorImpl.this
                com.android.internal.logging.UiEventLogger r9 = r9.uiEventLogger
                com.android.systemui.bluetooth.qsdialog.BluetoothTileDialogUiEvent r1 = com.android.systemui.bluetooth.qsdialog.BluetoothTileDialogUiEvent.PLUS_ACTION_BUTTON_CLICKED
                r9.log(r1)
                com.android.systemui.bluetooth.qsdialog.AudioSharingDeviceItemActionInteractorImpl r9 = com.android.systemui.bluetooth.qsdialog.AudioSharingDeviceItemActionInteractorImpl.this
                com.android.systemui.bluetooth.qsdialog.BluetoothTileDialogLogger r9 = r9.logger
                com.android.systemui.bluetooth.qsdialog.AudioSharingButtonClick r1 = com.android.systemui.bluetooth.qsdialog.AudioSharingButtonClick.PLUS_BUTTON
                com.android.systemui.bluetooth.qsdialog.DeviceItem r3 = r8.$deviceItem
                r9.logAudioSharingButtonClick(r1, r3)
                com.android.systemui.bluetooth.qsdialog.AudioSharingDeviceItemActionInteractorImpl r9 = com.android.systemui.bluetooth.qsdialog.AudioSharingDeviceItemActionInteractorImpl.this
                com.android.systemui.bluetooth.qsdialog.AudioSharingInteractor r9 = r9.audioSharingInteractor
                r8.label = r4
                java.lang.Object r8 = r9.startAudioSharing(r8)
                if (r8 != r0) goto Lbc
                goto Lbb
            L9b:
                com.android.systemui.bluetooth.qsdialog.AudioSharingDeviceItemActionInteractorImpl r9 = com.android.systemui.bluetooth.qsdialog.AudioSharingDeviceItemActionInteractorImpl.this
                com.android.internal.logging.UiEventLogger r9 = r9.uiEventLogger
                com.android.systemui.bluetooth.qsdialog.BluetoothTileDialogUiEvent r1 = com.android.systemui.bluetooth.qsdialog.BluetoothTileDialogUiEvent.CHECK_MARK_ACTION_BUTTON_CLICKED
                r9.log(r1)
                com.android.systemui.bluetooth.qsdialog.AudioSharingDeviceItemActionInteractorImpl r9 = com.android.systemui.bluetooth.qsdialog.AudioSharingDeviceItemActionInteractorImpl.this
                com.android.systemui.bluetooth.qsdialog.BluetoothTileDialogLogger r9 = r9.logger
                com.android.systemui.bluetooth.qsdialog.AudioSharingButtonClick r1 = com.android.systemui.bluetooth.qsdialog.AudioSharingButtonClick.CHECK_MARK
                com.android.systemui.bluetooth.qsdialog.DeviceItem r3 = r8.$deviceItem
                r9.logAudioSharingButtonClick(r1, r3)
                com.android.systemui.bluetooth.qsdialog.AudioSharingDeviceItemActionInteractorImpl r9 = com.android.systemui.bluetooth.qsdialog.AudioSharingDeviceItemActionInteractorImpl.this
                com.android.systemui.bluetooth.qsdialog.AudioSharingInteractor r9 = r9.audioSharingInteractor
                r8.label = r5
                java.lang.Object r8 = r9.stopAudioSharing(r8)
                if (r8 != r0) goto Lbc
            Lbb:
                return r0
            Lbc:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bluetooth.qsdialog.AudioSharingDeviceItemActionInteractorImpl.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.bluetooth.qsdialog.AudioSharingDeviceItemActionInteractorImpl$onClick$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C05922 extends SuspendLambda implements Function2 {
        final /* synthetic */ DeviceItem $deviceItem;
        final /* synthetic */ SystemUIDialog $dialog;
        boolean Z$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.bluetooth.qsdialog.AudioSharingDeviceItemActionInteractorImpl$onClick$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ DeviceItem $deviceItem;
            final /* synthetic */ SystemUIDialog $dialog;
            int label;
            final /* synthetic */ AudioSharingDeviceItemActionInteractorImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(AudioSharingDeviceItemActionInteractorImpl audioSharingDeviceItemActionInteractorImpl, DeviceItem deviceItem, SystemUIDialog systemUIDialog, Continuation continuation) {
                super(2, continuation);
                this.this$0 = audioSharingDeviceItemActionInteractorImpl;
                this.$deviceItem = deviceItem;
                this.$dialog = systemUIDialog;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.this$0, this.$deviceItem, this.$dialog, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AnonymousClass1 anonymousClass1 = (AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2);
                Unit unit = Unit.INSTANCE;
                anonymousClass1.invokeSuspend(unit);
                return unit;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                SystemUIDialog systemUIDialogCreateDialog = this.this$0.delegateFactory.create(this.$deviceItem.cachedBluetoothDevice).createDialog();
                SystemUIDialog systemUIDialog = this.$dialog;
                if (systemUIDialog != null) {
                    DialogTransitionAnimator dialogTransitionAnimator = this.this$0.dialogTransitionAnimator;
                    TransitionAnimator.Timings timings = DialogTransitionAnimator.TIMINGS;
                    dialogTransitionAnimator.showFromDialog(systemUIDialogCreateDialog, systemUIDialog, null);
                } else {
                    systemUIDialogCreateDialog.show();
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C05922(DeviceItem deviceItem, SystemUIDialog systemUIDialog, Continuation continuation) {
            super(2, continuation);
            this.$deviceItem = deviceItem;
            this.$dialog = systemUIDialog;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AudioSharingDeviceItemActionInteractorImpl.this.new C05922(this.$deviceItem, this.$dialog, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C05922) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:38:0x00d0, code lost:
        
            if (kotlinx.coroutines.BuildersKt.withContext(r4, r6, r10) == r0) goto L77;
         */
        /* JADX WARN: Removed duplicated region for block: B:37:0x00bb  */
        /* JADX WARN: Removed duplicated region for block: B:40:0x00d4  */
        /* JADX WARN: Removed duplicated region for block: B:78:0x0198 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                Method dump skipped, instruction units count: 409
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bluetooth.qsdialog.AudioSharingDeviceItemActionInteractorImpl.C05922.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public AudioSharingDeviceItemActionInteractorImpl(ActivityStarter activityStarter, AudioSharingInteractor audioSharingInteractor, DialogTransitionAnimator dialogTransitionAnimator, LocalBluetoothManager localBluetoothManager, CoroutineDispatcher coroutineDispatcher, CoroutineDispatcher coroutineDispatcher2, BluetoothTileDialogLogger bluetoothTileDialogLogger, UiEventLogger uiEventLogger, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass57 anonymousClass57, DeviceItemActionInteractorImpl deviceItemActionInteractorImpl) {
        this.activityStarter = activityStarter;
        this.audioSharingInteractor = audioSharingInteractor;
        this.dialogTransitionAnimator = dialogTransitionAnimator;
        this.localBluetoothManager = localBluetoothManager;
        this.mainDispatcher = coroutineDispatcher;
        this.backgroundDispatcher = coroutineDispatcher2;
        this.logger = bluetoothTileDialogLogger;
        this.uiEventLogger = uiEventLogger;
        this.delegateFactory = anonymousClass57;
        this.deviceItemActionInteractorImpl = deviceItemActionInteractorImpl;
    }

    public static final void access$launchSettings(AudioSharingDeviceItemActionInteractorImpl audioSharingDeviceItemActionInteractorImpl, BluetoothDevice bluetoothDevice, SystemUIDialog systemUIDialog) {
        audioSharingDeviceItemActionInteractorImpl.getClass();
        Intent intent = new Intent("android.settings.BLUETOOTH_SETTINGS");
        Bundle bundle = new Bundle();
        bundle.putParcelable("BLUETOOTH_DEVICE", bluetoothDevice);
        intent.putExtra(":settings:show_fragment_args", bundle);
        intent.setFlags(32768);
        audioSharingDeviceItemActionInteractorImpl.activityStarter.postStartActivityDismissingKeyguard(intent, 0, systemUIDialog == null ? null : DialogTransitionAnimator.createActivityTransitionController$default(audioSharingDeviceItemActionInteractorImpl.dialogTransitionAnimator, systemUIDialog));
    }

    @Override // com.android.systemui.bluetooth.qsdialog.DeviceItemActionInteractor
    public final Object onActionIconClick(DeviceItem deviceItem, Function1 function1, Continuation continuation) throws Throwable {
        Object objWithContext = BuildersKt.withContext(this.backgroundDispatcher, new AnonymousClass2(deviceItem, function1, null), continuation);
        return objWithContext == CoroutineSingletons.COROUTINE_SUSPENDED ? objWithContext : Unit.INSTANCE;
    }

    @Override // com.android.systemui.bluetooth.qsdialog.DeviceItemActionInteractor
    public final Object onClick(DeviceItem deviceItem, SystemUIDialog systemUIDialog, Continuation continuation) throws Throwable {
        Object objWithContext = BuildersKt.withContext(this.backgroundDispatcher, new C05922(deviceItem, systemUIDialog, null), continuation);
        return objWithContext == CoroutineSingletons.COROUTINE_SUSPENDED ? objWithContext : Unit.INSTANCE;
    }
}
