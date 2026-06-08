package com.android.systemui.statusbar.phone;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.Window;
import android.view.WindowManager;
import androidx.activity.ComponentDialog;
import androidx.compose.runtime.ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.common.domain.interactor.SysUIStateDisplaysInteractor;
import com.android.systemui.model.SysUiState;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.ConfigurationControllerExtKt;
import com.android.wm.shell.R;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SystemUIBottomSheetDialog extends ComponentDialog {
    public final ConfigurationController configurationController;
    public final CoroutineScope coroutineScope;
    public final DialogDelegate delegate;
    public final SystemUIDialogManager dialogManager;
    public Job job;
    public final SysUIStateDisplaysInteractor sysUIStateDisplaysInteractor;
    public final WindowLayout windowLayout;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Factory {
        public ConfigurationController configurationController;
        public Context context;
        public CoroutineScope coroutineScope;
        public Lazy defaultWindowLayout;
        public SystemUIDialogManager dialogManager;
        public SysUIStateDisplaysInteractor sysUIStateDisplaysInteractor;

        public static SystemUIBottomSheetDialog create$default(Factory factory, DialogDelegate dialogDelegate, WindowLayout windowLayout, int i) {
            if ((i & 2) != 0) {
                windowLayout = (WindowLayout) factory.defaultWindowLayout.get();
            }
            Context context = factory.context;
            ConfigurationController configurationController = factory.configurationController;
            return new SystemUIBottomSheetDialog(context, factory.coroutineScope, configurationController, dialogDelegate, windowLayout, R.style.Theme_SystemUI_Dialog, factory.dialogManager, factory.sysUIStateDisplaysInteractor);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface WindowLayout {

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class ExternalDisplayDialogWindowLayout implements WindowLayout {
            public ConfigurationController configurationController;
            public Context context;

            @Override // com.android.systemui.statusbar.phone.SystemUIBottomSheetDialog.WindowLayout
            public final Flow calculate() {
                FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart = FlowKt.onStart(ConfigurationControllerExtKt.getOnConfigChanged(this.configurationController), new SystemUIBottomSheetDialog$WindowLayout$ExternalDisplayDialogWindowLayout$calculate$1(this, null));
                SystemUIBottomSheetDialog$WindowLayout$LimitedEdgeToEdge$calculate$$inlined$map$1 systemUIBottomSheetDialog$WindowLayout$LimitedEdgeToEdge$calculate$$inlined$map$1 = new SystemUIBottomSheetDialog$WindowLayout$LimitedEdgeToEdge$calculate$$inlined$map$1(1);
                systemUIBottomSheetDialog$WindowLayout$LimitedEdgeToEdge$calculate$$inlined$map$1.$this_unsafeTransform$inlined = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart;
                systemUIBottomSheetDialog$WindowLayout$LimitedEdgeToEdge$calculate$$inlined$map$1.this$0 = this;
                VarHandle.storeStoreFence();
                return systemUIBottomSheetDialog$WindowLayout$LimitedEdgeToEdge$calculate$$inlined$map$1;
            }
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Layout {
            public final int width;

            public Layout(int i) {
                this.width = i;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Layout) && this.width == ((Layout) obj).width;
            }

            public final int hashCode() {
                return Integer.hashCode(-2) + (Integer.hashCode(this.width) * 31);
            }

            public final String toString() {
                return ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(this.width, "Layout(width=", ", height=-2)");
            }
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class LimitedEdgeToEdge implements WindowLayout {
            public ConfigurationController configurationController;
            public Context context;

            @Override // com.android.systemui.statusbar.phone.SystemUIBottomSheetDialog.WindowLayout
            public final Flow calculate() {
                FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart = FlowKt.onStart(ConfigurationControllerExtKt.getOnConfigChanged(this.configurationController), new SystemUIBottomSheetDialog$WindowLayout$LimitedEdgeToEdge$calculate$1(this, null));
                SystemUIBottomSheetDialog$WindowLayout$LimitedEdgeToEdge$calculate$$inlined$map$1 systemUIBottomSheetDialog$WindowLayout$LimitedEdgeToEdge$calculate$$inlined$map$1 = new SystemUIBottomSheetDialog$WindowLayout$LimitedEdgeToEdge$calculate$$inlined$map$1(0);
                systemUIBottomSheetDialog$WindowLayout$LimitedEdgeToEdge$calculate$$inlined$map$1.$this_unsafeTransform$inlined = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart;
                systemUIBottomSheetDialog$WindowLayout$LimitedEdgeToEdge$calculate$$inlined$map$1.this$0 = this;
                VarHandle.storeStoreFence();
                return systemUIBottomSheetDialog$WindowLayout$LimitedEdgeToEdge$calculate$$inlined$map$1;
            }
        }

        Flow calculate();
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.SystemUIBottomSheetDialog$onStart$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.SystemUIBottomSheetDialog$onStart$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C03941 extends SuspendLambda implements Function2 {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ SystemUIBottomSheetDialog this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03941(SystemUIBottomSheetDialog systemUIBottomSheetDialog, Continuation continuation) {
                super(2, continuation);
                this.this$0 = systemUIBottomSheetDialog;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C03941 c03941 = new C03941(this.this$0, continuation);
                c03941.L$0 = obj;
                return c03941;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                C03941 c03941 = (C03941) create((WindowLayout.Layout) obj, (Continuation) obj2);
                Unit unit = Unit.INSTANCE;
                c03941.invokeSuspend(unit);
                return unit;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                WindowLayout.Layout layout = (WindowLayout.Layout) this.L$0;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Window window = this.this$0.getWindow();
                if (window != null) {
                    window.setLayout(layout.width, -2);
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.SystemUIBottomSheetDialog$onStart$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass2 extends SuspendLambda implements Function2 {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ SystemUIBottomSheetDialog this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(SystemUIBottomSheetDialog systemUIBottomSheetDialog, Continuation continuation) {
                super(2, continuation);
                this.this$0 = systemUIBottomSheetDialog;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, continuation);
                anonymousClass2.L$0 = obj;
                return anonymousClass2;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AnonymousClass2 anonymousClass2 = (AnonymousClass2) create((Configuration) obj, (Continuation) obj2);
                Unit unit = Unit.INSTANCE;
                anonymousClass2.invokeSuspend(unit);
                return unit;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Configuration configuration = (Configuration) this.L$0;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                SystemUIBottomSheetDialog systemUIBottomSheetDialog = this.this$0;
                systemUIBottomSheetDialog.delegate.onConfigurationChanged(systemUIBottomSheetDialog, configuration);
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = SystemUIBottomSheetDialog.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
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
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            FlowKt.launchIn(FlowKt.onEach(SystemUIBottomSheetDialog.this.windowLayout.calculate(), new C03941(SystemUIBottomSheetDialog.this, null)), coroutineScope);
            FlowKt.launchIn(FlowKt.onEach(ConfigurationControllerExtKt.getOnConfigChanged(SystemUIBottomSheetDialog.this.configurationController), new AnonymousClass2(SystemUIBottomSheetDialog.this, null)), coroutineScope);
            return Unit.INSTANCE;
        }
    }

    public SystemUIBottomSheetDialog(Context context, CoroutineScope coroutineScope, ConfigurationController configurationController, DialogDelegate dialogDelegate, WindowLayout windowLayout, int i, SystemUIDialogManager systemUIDialogManager, SysUIStateDisplaysInteractor sysUIStateDisplaysInteractor) {
        super(i, context);
        this.coroutineScope = coroutineScope;
        this.configurationController = configurationController;
        this.delegate = dialogDelegate;
        this.windowLayout = windowLayout;
        this.dialogManager = systemUIDialogManager;
        this.sysUIStateDisplaysInteractor = sysUIStateDisplaysInteractor;
    }

    @Override // androidx.activity.ComponentDialog, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        this.delegate.beforeCreate(this);
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setType(2017);
            window.addPrivateFlags(80);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setGravity(81);
            window.getDecorView().setPadding(0, 0, 0, 0);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.setFitInsetsSides(0);
            attributes.horizontalMargin = 0.0f;
            window.setAttributes(attributes);
        }
        setCanceledOnTouchOutside(true);
        this.delegate.onCreate(this, bundle);
    }

    @Override // androidx.activity.ComponentDialog, android.app.Dialog
    public final void onStart() {
        super.onStart();
        Job job = this.job;
        if (job != null) {
            job.cancel(null);
        }
        this.job = CoroutineTracingKt.launchTraced$default(this.coroutineScope, null, null, null, new AnonymousClass1(null), 7);
        this.delegate.onStart(this);
        this.dialogManager.setShowing(this, true);
        setDialogShowingFlag(true);
    }

    @Override // androidx.activity.ComponentDialog, android.app.Dialog
    public final void onStop() {
        Job job = this.job;
        if (job != null) {
            job.cancel(null);
        }
        this.delegate.onStop(this);
        this.dialogManager.setShowing(this, false);
        setDialogShowingFlag(false);
        super.onStop();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        this.delegate.onWindowFocusChanged(this, z);
    }

    public final void setDialogShowingFlag(boolean z) {
        long j;
        SysUIStateDisplaysInteractor sysUIStateDisplaysInteractor = this.sysUIStateDisplaysInteractor;
        int displayId = getContext().getDisplayId();
        long j2 = 32768;
        if (z) {
            j = 0;
        } else {
            j = 32768;
            j2 = 0;
        }
        SysUiState sysUiState = (SysUiState) sysUIStateDisplaysInteractor.sysUIStateRepository.get(displayId);
        if (sysUiState != null) {
            long j3 = j | j2;
            while (j3 != 0) {
                long j4 = (-j3) & j3;
                sysUiState.setFlag(j4, (j2 & j4) != 0);
                j3 -= j4;
            }
            sysUiState.commitUpdate();
        }
    }
}
