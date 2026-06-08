package com.android.systemui.education.ui.view;

import android.R;
import android.app.Dialog;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.UserHandle;
import android.view.accessibility.AccessibilityManager;
import androidx.core.app.NotificationCompat$Builder;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.CoreStartable;
import com.android.systemui.education.ui.viewmodel.ContextualEduContentViewModel;
import com.android.systemui.education.ui.viewmodel.ContextualEduNotificationViewModel;
import com.android.systemui.education.ui.viewmodel.ContextualEduToastViewModel;
import com.android.systemui.education.ui.viewmodel.ContextualEduViewModel;
import com.android.systemui.inputdevice.tutorial.ui.view.KeyboardTouchpadTutorialActivity;
import java.lang.invoke.VarHandle;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ContextualEduUiCoordinator implements CoreStartable {
    public final CoroutineScope applicationScope;
    public final Context context;
    public final ContextualEduUiCoordinator$$ExternalSyntheticLambda0 createDialog;
    public Dialog dialog;
    public final NotificationManager notificationManager;
    public final ContextualEduViewModel viewModel;

    /* JADX INFO: renamed from: com.android.systemui.education.ui.view.ContextualEduUiCoordinator$start$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.android.systemui.education.ui.view.ContextualEduUiCoordinator$start$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class C01301 implements FlowCollector {
            public /* synthetic */ ContextualEduUiCoordinator this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                Intent intentCreateKeyboardTouchpadTutorialIntent;
                ContextualEduContentViewModel contextualEduContentViewModel = (ContextualEduContentViewModel) obj;
                ContextualEduUiCoordinator contextualEduUiCoordinator = this.this$0;
                if (contextualEduContentViewModel == null) {
                    Dialog dialog = contextualEduUiCoordinator.dialog;
                    if (dialog != null) {
                        dialog.dismiss();
                    }
                    contextualEduUiCoordinator.dialog = null;
                } else if (contextualEduContentViewModel instanceof ContextualEduToastViewModel) {
                    ContextualEduToastViewModel contextualEduToastViewModel = (ContextualEduToastViewModel) contextualEduContentViewModel;
                    Dialog dialog2 = contextualEduUiCoordinator.dialog;
                    if (dialog2 != null) {
                        dialog2.dismiss();
                    }
                    Dialog dialog3 = (Dialog) contextualEduUiCoordinator.createDialog.invoke(contextualEduToastViewModel);
                    contextualEduUiCoordinator.dialog = dialog3;
                    dialog3.show();
                } else {
                    if (!(contextualEduContentViewModel instanceof ContextualEduNotificationViewModel)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    ContextualEduNotificationViewModel contextualEduNotificationViewModel = (ContextualEduNotificationViewModel) contextualEduContentViewModel;
                    contextualEduUiCoordinator.getClass();
                    Bundle bundle = new Bundle();
                    bundle.putString("android.substName", contextualEduUiCoordinator.context.getString(R.string.android_upgrading_notification_title));
                    NotificationCompat$Builder notificationCompat$Builder = new NotificationCompat$Builder(contextualEduUiCoordinator.context, "ContextualEduNotificationChannel");
                    notificationCompat$Builder.mNotification.icon = com.android.wm.shell.R.drawable.ic_settings;
                    notificationCompat$Builder.mContentTitle = NotificationCompat$Builder.limitCharSequenceLength(contextualEduNotificationViewModel.title);
                    notificationCompat$Builder.mContentText = NotificationCompat$Builder.limitCharSequenceLength(contextualEduNotificationViewModel.message);
                    int iOrdinal = contextualEduNotificationViewModel.gestureType.ordinal();
                    if (iOrdinal == 0) {
                        intentCreateKeyboardTouchpadTutorialIntent = contextualEduUiCoordinator.createKeyboardTouchpadTutorialIntent("touchpad_back");
                    } else if (iOrdinal == 1) {
                        intentCreateKeyboardTouchpadTutorialIntent = contextualEduUiCoordinator.createKeyboardTouchpadTutorialIntent("touchpad_home");
                    } else if (iOrdinal == 2) {
                        intentCreateKeyboardTouchpadTutorialIntent = new Intent("com.android.systemui.action.TOUCHPAD_TUTORIAL");
                        intentCreateKeyboardTouchpadTutorialIntent.setFlags(268435456);
                        intentCreateKeyboardTouchpadTutorialIntent.setPackage("com.android.systemui");
                    } else {
                        if (iOrdinal != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        intentCreateKeyboardTouchpadTutorialIntent = contextualEduUiCoordinator.createKeyboardTouchpadTutorialIntent("keyboard");
                    }
                    notificationCompat$Builder.mContentIntent = PendingIntent.getActivity(contextualEduUiCoordinator.context, 0, intentCreateKeyboardTouchpadTutorialIntent, 201326592);
                    notificationCompat$Builder.setFlag(16);
                    Bundle bundle2 = notificationCompat$Builder.mExtras;
                    if (bundle2 == null) {
                        notificationCompat$Builder.mExtras = new Bundle(bundle);
                    } else {
                        bundle2.putAll(bundle);
                    }
                    contextualEduUiCoordinator.notificationManager.notifyAsUser("ContextualEduUiCoordinator", 1000, notificationCompat$Builder.build(), UserHandle.of(contextualEduNotificationViewModel.userId));
                }
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ContextualEduUiCoordinator.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ContextualEduUiCoordinator contextualEduUiCoordinator = ContextualEduUiCoordinator.this;
                ChannelFlowTransformLatest channelFlowTransformLatest = contextualEduUiCoordinator.viewModel.eduContent;
                C01301 c01301 = new C01301();
                c01301.this$0 = contextualEduUiCoordinator;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (channelFlowTransformLatest.collect(c01301, this) == coroutineSingletons) {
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

    public ContextualEduUiCoordinator(CoroutineScope coroutineScope, Context context, ContextualEduViewModel contextualEduViewModel, NotificationManager notificationManager, AccessibilityManager accessibilityManager) {
        ContextualEduUiCoordinator$$ExternalSyntheticLambda0 contextualEduUiCoordinator$$ExternalSyntheticLambda0 = new ContextualEduUiCoordinator$$ExternalSyntheticLambda0();
        contextualEduUiCoordinator$$ExternalSyntheticLambda0.f$0 = context;
        contextualEduUiCoordinator$$ExternalSyntheticLambda0.f$1 = accessibilityManager;
        VarHandle.storeStoreFence();
        this.applicationScope = coroutineScope;
        this.viewModel = contextualEduViewModel;
        this.context = context;
        this.notificationManager = notificationManager;
        this.createDialog = contextualEduUiCoordinator$$ExternalSyntheticLambda0;
    }

    public final Intent createKeyboardTouchpadTutorialIntent(String str) {
        Intent intent = new Intent(this.context, (Class<?>) KeyboardTouchpadTutorialActivity.class);
        intent.addCategory("android.intent.category.DEFAULT");
        intent.setFlags(268435456);
        intent.putExtra("tutorial_scope", str);
        intent.putExtra("entry_point", "contextual_edu");
        return intent;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        this.notificationManager.createNotificationChannel(new NotificationChannel("ContextualEduNotificationChannel", this.context.getString(R.string.android_upgrading_notification_title), 2));
        CoroutineTracingKt.launchTraced$default(this.applicationScope, null, null, null, new AnonymousClass1(null), 7);
    }
}
