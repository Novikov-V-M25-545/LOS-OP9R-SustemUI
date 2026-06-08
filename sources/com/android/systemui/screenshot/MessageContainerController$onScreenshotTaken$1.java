package com.android.systemui.screenshot;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.UserHandle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.android.systemui.screenshot.message.LabeledIcon;
import com.android.systemui.screenshot.message.ProfileMessageController;
import com.android.systemui.screenshot.message.ProfileMessageController$bindView$1;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class MessageContainerController$onScreenshotTaken$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ ScreenshotData $screenshot;
    int label;
    final /* synthetic */ MessageContainerController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MessageContainerController$onScreenshotTaken$1(MessageContainerController messageContainerController, ScreenshotData screenshotData, Continuation continuation) {
        super(2, continuation);
        this.this$0 = messageContainerController;
        this.$screenshot = screenshotData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MessageContainerController$onScreenshotTaken$1(this.this$0, this.$screenshot, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MessageContainerController$onScreenshotTaken$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List list;
        ViewGroup viewGroup;
        int i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            ProfileMessageController profileMessageController = this.this$0.profileMessageController;
            UserHandle userHandle = this.$screenshot.userHandle;
            this.label = 1;
            obj = profileMessageController.onScreenshotTaken(userHandle, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        ProfileMessageController.ProfileFirstRunData profileFirstRunData = (ProfileMessageController.ProfileFirstRunData) obj;
        ScreenshotDetectionController screenshotDetectionController = this.this$0.screenshotDetectionController;
        if (this.$screenshot.source == 3) {
            list = EmptyList.INSTANCE;
        } else {
            List listNotifyScreenshotListeners = screenshotDetectionController.windowManager.notifyScreenshotListeners(0);
            listNotifyScreenshotListeners.getClass();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listNotifyScreenshotListeners, 10));
            Iterator it = listNotifyScreenshotListeners.iterator();
            while (it.hasNext()) {
                arrayList.add(screenshotDetectionController.packageManager.getActivityInfo((ComponentName) it.next(), PackageManager.ComponentInfoFlags.of(4194816L)).loadLabel(screenshotDetectionController.packageManager));
            }
            list = arrayList;
        }
        if (profileFirstRunData != null) {
            ViewGroup viewGroup2 = this.this$0.workProfileFirstRunView;
            if (viewGroup2 == null) {
                viewGroup2 = null;
            }
            viewGroup2.setVisibility(0);
            ViewGroup viewGroup3 = this.this$0.detectionNoticeView;
            if (viewGroup3 == null) {
                viewGroup3 = null;
            }
            viewGroup3.setVisibility(8);
            MessageContainerController messageContainerController = this.this$0;
            ProfileMessageController profileMessageController2 = messageContainerController.profileMessageController;
            ViewGroup viewGroup4 = messageContainerController.workProfileFirstRunView;
            viewGroup = viewGroup4 != null ? viewGroup4 : null;
            MessageContainerController$onScreenshotTaken$1$$ExternalSyntheticLambda0 messageContainerController$onScreenshotTaken$1$$ExternalSyntheticLambda0 = new MessageContainerController$onScreenshotTaken$1$$ExternalSyntheticLambda0();
            messageContainerController$onScreenshotTaken$1$$ExternalSyntheticLambda0.f$0 = messageContainerController;
            VarHandle.storeStoreFence();
            LabeledIcon labeledIcon = profileFirstRunData.labeledIcon;
            if (labeledIcon.badgedIcon != null) {
                ((ImageView) viewGroup.requireViewById(R.id.screenshot_message_icon)).setImageDrawable(labeledIcon.badgedIcon);
            }
            TextView textView = (TextView) viewGroup.requireViewById(R.id.screenshot_message_content);
            Context context = viewGroup.getContext();
            int iOrdinal = profileFirstRunData.profileType.ordinal();
            if (iOrdinal == 0) {
                i = R.string.screenshot_work_profile_notification;
            } else {
                if (iOrdinal != 1) {
                    throw new NoWhenBranchMatchedException();
                }
                i = R.string.screenshot_private_profile_notification;
            }
            textView.setText(context.getString(i, labeledIcon.label));
            View viewRequireViewById = viewGroup.requireViewById(R.id.message_dismiss_button);
            ProfileMessageController$bindView$1 profileMessageController$bindView$1 = new ProfileMessageController$bindView$1();
            profileMessageController$bindView$1.$animateOut = messageContainerController$onScreenshotTaken$1$$ExternalSyntheticLambda0;
            profileMessageController$bindView$1.this$0 = profileMessageController2;
            profileMessageController$bindView$1.$data = profileFirstRunData;
            VarHandle.storeStoreFence();
            viewRequireViewById.setOnClickListener(profileMessageController$bindView$1);
            MessageContainerController.access$animateInMessageContainer(this.this$0);
        } else if (!list.isEmpty()) {
            ViewGroup viewGroup5 = this.this$0.detectionNoticeView;
            if (viewGroup5 == null) {
                viewGroup5 = null;
            }
            viewGroup5.setVisibility(0);
            ViewGroup viewGroup6 = this.this$0.workProfileFirstRunView;
            if (viewGroup6 == null) {
                viewGroup6 = null;
            }
            viewGroup6.setVisibility(8);
            MessageContainerController messageContainerController2 = this.this$0;
            ScreenshotDetectionController screenshotDetectionController2 = messageContainerController2.screenshotDetectionController;
            ViewGroup viewGroup7 = messageContainerController2.detectionNoticeView;
            viewGroup = viewGroup7 != null ? viewGroup7 : null;
            list.isEmpty();
            TextView textView2 = (TextView) viewGroup.requireViewById(R.id.screenshot_detection_notice_text);
            if (list.size() == 1) {
                textView2.setText(viewGroup.getResources().getString(R.string.screenshot_detected_template, list.get(0)));
            } else {
                textView2.setText(viewGroup.getResources().getString(R.string.screenshot_detected_multiple_template, list.get(0)));
            }
            MessageContainerController.access$animateInMessageContainer(this.this$0);
        }
        return Unit.INSTANCE;
    }
}
