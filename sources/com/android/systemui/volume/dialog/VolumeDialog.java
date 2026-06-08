package com.android.systemui.volume.dialog;

import android.os.Bundle;
import android.provider.Settings;
import android.view.MotionEvent;
import android.view.Window;
import androidx.activity.ComponentDialog;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.volume.dialog.domain.interactor.VolumeDialogVisibilityInteractor;
import com.android.wm.shell.R;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScopeKt;
import lineageos.providers.LineageSettings;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VolumeDialog extends ComponentDialog {
    public DaggerReferenceGlobalRootComponent.VolumeDialogComponentFactory componentFactory;
    public boolean isVolumeDialogVertical;
    public VolumeDialogVisibilityInteractor visibilityInteractor;
    public boolean volumePanelOnLeft;
    public VolumeDialog$volumePanelOnLeftObserver$1 volumePanelOnLeftObserver;

    /* JADX INFO: renamed from: com.android.systemui.volume.dialog.VolumeDialog$onCreate$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        int I$0;
        int I$1;
        Object L$0;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return VolumeDialog.this.new AnonymousClass1((Continuation) obj3).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                VolumeDialog$onCreate$1$invokeSuspend$$inlined$coroutineScopeTraced$1 volumeDialog$onCreate$1$invokeSuspend$$inlined$coroutineScopeTraced$1 = new VolumeDialog$onCreate$1$invokeSuspend$$inlined$coroutineScopeTraced$1(null, "[Volume]dialog", VolumeDialog.this);
                this.L$0 = null;
                this.I$0 = 0;
                this.I$1 = 0;
                this.label = 1;
                if (CoroutineScopeKt.coroutineScope(this, volumeDialog$onCreate$1$invokeSuspend$$inlined$coroutineScopeTraced$1) == coroutineSingletons) {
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

    public final void applyLayoutAndGravity() {
        Window window = getWindow();
        if (window == null) {
            return;
        }
        int i = this.volumePanelOnLeft ? 3 : 5;
        window.getDecorView().setLayoutDirection(this.volumePanelOnLeft ? 1 : 0);
        if (this.isVolumeDialogVertical) {
            window.setLayout(-2, -1);
            window.setGravity(i);
        } else {
            window.setLayout(-1, -2);
            window.setGravity(i | 48);
        }
    }

    @Override // androidx.activity.ComponentDialog, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (this.isVolumeDialogVertical) {
            setContentView(R.layout.volume_dialog);
        } else {
            setContentView(R.layout.volume_dialog_horizontal);
        }
        RepeatWhenAttachedKt.repeatWhenAttached$default(requireViewById(R.id.volume_dialog), null, new AnonymousClass1(null), 3);
    }

    @Override // androidx.activity.ComponentDialog, android.app.Dialog
    public final void onStart() {
        super.onStart();
        getContext().getContentResolver().registerContentObserver(Settings.NameValueTable.getUriFor(LineageSettings.Secure.CONTENT_URI, "volume_panel_on_left"), false, this.volumePanelOnLeftObserver, -1);
        this.volumePanelOnLeft = LineageSettings.Secure.getIntForUser(getContext().getContentResolver(), "volume_panel_on_left", 0, -2) != 0;
        applyLayoutAndGravity();
    }

    @Override // androidx.activity.ComponentDialog, android.app.Dialog
    public final void onStop() {
        super.onStop();
        getContext().getContentResolver().unregisterContentObserver(this.volumePanelOnLeftObserver);
    }

    @Override // android.app.Dialog
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isShowing() || motionEvent.getAction() != 4) {
            return false;
        }
        this.visibilityInteractor.dismissDialog(1);
        return true;
    }
}
