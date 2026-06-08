package com.android.systemui.statusbar.notification;

import android.animation.Animator;
import android.util.Log;
import android.view.View;
import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0;
import com.android.systemui.DejankUtils;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationClicker implements View.OnClickListener {
    public NotificationClickerLogger mLogger;
    public AnonymousClass1 mOnDragSuccessListener;
    public PowerInteractor mPowerInteractor;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.NotificationClicker$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 {
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Builder {
        public NotificationClickerLogger mLogger;
        public PowerInteractor mPowerInteractor;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        NotificationMenuRowPlugin notificationMenuRowPlugin;
        if (!(view instanceof ExpandableNotificationRow)) {
            Log.e("NotificationClicker", "NotificationClicker called on a view that is not a notification row.");
            return;
        }
        final int i = 4;
        this.mPowerInteractor.wakeUpIfDozing(4, "NOTIFICATION_CLICK");
        ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) view;
        NotificationClickerLogger notificationClickerLogger = this.mLogger;
        String str = expandableNotificationRow.mLoggingKey;
        LogBuffer logBuffer = notificationClickerLogger.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        LogMessage logMessageObtain = logBuffer.obtain("NotificationClicker", logLevel, new Function1() { // from class: com.android.systemui.statusbar.notification.NotificationClickerLogger$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                LogMessage logMessage = (LogMessage) obj;
                switch (i) {
                    case 0:
                        return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Ignoring click on ", logMessage.getStr1(), "; children are expanded");
                    case 1:
                        return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Ignoring click on ", logMessage.getStr1(), "; menu is visible");
                    case 2:
                        return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Ignoring click on ", logMessage.getStr1(), "; guts are exposed");
                    case 3:
                        return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Ignoring click on ", logMessage.getStr1(), "; parent menu is visible");
                    default:
                        return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("CLICK ", logMessage.getStr1());
                }
            }
        }, null);
        ((LogMessageImpl) logMessageObtain).str1 = str;
        logBuffer.commit(logMessageObtain);
        NotificationMenuRowPlugin notificationMenuRowPlugin2 = expandableNotificationRow.mMenuRow;
        final int i2 = 1;
        if (notificationMenuRowPlugin2 != null && notificationMenuRowPlugin2.isMenuVisible()) {
            NotificationClickerLogger notificationClickerLogger2 = this.mLogger;
            String str2 = expandableNotificationRow.mLoggingKey;
            LogBuffer logBuffer2 = notificationClickerLogger2.buffer;
            LogMessage logMessageObtain2 = logBuffer2.obtain("NotificationClicker", logLevel, new Function1() { // from class: com.android.systemui.statusbar.notification.NotificationClickerLogger$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    LogMessage logMessage = (LogMessage) obj;
                    switch (i2) {
                        case 0:
                            return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Ignoring click on ", logMessage.getStr1(), "; children are expanded");
                        case 1:
                            return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Ignoring click on ", logMessage.getStr1(), "; menu is visible");
                        case 2:
                            return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Ignoring click on ", logMessage.getStr1(), "; guts are exposed");
                        case 3:
                            return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Ignoring click on ", logMessage.getStr1(), "; parent menu is visible");
                        default:
                            return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("CLICK ", logMessage.getStr1());
                    }
                }
            }, null);
            ((LogMessageImpl) logMessageObtain2).str1 = str2;
            logBuffer2.commit(logMessageObtain2);
            Animator animator = expandableNotificationRow.mTranslateAnim;
            if (animator != null) {
                animator.cancel();
            }
            Animator translateViewAnimator = expandableNotificationRow.getTranslateViewAnimator(0.0f, null);
            expandableNotificationRow.mTranslateAnim = translateViewAnimator;
            translateViewAnimator.start();
            return;
        }
        if (expandableNotificationRow.isChildInGroup() && (notificationMenuRowPlugin = expandableNotificationRow.mNotificationParent.mMenuRow) != null && notificationMenuRowPlugin.isMenuVisible()) {
            NotificationClickerLogger notificationClickerLogger3 = this.mLogger;
            String str3 = expandableNotificationRow.mLoggingKey;
            LogBuffer logBuffer3 = notificationClickerLogger3.buffer;
            final int i3 = 3;
            LogMessage logMessageObtain3 = logBuffer3.obtain("NotificationClicker", logLevel, new Function1() { // from class: com.android.systemui.statusbar.notification.NotificationClickerLogger$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    LogMessage logMessage = (LogMessage) obj;
                    switch (i3) {
                        case 0:
                            return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Ignoring click on ", logMessage.getStr1(), "; children are expanded");
                        case 1:
                            return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Ignoring click on ", logMessage.getStr1(), "; menu is visible");
                        case 2:
                            return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Ignoring click on ", logMessage.getStr1(), "; guts are exposed");
                        case 3:
                            return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Ignoring click on ", logMessage.getStr1(), "; parent menu is visible");
                        default:
                            return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("CLICK ", logMessage.getStr1());
                    }
                }
            }, null);
            ((LogMessageImpl) logMessageObtain3).str1 = str3;
            logBuffer3.commit(logMessageObtain3);
            ExpandableNotificationRow expandableNotificationRow2 = expandableNotificationRow.mNotificationParent;
            Animator animator2 = expandableNotificationRow2.mTranslateAnim;
            if (animator2 != null) {
                animator2.cancel();
            }
            Animator translateViewAnimator2 = expandableNotificationRow2.getTranslateViewAnimator(0.0f, null);
            expandableNotificationRow2.mTranslateAnim = translateViewAnimator2;
            translateViewAnimator2.start();
            return;
        }
        if (expandableNotificationRow.mIsSummaryWithChildren && expandableNotificationRow.mChildrenExpanded) {
            NotificationClickerLogger notificationClickerLogger4 = this.mLogger;
            String str4 = expandableNotificationRow.mLoggingKey;
            LogBuffer logBuffer4 = notificationClickerLogger4.buffer;
            final int i4 = 0;
            LogMessage logMessageObtain4 = logBuffer4.obtain("NotificationClicker", logLevel, new Function1() { // from class: com.android.systemui.statusbar.notification.NotificationClickerLogger$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    LogMessage logMessage = (LogMessage) obj;
                    switch (i4) {
                        case 0:
                            return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Ignoring click on ", logMessage.getStr1(), "; children are expanded");
                        case 1:
                            return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Ignoring click on ", logMessage.getStr1(), "; menu is visible");
                        case 2:
                            return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Ignoring click on ", logMessage.getStr1(), "; guts are exposed");
                        case 3:
                            return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Ignoring click on ", logMessage.getStr1(), "; parent menu is visible");
                        default:
                            return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("CLICK ", logMessage.getStr1());
                    }
                }
            }, null);
            ((LogMessageImpl) logMessageObtain4).str1 = str4;
            logBuffer4.commit(logMessageObtain4);
            return;
        }
        if (!expandableNotificationRow.areGutsExposed()) {
            expandableNotificationRow.mJustClicked = true;
            NotificationClicker$$ExternalSyntheticLambda0 notificationClicker$$ExternalSyntheticLambda0 = new NotificationClicker$$ExternalSyntheticLambda0();
            notificationClicker$$ExternalSyntheticLambda0.f$0 = expandableNotificationRow;
            VarHandle.storeStoreFence();
            DejankUtils.postAfterTraversal(notificationClicker$$ExternalSyntheticLambda0);
            expandableNotificationRow.mEntryAdapter.onEntryClicked(expandableNotificationRow);
            return;
        }
        NotificationClickerLogger notificationClickerLogger5 = this.mLogger;
        String str5 = expandableNotificationRow.mLoggingKey;
        LogBuffer logBuffer5 = notificationClickerLogger5.buffer;
        final int i5 = 2;
        LogMessage logMessageObtain5 = logBuffer5.obtain("NotificationClicker", logLevel, new Function1() { // from class: com.android.systemui.statusbar.notification.NotificationClickerLogger$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                LogMessage logMessage = (LogMessage) obj;
                switch (i5) {
                    case 0:
                        return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Ignoring click on ", logMessage.getStr1(), "; children are expanded");
                    case 1:
                        return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Ignoring click on ", logMessage.getStr1(), "; menu is visible");
                    case 2:
                        return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Ignoring click on ", logMessage.getStr1(), "; guts are exposed");
                    case 3:
                        return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Ignoring click on ", logMessage.getStr1(), "; parent menu is visible");
                    default:
                        return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("CLICK ", logMessage.getStr1());
                }
            }
        }, null);
        ((LogMessageImpl) logMessageObtain5).str1 = str5;
        logBuffer5.commit(logMessageObtain5);
    }
}
