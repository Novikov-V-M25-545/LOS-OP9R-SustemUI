package com.android.systemui.qs;

import android.content.Intent;
import android.content.pm.UserInfo;
import android.os.Parcelable;
import android.os.UserHandle;
import android.permission.PermissionGroupUsage;
import android.permission.PermissionManager;
import android.safetycenter.SafetyCenterManager;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.appops.AppOpsController;
import com.android.systemui.appops.AppOpsControllerImpl;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.privacy.OngoingPrivacyChip;
import com.android.systemui.privacy.PrivacyChipEvent;
import com.android.systemui.privacy.PrivacyDialogController;
import com.android.systemui.privacy.PrivacyDialogControllerV2;
import com.android.systemui.privacy.PrivacyItemController;
import com.android.systemui.privacy.logging.PrivacyLogger;
import com.android.systemui.privacy.logging.PrivacyLogger$$ExternalSyntheticLambda0;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.shade.ShadeHeaderController;
import com.android.systemui.shade.ShadeHeaderController$updateListeners$1;
import com.android.systemui.shade.domain.interactor.ShadeDialogContextInteractorImpl;
import com.android.systemui.statusbar.phone.StatusIconContainer;
import com.android.systemui.statusbar.policy.DeviceProvisionedController;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class HeaderPrivacyIconsController {
    public ActivityStarter activityStarter;
    public AppOpsController appOpsController;
    public HeaderPrivacyIconsController$attachStateChangeListener$1 attachStateChangeListener;
    public Executor backgroundExecutor;
    public BroadcastDispatcher broadcastDispatcher;
    public String cameraSlot;
    public ShadeHeaderController$updateListeners$1 chipVisibilityListener;
    public DeviceProvisionedController deviceProvisionedController;
    public FeatureFlags featureFlags;
    public StatusIconContainer iconContainer;
    public boolean listening;
    public String locationSlot;
    public boolean micCameraIndicatorsEnabled;
    public String micSlot;
    public PermissionManager permissionManager;
    public PrivacyItemController.Callback picCallback;
    public OngoingPrivacyChip privacyChip;
    public boolean privacyChipLogged;
    public PrivacyDialogController privacyDialogController;
    public PrivacyDialogControllerV2 privacyDialogControllerV2;
    public PrivacyItemController privacyItemController;
    public PrivacyLogger privacyLogger;
    public boolean safetyCenterEnabled;
    public SafetyCenterManager safetyCenterManager;
    public HeaderPrivacyIconsController$safetyCenterReceiver$1 safetyCenterReceiver;
    public ShadeDialogContextInteractorImpl shadeDialogContextInteractor;
    public UiEventLogger uiEventLogger;
    public Executor uiExecutor;
    public UserTracker userTracker;

    /* JADX INFO: renamed from: com.android.systemui.qs.HeaderPrivacyIconsController$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ HeaderPrivacyIconsController this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    HeaderPrivacyIconsController headerPrivacyIconsController = this.this$0;
                    headerPrivacyIconsController.safetyCenterEnabled = headerPrivacyIconsController.safetyCenterManager.isSafetyCenterEnabled();
                    break;
                default:
                    HeaderPrivacyIconsController headerPrivacyIconsController2 = this.this$0;
                    headerPrivacyIconsController2.getClass();
                    ArrayList<? extends Parcelable> arrayList = new ArrayList<>(headerPrivacyIconsController2.permissionManager.getIndicatorAppOpUsageData(((AppOpsControllerImpl) headerPrivacyIconsController2.appOpsController).mMicMuted));
                    ArrayList arrayList2 = new ArrayList();
                    List userProfiles = ((UserTrackerImpl) headerPrivacyIconsController2.userTracker).getUserProfiles();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        PermissionGroupUsage permissionGroupUsage = arrayList.get(i);
                        i++;
                        PermissionGroupUsage permissionGroupUsage2 = permissionGroupUsage;
                        int userId = UserHandle.getUserId(permissionGroupUsage2.getUid());
                        if (!permissionGroupUsage2.isPhoneCall()) {
                            if (userProfiles == null || !userProfiles.isEmpty()) {
                                Iterator it = userProfiles.iterator();
                                while (it.hasNext()) {
                                    if (((UserInfo) it.next()).id == userId) {
                                    }
                                    break;
                                }
                            }
                            arrayList2.add(permissionGroupUsage2);
                        }
                    }
                    arrayList.removeAll(arrayList2);
                    this.this$0.privacyLogger.logUnfilteredPermGroupUsage(arrayList);
                    Intent intent = new Intent("android.intent.action.VIEW_SAFETY_CENTER_QS");
                    intent.putParcelableArrayListExtra("android.permission.extra.PERMISSION_USAGES", arrayList);
                    intent.setFlags(268435456);
                    HeaderPrivacyIconsController headerPrivacyIconsController3 = this.this$0;
                    Executor executor = headerPrivacyIconsController3.uiExecutor;
                    HeaderPrivacyIconsController$showSafetyCenter$1$1 headerPrivacyIconsController$showSafetyCenter$1$1 = new HeaderPrivacyIconsController$showSafetyCenter$1$1();
                    headerPrivacyIconsController$showSafetyCenter$1$1.this$0 = headerPrivacyIconsController3;
                    headerPrivacyIconsController$showSafetyCenter$1$1.$startSafetyCenter = intent;
                    VarHandle.storeStoreFence();
                    executor.execute(headerPrivacyIconsController$showSafetyCenter$1$1);
                    break;
            }
        }
    }

    public final void setChipVisibility(boolean z) {
        LogBuffer logBuffer = this.privacyLogger.buffer;
        if (z && this.micCameraIndicatorsEnabled) {
            LogMessage logMessageObtain = logBuffer.obtain("PrivacyLog", LogLevel.INFO, new PrivacyLogger$$ExternalSyntheticLambda0(15), null);
            ((LogMessageImpl) logMessageObtain).bool1 = true;
            logBuffer.commit(logMessageObtain);
            if (!this.privacyChipLogged && this.listening) {
                this.privacyChipLogged = true;
                this.uiEventLogger.log(PrivacyChipEvent.ONGOING_INDICATORS_CHIP_VIEW);
            }
        } else {
            LogMessage logMessageObtain2 = logBuffer.obtain("PrivacyLog", LogLevel.INFO, new PrivacyLogger$$ExternalSyntheticLambda0(15), null);
            ((LogMessageImpl) logMessageObtain2).bool1 = false;
            logBuffer.commit(logMessageObtain2);
        }
        this.privacyChip.setVisibility(z ? 0 : 8);
        ShadeHeaderController$updateListeners$1 shadeHeaderController$updateListeners$1 = this.chipVisibilityListener;
        if (shadeHeaderController$updateListeners$1 != null) {
            ShadeHeaderController shadeHeaderController = shadeHeaderController$updateListeners$1.this$0;
            shadeHeaderController.combinedShadeHeadersConstraintManager.getClass();
            float f = z ? 0.0f : 1.0f;
            MotionLayout motionLayout = shadeHeaderController.header;
            ConstraintSet constraintSet = motionLayout.getConstraintSet(R.id.qqs_header_constraint);
            constraintSet.getClass();
            constraintSet.setAlpha(R.id.shade_header_system_icons, f);
            motionLayout.updateState(R.id.qqs_header_constraint, constraintSet);
        }
    }

    public final void updatePrivacyIconSlots() {
        String str = this.locationSlot;
        String str2 = this.micSlot;
        String str3 = this.cameraSlot;
        StatusIconContainer statusIconContainer = this.iconContainer;
        boolean z = this.micCameraIndicatorsEnabled;
        if (!z) {
            statusIconContainer.removeIgnoredSlot(str3);
            statusIconContainer.removeIgnoredSlot(str2);
            statusIconContainer.removeIgnoredSlot(str);
        } else {
            if (z) {
                statusIconContainer.addIgnoredSlot(str3);
                statusIconContainer.addIgnoredSlot(str2);
            } else {
                statusIconContainer.removeIgnoredSlot(str3);
                statusIconContainer.removeIgnoredSlot(str2);
            }
            statusIconContainer.removeIgnoredSlot(str);
        }
    }
}
