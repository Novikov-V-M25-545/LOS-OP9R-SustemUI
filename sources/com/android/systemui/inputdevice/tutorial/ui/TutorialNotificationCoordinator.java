package com.android.systemui.inputdevice.tutorial.ui;

import android.R;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.compose.foundation.content.MediaType$$ExternalSyntheticOutline0;
import androidx.core.app.NotificationCompat$Builder;
import androidx.media3.common.TrackGroup$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor;
import com.android.systemui.inputdevice.tutorial.ui.view.KeyboardTouchpadTutorialActivity;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import java.lang.invoke.VarHandle;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__LimitKt$drop$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.internal.ChannelLimitedFlowMerge;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TutorialNotificationCoordinator {
    public final CoroutineScope backgroundScope;
    public final Context context;
    public final NotificationManager notificationManager;
    public final TutorialSchedulerInteractor tutorialSchedulerInteractor;
    public Job updaterJob;
    public final UserTracker userTracker;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class NotificationInfo {
        public final String text;
        public final String title;
        public final String type;

        public NotificationInfo(String str, String str2, String str3) {
            this.title = str;
            this.text = str2;
            this.type = str3;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof NotificationInfo)) {
                return false;
            }
            NotificationInfo notificationInfo = (NotificationInfo) obj;
            return Intrinsics.areEqual(this.title, notificationInfo.title) && Intrinsics.areEqual(this.text, notificationInfo.text) && Intrinsics.areEqual(this.type, notificationInfo.type);
        }

        public final int hashCode() {
            return this.type.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.title.hashCode() * 31, this.text, 31);
        }

        public final String toString() {
            return MediaType$$ExternalSyntheticOutline0.m(TrackGroup$$ExternalSyntheticOutline0.m("NotificationInfo(title=", this.title, ", text=", this.text, ", type="), this.type, ")");
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.inputdevice.tutorial.ui.TutorialNotificationCoordinator$start$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.android.systemui.inputdevice.tutorial.ui.TutorialNotificationCoordinator$start$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass2 extends SuspendLambda implements Function2 {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ TutorialNotificationCoordinator this$0;

            /* JADX INFO: renamed from: com.android.systemui.inputdevice.tutorial.ui.TutorialNotificationCoordinator$start$1$2$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class C01341 extends SuspendLambda implements Function2 {
                int label;
                final /* synthetic */ TutorialNotificationCoordinator this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C01341(TutorialNotificationCoordinator tutorialNotificationCoordinator, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = tutorialNotificationCoordinator;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C01341(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C01341) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    Unit unit = Unit.INSTANCE;
                    if (i != 0) {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        return unit;
                    }
                    ResultKt.throwOnFailure(obj);
                    TutorialNotificationCoordinator tutorialNotificationCoordinator = this.this$0;
                    this.label = 1;
                    FlowKt__LimitKt$drop$$inlined$unsafeFlow$1 flowKt__LimitKt$drop$$inlined$unsafeFlow$1 = tutorialNotificationCoordinator.tutorialSchedulerInteractor.tutorialTypeUpdates;
                    TutorialNotificationCoordinator$updateWhenDeviceDisconnects$3 tutorialNotificationCoordinator$updateWhenDeviceDisconnects$3 = new TutorialNotificationCoordinator$updateWhenDeviceDisconnects$3();
                    tutorialNotificationCoordinator$updateWhenDeviceDisconnects$3.this$0 = tutorialNotificationCoordinator;
                    VarHandle.storeStoreFence();
                    TutorialNotificationCoordinator$updateWhenDeviceDisconnects$$inlined$filter$1$2 tutorialNotificationCoordinator$updateWhenDeviceDisconnects$$inlined$filter$1$2 = new TutorialNotificationCoordinator$updateWhenDeviceDisconnects$$inlined$filter$1$2();
                    tutorialNotificationCoordinator$updateWhenDeviceDisconnects$$inlined$filter$1$2.$this_unsafeFlow = tutorialNotificationCoordinator$updateWhenDeviceDisconnects$3;
                    tutorialNotificationCoordinator$updateWhenDeviceDisconnects$$inlined$filter$1$2.this$0 = tutorialNotificationCoordinator;
                    VarHandle.storeStoreFence();
                    Object objCollect = flowKt__LimitKt$drop$$inlined$unsafeFlow$1.collect(tutorialNotificationCoordinator$updateWhenDeviceDisconnects$$inlined$filter$1$2, this);
                    if (objCollect != coroutineSingletons) {
                        objCollect = unit;
                    }
                    if (objCollect != coroutineSingletons) {
                        objCollect = unit;
                    }
                    return objCollect == coroutineSingletons ? coroutineSingletons : unit;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(TutorialNotificationCoordinator tutorialNotificationCoordinator, Continuation continuation) {
                super(2, continuation);
                this.this$0 = tutorialNotificationCoordinator;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, continuation);
                anonymousClass2.L$0 = obj;
                return anonymousClass2;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AnonymousClass2 anonymousClass2 = (AnonymousClass2) create((TutorialSchedulerInteractor.TutorialType) obj, (Continuation) obj2);
                Unit unit = Unit.INSTANCE;
                anonymousClass2.invokeSuspend(unit);
                return unit;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                TutorialSchedulerInteractor.TutorialType tutorialType = (TutorialSchedulerInteractor.TutorialType) this.L$0;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                TutorialNotificationCoordinator.access$showNotification(this.this$0, tutorialType);
                Job job = this.this$0.updaterJob;
                if (job != null) {
                    job.cancel(null);
                }
                TutorialNotificationCoordinator tutorialNotificationCoordinator = this.this$0;
                tutorialNotificationCoordinator.updaterJob = CoroutineTracingKt.launchTraced$default(tutorialNotificationCoordinator.backgroundScope, null, null, null, new C01341(tutorialNotificationCoordinator, null), 7);
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return TutorialNotificationCoordinator.this.new AnonymousClass1(continuation);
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
                TutorialSchedulerInteractor tutorialSchedulerInteractor = TutorialNotificationCoordinator.this.tutorialSchedulerInteractor;
                ChannelLimitedFlowMerge channelLimitedFlowMergeMerge = FlowKt.merge(tutorialSchedulerInteractor.tutorials, tutorialSchedulerInteractor.commandTutorials);
                TutorialNotificationCoordinator$start$1$invokeSuspend$$inlined$filter$1 tutorialNotificationCoordinator$start$1$invokeSuspend$$inlined$filter$1 = new TutorialNotificationCoordinator$start$1$invokeSuspend$$inlined$filter$1();
                tutorialNotificationCoordinator$start$1$invokeSuspend$$inlined$filter$1.$this_unsafeTransform$inlined = channelLimitedFlowMergeMerge;
                VarHandle.storeStoreFence();
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(TutorialNotificationCoordinator.this, null);
                this.label = 1;
                if (FlowKt.collectLatest(tutorialNotificationCoordinator$start$1$invokeSuspend$$inlined$filter$1, anonymousClass2, this) == coroutineSingletons) {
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

    public TutorialNotificationCoordinator(CoroutineScope coroutineScope, Context context, TutorialSchedulerInteractor tutorialSchedulerInteractor, NotificationManager notificationManager, UserTracker userTracker) {
        this.backgroundScope = coroutineScope;
        this.context = context;
        this.tutorialSchedulerInteractor = tutorialSchedulerInteractor;
        this.notificationManager = notificationManager;
        this.userTracker = userTracker;
    }

    public static final void access$showNotification(TutorialNotificationCoordinator tutorialNotificationCoordinator, TutorialSchedulerInteractor.TutorialType tutorialType) {
        NotificationInfo notificationInfo;
        tutorialNotificationCoordinator.getClass();
        if (tutorialType == TutorialSchedulerInteractor.TutorialType.NONE) {
            return;
        }
        if (tutorialNotificationCoordinator.notificationManager.getNotificationChannel("TutorialSchedulerNotificationChannel") == null) {
            tutorialNotificationCoordinator.notificationManager.createNotificationChannel(new NotificationChannel("TutorialSchedulerNotificationChannel", tutorialNotificationCoordinator.context.getString(R.string.android_upgrading_notification_title), 3));
        }
        Bundle bundle = new Bundle();
        bundle.putString("android.substName", tutorialNotificationCoordinator.context.getString(R.string.android_upgrading_notification_title));
        int iOrdinal = tutorialType.ordinal();
        if (iOrdinal == 0) {
            notificationInfo = new NotificationInfo(tutorialNotificationCoordinator.context.getString(com.android.wm.shell.R.string.launch_keyboard_tutorial_notification_title), tutorialNotificationCoordinator.context.getString(com.android.wm.shell.R.string.launch_keyboard_tutorial_notification_content), "keyboard");
        } else if (iOrdinal == 1) {
            notificationInfo = new NotificationInfo(tutorialNotificationCoordinator.context.getString(com.android.wm.shell.R.string.launch_touchpad_tutorial_notification_title), tutorialNotificationCoordinator.context.getString(com.android.wm.shell.R.string.launch_touchpad_tutorial_notification_content), "touchpad");
        } else if (iOrdinal == 2) {
            notificationInfo = new NotificationInfo(tutorialNotificationCoordinator.context.getString(com.android.wm.shell.R.string.launch_keyboard_touchpad_tutorial_notification_title), tutorialNotificationCoordinator.context.getString(com.android.wm.shell.R.string.launch_keyboard_touchpad_tutorial_notification_content), "all");
        } else {
            if (iOrdinal != 3) {
                throw new NoWhenBranchMatchedException();
            }
            notificationInfo = null;
        }
        notificationInfo.getClass();
        NotificationCompat$Builder notificationCompat$Builder = new NotificationCompat$Builder(tutorialNotificationCoordinator.context, "TutorialSchedulerNotificationChannel");
        notificationCompat$Builder.mNotification.icon = com.android.wm.shell.R.drawable.ic_settings;
        notificationCompat$Builder.mContentTitle = NotificationCompat$Builder.limitCharSequenceLength(notificationInfo.title);
        notificationCompat$Builder.mContentText = NotificationCompat$Builder.limitCharSequenceLength(notificationInfo.text);
        String str = notificationInfo.type;
        Intent intent = new Intent(tutorialNotificationCoordinator.context, (Class<?>) KeyboardTouchpadTutorialActivity.class);
        intent.putExtra("tutorial_scope", str);
        intent.putExtra("entry_point", "scheduler");
        intent.setFlags(268435456);
        notificationCompat$Builder.mContentIntent = PendingIntent.getActivity(tutorialNotificationCoordinator.context, 0, intent, 67108864);
        notificationCompat$Builder.setFlag(16);
        Bundle bundle2 = notificationCompat$Builder.mExtras;
        if (bundle2 == null) {
            notificationCompat$Builder.mExtras = new Bundle(bundle);
        } else {
            bundle2.putAll(bundle);
        }
        tutorialNotificationCoordinator.notificationManager.notifyAsUser("TutorialSchedulerInteractor", 5566, notificationCompat$Builder.build(), ((UserTrackerImpl) tutorialNotificationCoordinator.userTracker).getUserHandle());
    }

    public final void start() {
        CoroutineTracingKt.launchTraced$default(this.backgroundScope, null, null, null, new AnonymousClass1(null), 7);
    }
}
