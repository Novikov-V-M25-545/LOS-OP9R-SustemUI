package com.android.systemui.volume.dialog.settings.ui.binder;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageButton;
import androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.volume.dialog.settings.domain.VolumeDialogSettingsButtonInteractor;
import com.android.systemui.volume.dialog.settings.ui.viewmodel.VolumeDialogSettingsButtonViewModel;
import com.android.systemui.volume.dialog.ui.VolumeDialogUiEvent;
import com.android.systemui.volume.dialog.ui.binder.ViewBinder;
import com.android.systemui.volume.dialog.ui.viewmodel.VolumeDialogViewModel;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VolumeDialogSettingsButtonViewBinder implements ViewBinder {
    public VolumeDialogViewModel dialogViewModel;
    public VolumeDialogSettingsButtonViewModel viewModel;

    /* JADX INFO: renamed from: com.android.systemui.volume.dialog.settings.ui.binder.VolumeDialogSettingsButtonViewBinder$bind$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ ImageButton $button;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ImageButton imageButton, Continuation continuation) {
            super(2, continuation);
            this.$button = imageButton;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return VolumeDialogSettingsButtonViewBinder.this.new AnonymousClass1(this.$button, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                throw AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0.m(obj);
            }
            ResultKt.throwOnFailure(obj);
            VolumeDialogViewModel volumeDialogViewModel = VolumeDialogSettingsButtonViewBinder.this.dialogViewModel;
            View[] viewArr = {this.$button};
            this.label = 1;
            volumeDialogViewModel.addTouchableBounds(viewArr, this);
            return coroutineSingletons;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.volume.dialog.settings.ui.binder.VolumeDialogSettingsButtonViewBinder$bind$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ ImageButton $button;
        /* synthetic */ boolean Z$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(ImageButton imageButton, Continuation continuation) {
            super(2, continuation);
            this.$button = imageButton;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$button, continuation);
            anonymousClass2.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            AnonymousClass2 anonymousClass2 = (AnonymousClass2) create(bool, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass2.invokeSuspend(unit);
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
            this.$button.setVisibility(z ? 0 : 8);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.volume.dialog.settings.ui.binder.VolumeDialogSettingsButtonViewBinder$bind$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        final /* synthetic */ ImageButton $button;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(ImageButton imageButton, Continuation continuation) {
            super(2, continuation);
            this.$button = imageButton;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$button, continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass3 anonymousClass3 = (AnonymousClass3) create((Drawable) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass3.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Drawable drawable = (Drawable) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$button.setImageDrawable(drawable);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.volume.dialog.settings.ui.binder.VolumeDialogSettingsButtonViewBinder$bind$4, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass4 implements View.OnClickListener {
        public /* synthetic */ VolumeDialogSettingsButtonViewBinder this$0;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            VolumeDialogSettingsButtonViewModel volumeDialogSettingsButtonViewModel = this.this$0.viewModel;
            VolumeDialogSettingsButtonInteractor volumeDialogSettingsButtonInteractor = volumeDialogSettingsButtonViewModel.interactor;
            volumeDialogSettingsButtonInteractor.desktopAudioTileDetailsFeatureInteractor.getClass();
            volumeDialogSettingsButtonInteractor.volumePanelGlobalStateInteractor.setVisible(true);
            volumeDialogSettingsButtonInteractor.visibilityInteractor.dismissDialog(5);
            volumeDialogSettingsButtonViewModel.uiEventLogger.log(VolumeDialogUiEvent.VOLUME_DIALOG_SETTINGS_CLICK);
        }
    }

    @Override // com.android.systemui.volume.dialog.ui.binder.ViewBinder
    public final void bind(CoroutineScope coroutineScope, View view) {
        ImageButton imageButton = (ImageButton) view.requireViewById(R.id.volume_dialog_settings);
        CoroutineTracingKt.launchTraced$default(coroutineScope, "VDSBVB#addTouchableBounds", null, null, new AnonymousClass1(imageButton, null), 6);
        VolumeDialogSettingsButtonViewModel volumeDialogSettingsButtonViewModel = this.viewModel;
        CoroutineTracingKt.launchInTraced(FlowKt.onEach(volumeDialogSettingsButtonViewModel.isVisible, new AnonymousClass2(imageButton, null)), "VDSBVB#isVisible", coroutineScope);
        CoroutineTracingKt.launchInTraced(FlowKt.onEach(volumeDialogSettingsButtonViewModel.icon, new AnonymousClass3(imageButton, null)), "VDSBVB#icon", coroutineScope);
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        anonymousClass4.this$0 = this;
        VarHandle.storeStoreFence();
        imageButton.setOnClickListener(anonymousClass4);
    }
}
