package com.android.systemui.bluetooth.qsdialog;

import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.android.systemui.bluetooth.ui.viewModel.AudioSharingDialogState;
import com.android.systemui.bluetooth.ui.viewModel.AudioSharingDialogViewModel;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import java.lang.invoke.VarHandle;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class AudioSharingDialogDelegate$beforeCreate$1$job$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ SystemUIDialog $dialog;
    final /* synthetic */ TextView $shareAudioButton;
    final /* synthetic */ TextView $subtitleTextView;
    final /* synthetic */ Button $switchActiveButton;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ AudioSharingDialogDelegate this$0;

    /* JADX INFO: renamed from: com.android.systemui.bluetooth.qsdialog.AudioSharingDialogDelegate$beforeCreate$1$job$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements FlowCollector {
        public /* synthetic */ SystemUIDialog $dialog;
        public /* synthetic */ TextView $shareAudioButton;
        public /* synthetic */ TextView $subtitleTextView;
        public /* synthetic */ Button $switchActiveButton;
        public /* synthetic */ AudioSharingDialogViewModel $viewModel;
        public /* synthetic */ AudioSharingDialogDelegate this$0;

        /* JADX INFO: renamed from: com.android.systemui.bluetooth.qsdialog.AudioSharingDialogDelegate$beforeCreate$1$job$1$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class ViewOnClickListenerC00751 implements View.OnClickListener {
            public /* synthetic */ SystemUIDialog $dialog;
            public final /* synthetic */ int $r8$classId;
            public /* synthetic */ AudioSharingDialogViewModel $viewModel;
            public /* synthetic */ AudioSharingDialogDelegate this$0;

            public /* synthetic */ ViewOnClickListenerC00751(int i) {
                this.$r8$classId = i;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (this.$r8$classId) {
                    case 0:
                        this.$viewModel.switchActiveClicked();
                        this.this$0.uiEventLogger.log(BluetoothTileDialogUiEvent.AUDIO_SHARING_DIALOG_SWITCH_ACTIVE_CLICKED);
                        this.$dialog.dismiss();
                        break;
                    default:
                        this.$viewModel.shareAudioClicked();
                        this.this$0.uiEventLogger.log(BluetoothTileDialogUiEvent.AUDIO_SHARING_DIALOG_SHARE_AUDIO_CLICKED);
                        this.$dialog.dismiss();
                        break;
                }
            }
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            AudioSharingDialogState audioSharingDialogState = (AudioSharingDialogState) obj;
            AudioSharingDialogDelegate audioSharingDialogDelegate = this.this$0;
            AudioSharingDialogViewModel audioSharingDialogViewModel = this.$viewModel;
            SystemUIDialog systemUIDialog = this.$dialog;
            if (audioSharingDialogState instanceof AudioSharingDialogState.Hide) {
                systemUIDialog.dismiss();
            } else {
                if (!(audioSharingDialogState instanceof AudioSharingDialogState.Show)) {
                    throw new NoWhenBranchMatchedException();
                }
                AudioSharingDialogState.Show show = (AudioSharingDialogState.Show) audioSharingDialogState;
                this.$subtitleTextView.setText(show.subtitle);
                this.$switchActiveButton.setText(show.switchButtonText);
                Button button = this.$switchActiveButton;
                ViewOnClickListenerC00751 viewOnClickListenerC00751 = new ViewOnClickListenerC00751(0);
                viewOnClickListenerC00751.$viewModel = audioSharingDialogViewModel;
                viewOnClickListenerC00751.this$0 = audioSharingDialogDelegate;
                viewOnClickListenerC00751.$dialog = systemUIDialog;
                VarHandle.storeStoreFence();
                button.setOnClickListener(viewOnClickListenerC00751);
                TextView textView = this.$shareAudioButton;
                ViewOnClickListenerC00751 viewOnClickListenerC007512 = new ViewOnClickListenerC00751(1);
                viewOnClickListenerC007512.$viewModel = audioSharingDialogViewModel;
                viewOnClickListenerC007512.this$0 = audioSharingDialogDelegate;
                viewOnClickListenerC007512.$dialog = systemUIDialog;
                VarHandle.storeStoreFence();
                textView.setOnClickListener(viewOnClickListenerC007512);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioSharingDialogDelegate$beforeCreate$1$job$1(AudioSharingDialogDelegate audioSharingDialogDelegate, SystemUIDialog systemUIDialog, TextView textView, Button button, TextView textView2, Continuation continuation) {
        super(2, continuation);
        this.this$0 = audioSharingDialogDelegate;
        this.$dialog = systemUIDialog;
        this.$subtitleTextView = textView;
        this.$switchActiveButton = button;
        this.$shareAudioButton = textView2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        AudioSharingDialogDelegate$beforeCreate$1$job$1 audioSharingDialogDelegate$beforeCreate$1$job$1 = new AudioSharingDialogDelegate$beforeCreate$1$job$1(this.this$0, this.$dialog, this.$subtitleTextView, this.$switchActiveButton, this.$shareAudioButton, continuation);
        audioSharingDialogDelegate$beforeCreate$1$job$1.L$0 = obj;
        return audioSharingDialogDelegate$beforeCreate$1$job$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AudioSharingDialogDelegate$beforeCreate$1$job$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            AudioSharingDialogDelegate audioSharingDialogDelegate = this.this$0;
            AudioSharingDialogViewModel audioSharingDialogViewModelCreate = audioSharingDialogDelegate.viewModelFactory.create(audioSharingDialogDelegate.cachedBluetoothDevice, coroutineScope);
            Flow flow = audioSharingDialogViewModelCreate.dialogState;
            SystemUIDialog systemUIDialog = this.$dialog;
            TextView textView = this.$subtitleTextView;
            Button button = this.$switchActiveButton;
            TextView textView2 = this.$shareAudioButton;
            AudioSharingDialogDelegate audioSharingDialogDelegate2 = this.this$0;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.$dialog = systemUIDialog;
            anonymousClass1.$subtitleTextView = textView;
            anonymousClass1.$switchActiveButton = button;
            anonymousClass1.$shareAudioButton = textView2;
            anonymousClass1.$viewModel = audioSharingDialogViewModelCreate;
            anonymousClass1.this$0 = audioSharingDialogDelegate2;
            VarHandle.storeStoreFence();
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (flow.collect(anonymousClass1, this) == coroutineSingletons) {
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
