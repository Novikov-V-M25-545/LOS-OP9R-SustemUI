package com.android.systemui.bluetooth.qsdialog;

import android.view.View;
import android.widget.ProgressBar;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class BluetoothDetailsContentManager$animateProgressBar$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ boolean $animate;
    int label;
    final /* synthetic */ BluetoothDetailsContentManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BluetoothDetailsContentManager$animateProgressBar$2(boolean z, BluetoothDetailsContentManager bluetoothDetailsContentManager, Continuation continuation) {
        super(2, continuation);
        this.$animate = z;
        this.this$0 = bluetoothDetailsContentManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BluetoothDetailsContentManager$animateProgressBar$2(this.$animate, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BluetoothDetailsContentManager$animateProgressBar$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$animate) {
                BluetoothDetailsContentManager bluetoothDetailsContentManager = this.this$0;
                ProgressBar progressBar = bluetoothDetailsContentManager.progressBarAnimation;
                if (progressBar == null) {
                    progressBar = null;
                }
                if (progressBar.getVisibility() != 0) {
                    ProgressBar progressBar2 = bluetoothDetailsContentManager.progressBarAnimation;
                    if (progressBar2 == null) {
                        progressBar2 = null;
                    }
                    progressBar2.setVisibility(0);
                    if (bluetoothDetailsContentManager.isInDialog) {
                        View view = bluetoothDetailsContentManager.progressBarBackground;
                        (view != null ? view : null).setVisibility(4);
                    }
                }
                return Unit.INSTANCE;
            }
            this.label = 1;
            if (DelayKt.delay(1500L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        BluetoothDetailsContentManager bluetoothDetailsContentManager2 = this.this$0;
        ProgressBar progressBar3 = bluetoothDetailsContentManager2.progressBarAnimation;
        if (progressBar3 == null) {
            progressBar3 = null;
        }
        if (progressBar3.getVisibility() != 4) {
            ProgressBar progressBar4 = bluetoothDetailsContentManager2.progressBarAnimation;
            if (progressBar4 == null) {
                progressBar4 = null;
            }
            progressBar4.setVisibility(4);
            if (bluetoothDetailsContentManager2.isInDialog) {
                View view2 = bluetoothDetailsContentManager2.progressBarBackground;
                (view2 != null ? view2 : null).setVisibility(0);
            }
        }
        return Unit.INSTANCE;
    }
}
