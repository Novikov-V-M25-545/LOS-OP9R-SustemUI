package com.android.systemui.statusbar.policy;

import android.app.Notification;
import android.graphics.Bitmap;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.Icon;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.policy.SmartReplyView;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.concurrent.FutureTask;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SmartReplyStateInflaterImpl$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ SmartReplyStateInflaterImpl f$0;
    public /* synthetic */ SmartReplyView f$1;
    public /* synthetic */ NotificationEntry f$2;
    public /* synthetic */ SmartReplyView.SmartActions f$3;
    public /* synthetic */ boolean f$4;
    public /* synthetic */ ContextThemeWrapper f$5;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Object objCreateFailure;
        Drawable gradientDrawable;
        SmartReplyStateInflaterImpl smartReplyStateInflaterImpl = this.f$0;
        SmartReplyView smartReplyView = this.f$1;
        NotificationEntry notificationEntry = this.f$2;
        SmartReplyView.SmartActions smartActions = this.f$3;
        boolean z = this.f$4;
        ContextThemeWrapper contextThemeWrapper = this.f$5;
        int iIntValue = ((Integer) obj).intValue();
        Notification.Action action = (Notification.Action) obj2;
        SmartActionInflaterImpl smartActionInflaterImpl = smartReplyStateInflaterImpl.smartActionsInflater;
        action.getClass();
        boolean z2 = smartActions.fromAssistant && action.getExtras().getBoolean("android.extra.IS_ANIMATED", false);
        Button button = (Button) LayoutInflater.from(smartReplyView.getContext()).inflate(z2 ? R.layout.animated_action_button : R.layout.notification_2025_smart_action_button, (ViewGroup) smartReplyView, false);
        button.setText(action.title);
        int dimensionPixelSize = z2 ? button.getContext().getResources().getDimensionPixelSize(R.dimen.animated_action_button_icon_size) : button.getContext().getResources().getDimensionPixelSize(R.dimen.notification_2025_smart_action_button_icon_size);
        Icon icon = action.getIcon();
        ThreadPoolExecutor threadPoolExecutor = SmartReplyStateInflaterKt.iconTaskThreadPool;
        if (icon.getType() == 4 || icon.getType() == 6) {
            SmartReplyStateInflaterKt$loadIconDrawableWithTimeout$bitmapTask$1 smartReplyStateInflaterKt$loadIconDrawableWithTimeout$bitmapTask$1 = new SmartReplyStateInflaterKt$loadIconDrawableWithTimeout$bitmapTask$1();
            smartReplyStateInflaterKt$loadIconDrawableWithTimeout$bitmapTask$1.$icon = icon;
            smartReplyStateInflaterKt$loadIconDrawableWithTimeout$bitmapTask$1.$packageContext = contextThemeWrapper;
            smartReplyStateInflaterKt$loadIconDrawableWithTimeout$bitmapTask$1.$targetSize = dimensionPixelSize;
            VarHandle.storeStoreFence();
            FutureTask futureTask = new FutureTask(smartReplyStateInflaterKt$loadIconDrawableWithTimeout$bitmapTask$1);
            try {
                SmartReplyStateInflaterKt.iconTaskThreadPool.execute(futureTask);
                objCreateFailure = (Bitmap) futureTask.get(500L, TimeUnit.MILLISECONDS);
            } catch (Throwable th) {
                objCreateFailure = ResultKt.createFailure(th);
            }
            Throwable thM2649exceptionOrNullimpl = Result.m2649exceptionOrNullimpl(objCreateFailure);
            if (thM2649exceptionOrNullimpl == null) {
                Drawable bitmapDrawable = new BitmapDrawable(contextThemeWrapper.getResources(), (Bitmap) objCreateFailure);
                if (icon.getType() == 6) {
                    bitmapDrawable = new AdaptiveIconDrawable(null, bitmapDrawable);
                }
                if (icon.hasTint()) {
                    bitmapDrawable.mutate();
                    bitmapDrawable.setTintList(icon.getTintList());
                    bitmapDrawable.setTintBlendMode(icon.getTintBlendMode());
                }
                gradientDrawable = bitmapDrawable;
            } else {
                Log.e("SmartReplyViewInflater", "Failed to load " + icon + ": " + thM2649exceptionOrNullimpl);
                futureTask.cancel(true);
                gradientDrawable = null;
            }
        } else {
            gradientDrawable = icon.loadDrawable(contextThemeWrapper);
        }
        if (gradientDrawable == null) {
            gradientDrawable = new GradientDrawable();
        }
        gradientDrawable.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
        button.setCompoundDrawablesRelative(gradientDrawable, null, null, null);
        SmartActionInflaterImpl$inflateActionButton$1$onClickListener$1 smartActionInflaterImpl$inflateActionButton$1$onClickListener$1 = new SmartActionInflaterImpl$inflateActionButton$1$onClickListener$1();
        smartActionInflaterImpl$inflateActionButton$1$onClickListener$1.this$0 = smartActionInflaterImpl;
        smartActionInflaterImpl$inflateActionButton$1$onClickListener$1.$entry = notificationEntry;
        smartActionInflaterImpl$inflateActionButton$1$onClickListener$1.$smartActions = smartActions;
        smartActionInflaterImpl$inflateActionButton$1$onClickListener$1.$actionIndex = iIntValue;
        smartActionInflaterImpl$inflateActionButton$1$onClickListener$1.$action = action;
        VarHandle.storeStoreFence();
        View.OnClickListener delayedOnClickListener = smartActionInflaterImpl$inflateActionButton$1$onClickListener$1;
        if (z) {
            delayedOnClickListener = new DelayedOnClickListener(smartActionInflaterImpl$inflateActionButton$1$onClickListener$1, smartActionInflaterImpl.constants.mOnClickInitDelay);
        }
        button.setOnClickListener(delayedOnClickListener);
        if (z2) {
            ((SmartReplyView.LayoutParams) button.getLayoutParams()).mButtonType = SmartReplyView.SmartButtonType.ANIMATED_ACTION;
        } else {
            ((SmartReplyView.LayoutParams) button.getLayoutParams()).mButtonType = SmartReplyView.SmartButtonType.ACTION;
        }
        return button;
    }
}
