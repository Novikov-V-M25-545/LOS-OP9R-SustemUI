package com.android.systemui.qs;

import android.app.IActivityManager;
import android.app.IForegroundServiceObserver;
import android.app.job.IUserVisibleJobObserver;
import android.app.job.JobScheduler;
import android.app.job.UserVisibleJobSummary;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.IBinder;
import android.os.UserHandle;
import android.text.format.DateUtils;
import android.util.ArrayMap;
import android.util.IndentingPrintWriter;
import android.util.StatsEvent;
import android.util.StatsLog;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.keyguard.ActiveUnlockConfig$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.BiometricUnlockLogger$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.Expandable;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.deviceentry.data.repository.FaceWakeUpTriggersConfigImpl$$ExternalSyntheticOutline0;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.qs.footer.data.repository.ForegroundServicesRepositoryImpl$foregroundServicesCount$1$listener$1;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.shade.domain.interactor.ShadeDialogContextInteractorImpl;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.util.DeviceConfigProxy;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.impl.SystemClockImpl;
import com.android.wm.shell.R;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FgsManagerControllerImpl implements Dumpable, FgsManagerController {
    public final StateFlowImpl _showFooterDot;
    public final IActivityManager activityManager;
    public final AppListAdapter appListAdapter;
    public final Executor backgroundExecutor;
    public final BroadcastDispatcher broadcastDispatcher;
    public final Set currentProfileIds;
    public final DeviceConfigProxy deviceConfigProxy;
    public SystemUIDialog dialog;
    public final DialogTransitionAnimator dialogTransitionAnimator;
    public final DumpManager dumpManager;
    public final ForegroundServiceObserver foregroundServiceObserver;
    public boolean informJobSchedulerOfPendingAppStop;
    public boolean initialized;
    public final JobScheduler jobScheduler;
    public int lastNumberOfVisiblePackages;
    public final Object lock;
    public final Executor mainExecutor;
    public boolean newChangesSinceDialogWasDismissed;
    public final Set onDialogDismissedListeners;
    public final Set onNumberOfPackagesChangedListeners;
    public final PackageManager packageManager;
    public final Resources resources;
    public final ArrayMap runningApps;
    public final Map runningTaskIdentifiers;
    public final ShadeDialogContextInteractorImpl shadeDialogContextRepository;
    public final ReadonlyStateFlow showFooterDot;
    public boolean showStopBtnForUserAllowlistedApps;
    public boolean showUserVisibleJobs;
    public final Lazy stoppableApps$delegate;
    public final SystemClock systemClock;
    public final SystemUIDialog.Factory systemUIDialogFactory;
    public final UserTracker userTracker;
    public final FgsManagerControllerImpl$userTrackerCallback$1 userTrackerCallback;
    public final UserVisibleJobObserver userVisibleJobObserver;
    public final Lazy vendorStoppableApps$delegate;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AppItemViewHolder extends RecyclerView.ViewHolder {
        public TextView appLabelView;
        public TextView durationView;
        public ImageView iconView;
        public Button stopButton;
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AppListAdapter extends RecyclerView.Adapter {
        public final Object lock = new Object();
        public List data = EmptyList.INSTANCE;

        public AppListAdapter() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final int getItemCount() {
            return this.data.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
            Object obj;
            AppItemViewHolder appItemViewHolder = (AppItemViewHolder) viewHolder;
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            synchronized (this.lock) {
                obj = this.data.get(i);
                ref$ObjectRef.element = obj;
            }
            FgsManagerControllerImpl fgsManagerControllerImpl = FgsManagerControllerImpl.this;
            appItemViewHolder.iconView.setImageDrawable(((RunningApp) obj).icon);
            appItemViewHolder.appLabelView.setText(((RunningApp) ref$ObjectRef.element).appLabel);
            TextView textView = appItemViewHolder.durationView;
            ((SystemClockImpl) fgsManagerControllerImpl.systemClock).getClass();
            textView.setText(DateUtils.formatDuration(Math.max(android.os.SystemClock.elapsedRealtime() - ((RunningApp) ref$ObjectRef.element).timeStarted, 60000L), 20));
            Button button = appItemViewHolder.stopButton;
            FgsManagerControllerImpl$AppListAdapter$onBindViewHolder$2$1 fgsManagerControllerImpl$AppListAdapter$onBindViewHolder$2$1 = new FgsManagerControllerImpl$AppListAdapter$onBindViewHolder$2$1();
            fgsManagerControllerImpl$AppListAdapter$onBindViewHolder$2$1.$this_with = appItemViewHolder;
            fgsManagerControllerImpl$AppListAdapter$onBindViewHolder$2$1.this$0 = fgsManagerControllerImpl;
            fgsManagerControllerImpl$AppListAdapter$onBindViewHolder$2$1.$runningApp = ref$ObjectRef;
            VarHandle.storeStoreFence();
            button.setOnClickListener(fgsManagerControllerImpl$AppListAdapter$onBindViewHolder$2$1);
            if (((RunningApp) ref$ObjectRef.element).uiControl == UIControl.HIDE_BUTTON) {
                appItemViewHolder.stopButton.setVisibility(4);
            }
            if (((RunningApp) ref$ObjectRef.element).stopped) {
                appItemViewHolder.stopButton.setEnabled(false);
                appItemViewHolder.stopButton.setText(R.string.fgs_manager_app_item_stop_button_stopped_label);
                appItemViewHolder.durationView.setVisibility(8);
            } else {
                appItemViewHolder.stopButton.setEnabled(true);
                appItemViewHolder.stopButton.setText(R.string.fgs_manager_app_item_stop_button_label);
                appItemViewHolder.durationView.setVisibility(0);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final RecyclerView.ViewHolder onCreateViewHolder(int i, ViewGroup viewGroup) {
            View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.fgs_manager_app_item, viewGroup, false);
            AppItemViewHolder appItemViewHolder = new AppItemViewHolder(viewInflate);
            appItemViewHolder.appLabelView = (TextView) viewInflate.requireViewById(R.id.fgs_manager_app_item_label);
            appItemViewHolder.durationView = (TextView) viewInflate.requireViewById(R.id.fgs_manager_app_item_duration);
            appItemViewHolder.iconView = (ImageView) viewInflate.requireViewById(R.id.fgs_manager_app_item_icon);
            appItemViewHolder.stopButton = (Button) viewInflate.requireViewById(R.id.fgs_manager_app_item_stop_button);
            VarHandle.storeStoreFence();
            return appItemViewHolder;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ForegroundServiceObserver extends IForegroundServiceObserver.Stub {
        public ForegroundServiceObserver() {
        }

        public final void onForegroundStateChanged(IBinder iBinder, String str, int i, boolean z) {
            FgsManagerControllerImpl fgsManagerControllerImpl = FgsManagerControllerImpl.this;
            synchronized (fgsManagerControllerImpl.lock) {
                try {
                    UserPackage userPackage = fgsManagerControllerImpl.new UserPackage(i, str);
                    if (z) {
                        Map map = fgsManagerControllerImpl.runningTaskIdentifiers;
                        Object startTimeAndIdentifiers = map.get(userPackage);
                        if (startTimeAndIdentifiers == null) {
                            startTimeAndIdentifiers = new StartTimeAndIdentifiers(fgsManagerControllerImpl.systemClock);
                            map.put(userPackage, startTimeAndIdentifiers);
                        }
                        ((StartTimeAndIdentifiers) startTimeAndIdentifiers).fgsTokens.add(iBinder);
                    } else {
                        StartTimeAndIdentifiers startTimeAndIdentifiers2 = (StartTimeAndIdentifiers) fgsManagerControllerImpl.runningTaskIdentifiers.get(userPackage);
                        if (startTimeAndIdentifiers2 != null) {
                            startTimeAndIdentifiers2.fgsTokens.remove(iBinder);
                            if (startTimeAndIdentifiers2.fgsTokens.isEmpty() && startTimeAndIdentifiers2.jobSummaries.isEmpty()) {
                                fgsManagerControllerImpl.runningTaskIdentifiers.remove(userPackage);
                            }
                        }
                    }
                    fgsManagerControllerImpl.updateNumberOfVisibleRunningPackagesLocked();
                    fgsManagerControllerImpl.updateAppItemsLocked(false);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class RunningApp {
        public CharSequence appLabel = "";
        public Drawable icon;
        public final String packageName;
        public boolean stopped;
        public final long timeStarted;
        public final UIControl uiControl;
        public final int userId;

        public RunningApp(int i, String str, long j, UIControl uIControl) {
            this.userId = i;
            this.packageName = str;
            this.timeStarted = j;
            this.uiControl = uIControl;
        }

        public final void dump(PrintWriter printWriter, SystemClock systemClock) {
            printWriter.println("RunningApp: [");
            ((IndentingPrintWriter) printWriter).increaseIndent();
            printWriter.println("userId=" + this.userId);
            FaceWakeUpTriggersConfigImpl$$ExternalSyntheticOutline0.m(printWriter, "packageName=", this.packageName);
            ((SystemClockImpl) systemClock).getClass();
            long jElapsedRealtime = android.os.SystemClock.elapsedRealtime();
            long j = this.timeStarted;
            printWriter.println("timeStarted=" + j + " (time since start = " + (jElapsedRealtime - j) + "ms)");
            StringBuilder sb = new StringBuilder("uiControl=");
            sb.append(this.uiControl);
            printWriter.println(sb.toString());
            printWriter.println("appLabel=" + ((Object) this.appLabel));
            printWriter.println("icon=" + this.icon);
            ActiveUnlockConfig$$ExternalSyntheticOutline0.m(printWriter, "stopped=", this.stopped);
            ((IndentingPrintWriter) printWriter).decreaseIndent();
            printWriter.println("]");
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RunningApp)) {
                return false;
            }
            RunningApp runningApp = (RunningApp) obj;
            return this.userId == runningApp.userId && Intrinsics.areEqual(this.packageName, runningApp.packageName) && this.timeStarted == runningApp.timeStarted && this.uiControl == runningApp.uiControl;
        }

        public final int hashCode() {
            return this.uiControl.hashCode() + Scale$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(Integer.hashCode(this.userId) * 31, this.packageName, 31), 31, this.timeStarted);
        }

        public final String toString() {
            StringBuilder sbM = BiometricUnlockLogger$$ExternalSyntheticOutline0.m(this.userId, "RunningApp(userId=", ", packageName=", this.packageName, ", timeStarted=");
            sbM.append(this.timeStarted);
            sbM.append(", uiControl=");
            sbM.append(this.uiControl);
            sbM.append(")");
            return sbM.toString();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class StartTimeAndIdentifiers {
        public final Set fgsTokens;
        public final Set jobSummaries;
        public final long startTime;
        public final SystemClock systemClock;

        public StartTimeAndIdentifiers(SystemClock systemClock) {
            this.systemClock = systemClock;
            ((SystemClockImpl) systemClock).getClass();
            this.startTime = android.os.SystemClock.elapsedRealtime();
            this.fgsTokens = new LinkedHashSet();
            this.jobSummaries = new LinkedHashSet();
        }

        public final void dump(PrintWriter printWriter) {
            printWriter.println("StartTimeAndIdentifiers: [");
            ((IndentingPrintWriter) printWriter).increaseIndent();
            ((SystemClockImpl) this.systemClock).getClass();
            long jElapsedRealtime = android.os.SystemClock.elapsedRealtime();
            long j = this.startTime;
            printWriter.println("startTime=" + j + " (time running = " + (jElapsedRealtime - j) + "ms)");
            printWriter.println("fgs tokens: [");
            ((IndentingPrintWriter) printWriter).increaseIndent();
            Iterator it = this.fgsTokens.iterator();
            while (it.hasNext()) {
                printWriter.println(String.valueOf((IBinder) it.next()));
            }
            ((IndentingPrintWriter) printWriter).decreaseIndent();
            printWriter.println("job summaries: [");
            ((IndentingPrintWriter) printWriter).increaseIndent();
            Iterator it2 = this.jobSummaries.iterator();
            while (it2.hasNext()) {
                printWriter.println(String.valueOf((UserVisibleJobSummary) it2.next()));
            }
            ((IndentingPrintWriter) printWriter).decreaseIndent();
            printWriter.println("]");
            ((IndentingPrintWriter) printWriter).decreaseIndent();
            printWriter.println("]");
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof StartTimeAndIdentifiers) && Intrinsics.areEqual(this.systemClock, ((StartTimeAndIdentifiers) obj).systemClock);
        }

        public final int hashCode() {
            return this.systemClock.hashCode();
        }

        public final String toString() {
            return "StartTimeAndIdentifiers(systemClock=" + this.systemClock + ")";
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class UIControl {
        public static final /* synthetic */ UIControl[] $VALUES;
        public static final UIControl HIDE_BUTTON;
        public static final UIControl HIDE_ENTRY;
        public static final UIControl NORMAL;

        static {
            UIControl uIControl = new UIControl("NORMAL", 0);
            NORMAL = uIControl;
            UIControl uIControl2 = new UIControl("HIDE_BUTTON", 1);
            HIDE_BUTTON = uIControl2;
            UIControl uIControl3 = new UIControl("HIDE_ENTRY", 2);
            HIDE_ENTRY = uIControl3;
            UIControl[] uIControlArr = {uIControl, uIControl2, uIControl3};
            $VALUES = uIControlArr;
            EnumEntriesKt.enumEntries(uIControlArr);
        }

        public static UIControl valueOf(String str) {
            return (UIControl) Enum.valueOf(UIControl.class, str);
        }

        public static UIControl[] values() {
            return (UIControl[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class UserPackage {
        public int backgroundRestrictionExemptionReason;
        public final String packageName;
        public UIControl uiControl;
        public boolean uiControlInitialized;
        public final Lazy uid$delegate;
        public final int userId;

        public UserPackage(int i, String str) {
            this.userId = i;
            this.packageName = str;
            FgsManagerControllerImpl$UserPackage$$ExternalSyntheticLambda0 fgsManagerControllerImpl$UserPackage$$ExternalSyntheticLambda0 = new FgsManagerControllerImpl$UserPackage$$ExternalSyntheticLambda0();
            fgsManagerControllerImpl$UserPackage$$ExternalSyntheticLambda0.f$0 = FgsManagerControllerImpl.this;
            fgsManagerControllerImpl$UserPackage$$ExternalSyntheticLambda0.f$1 = this;
            VarHandle.storeStoreFence();
            this.uid$delegate = LazyKt__LazyJVMKt.lazy(fgsManagerControllerImpl$UserPackage$$ExternalSyntheticLambda0);
            this.backgroundRestrictionExemptionReason = -1;
            this.uiControl = UIControl.NORMAL;
        }

        public final void dump(PrintWriter printWriter) {
            printWriter.println("UserPackage: [");
            ((IndentingPrintWriter) printWriter).increaseIndent();
            printWriter.println("userId=" + this.userId);
            printWriter.println("packageName=" + this.packageName);
            printWriter.println("uiControl=" + getUiControl() + " (reason=" + this.backgroundRestrictionExemptionReason + ")");
            ((IndentingPrintWriter) printWriter).decreaseIndent();
            printWriter.println("]");
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof UserPackage)) {
                return false;
            }
            UserPackage userPackage = (UserPackage) obj;
            return Intrinsics.areEqual(userPackage.packageName, this.packageName) && userPackage.userId == this.userId;
        }

        public final UIControl getUiControl() {
            if (!this.uiControlInitialized) {
                updateUiControl();
            }
            return this.uiControl;
        }

        public final int hashCode() {
            return Objects.hash(Integer.valueOf(this.userId), this.packageName);
        }

        /* JADX WARN: Removed duplicated region for block: B:31:0x0055  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void updateUiControl() {
            /*
                r3 = this;
                com.android.systemui.qs.FgsManagerControllerImpl r0 = com.android.systemui.qs.FgsManagerControllerImpl.this
                android.app.IActivityManager r1 = r0.activityManager
                kotlin.Lazy r2 = r3.uid$delegate
                java.lang.Object r2 = r2.getValue()
                java.lang.Number r2 = (java.lang.Number) r2
                int r2 = r2.intValue()
                int r1 = r1.getBackgroundRestrictionExemptionReason(r2)
                r3.backgroundRestrictionExemptionReason = r1
                r2 = 10
                if (r1 == r2) goto L55
                r2 = 11
                if (r1 == r2) goto L55
                r2 = 51
                if (r1 == r2) goto L52
                r2 = 63
                if (r1 == r2) goto L52
                r2 = 65
                if (r1 == r2) goto L48
                r2 = 300(0x12c, float:4.2E-43)
                if (r1 == r2) goto L55
                r2 = 318(0x13e, float:4.46E-43)
                if (r1 == r2) goto L55
                r2 = 320(0x140, float:4.48E-43)
                if (r1 == r2) goto L55
                r2 = 327(0x147, float:4.58E-43)
                if (r1 == r2) goto L55
                r2 = 55
                if (r1 == r2) goto L55
                r2 = 56
                if (r1 == r2) goto L55
                switch(r1) {
                    case 322: goto L55;
                    case 323: goto L55;
                    case 324: goto L55;
                    default: goto L45;
                }
            L45:
                com.android.systemui.qs.FgsManagerControllerImpl$UIControl r1 = com.android.systemui.qs.FgsManagerControllerImpl.UIControl.NORMAL
                goto L57
            L48:
                boolean r1 = r0.showStopBtnForUserAllowlistedApps
                if (r1 == 0) goto L4f
                com.android.systemui.qs.FgsManagerControllerImpl$UIControl r1 = com.android.systemui.qs.FgsManagerControllerImpl.UIControl.NORMAL
                goto L57
            L4f:
                com.android.systemui.qs.FgsManagerControllerImpl$UIControl r1 = com.android.systemui.qs.FgsManagerControllerImpl.UIControl.HIDE_BUTTON
                goto L57
            L52:
                com.android.systemui.qs.FgsManagerControllerImpl$UIControl r1 = com.android.systemui.qs.FgsManagerControllerImpl.UIControl.HIDE_ENTRY
                goto L57
            L55:
                com.android.systemui.qs.FgsManagerControllerImpl$UIControl r1 = com.android.systemui.qs.FgsManagerControllerImpl.UIControl.HIDE_BUTTON
            L57:
                r3.uiControl = r1
                kotlin.Lazy r1 = r0.stoppableApps$delegate
                java.lang.Object r1 = r1.getValue()
                java.lang.String[] r1 = (java.lang.String[]) r1
                java.lang.String r2 = r3.packageName
                boolean r1 = kotlin.collections.ArraysKt.contains(r1, r2)
                if (r1 != 0) goto L77
                kotlin.Lazy r0 = r0.vendorStoppableApps$delegate
                java.lang.Object r0 = r0.getValue()
                java.lang.String[] r0 = (java.lang.String[]) r0
                boolean r0 = kotlin.collections.ArraysKt.contains(r0, r2)
                if (r0 == 0) goto L7b
            L77:
                com.android.systemui.qs.FgsManagerControllerImpl$UIControl r0 = com.android.systemui.qs.FgsManagerControllerImpl.UIControl.NORMAL
                r3.uiControl = r0
            L7b:
                r0 = 1
                r3.uiControlInitialized = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.FgsManagerControllerImpl.UserPackage.updateUiControl():void");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class UserVisibleJobObserver extends IUserVisibleJobObserver.Stub {
        public UserVisibleJobObserver() {
        }

        public final void onUserVisibleJobStateChanged(UserVisibleJobSummary userVisibleJobSummary, boolean z) {
            FgsManagerControllerImpl fgsManagerControllerImpl = FgsManagerControllerImpl.this;
            synchronized (fgsManagerControllerImpl.lock) {
                try {
                    UserPackage userPackage = fgsManagerControllerImpl.new UserPackage(UserHandle.getUserId(userVisibleJobSummary.getCallingUid()), userVisibleJobSummary.getCallingPackageName());
                    if (z) {
                        Map map = fgsManagerControllerImpl.runningTaskIdentifiers;
                        Object startTimeAndIdentifiers = map.get(userPackage);
                        if (startTimeAndIdentifiers == null) {
                            startTimeAndIdentifiers = new StartTimeAndIdentifiers(fgsManagerControllerImpl.systemClock);
                            map.put(userPackage, startTimeAndIdentifiers);
                        }
                        ((StartTimeAndIdentifiers) startTimeAndIdentifiers).jobSummaries.add(userVisibleJobSummary);
                    } else {
                        StartTimeAndIdentifiers startTimeAndIdentifiers2 = (StartTimeAndIdentifiers) fgsManagerControllerImpl.runningTaskIdentifiers.get(userPackage);
                        if (startTimeAndIdentifiers2 != null) {
                            startTimeAndIdentifiers2.jobSummaries.remove(userVisibleJobSummary);
                            if (startTimeAndIdentifiers2.fgsTokens.isEmpty() && startTimeAndIdentifiers2.jobSummaries.isEmpty()) {
                                fgsManagerControllerImpl.runningTaskIdentifiers.remove(userPackage);
                            }
                        }
                    }
                    fgsManagerControllerImpl.updateNumberOfVisibleRunningPackagesLocked();
                    fgsManagerControllerImpl.updateAppItemsLocked(false);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.qs.FgsManagerControllerImpl$logEvent$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ int $event;
        public /* synthetic */ String $packageName;
        public /* synthetic */ long $timeLogged;
        public /* synthetic */ long $timeStarted;
        public /* synthetic */ int $userId;
        public /* synthetic */ FgsManagerControllerImpl this$0;

        @Override // java.lang.Runnable
        public final void run() {
            int packageUidAsUser = this.this$0.packageManager.getPackageUidAsUser(this.$packageName, this.$userId);
            int i = this.$event;
            long j = this.$timeLogged - this.$timeStarted;
            StatsEvent.Builder builderNewBuilder = StatsEvent.newBuilder();
            builderNewBuilder.setAtomId(450);
            builderNewBuilder.writeInt(packageUidAsUser);
            builderNewBuilder.addBooleanAnnotation((byte) 1, true);
            builderNewBuilder.writeInt(i);
            builderNewBuilder.writeLong(j);
            builderNewBuilder.usePooledBuffer();
            StatsLog.write(builderNewBuilder.build());
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.qs.FgsManagerControllerImpl$updateAppItemsLocked$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements Runnable {
        public /* synthetic */ Map $packagesToStartTime;
        public /* synthetic */ Set $profileIds;
        public /* synthetic */ boolean $refreshUiControls;
        public /* synthetic */ FgsManagerControllerImpl this$0;

        @Override // java.lang.Runnable
        public final void run() {
            RunningApp runningApp;
            FgsManagerControllerImpl fgsManagerControllerImpl = this.this$0;
            Map map = this.$packagesToStartTime;
            Set set = this.$profileIds;
            if (this.$refreshUiControls) {
                Iterator it = map.entrySet().iterator();
                while (it.hasNext()) {
                    ((UserPackage) ((Map.Entry) it.next()).getKey()).updateUiControl();
                }
            }
            Set setKeySet = map.keySet();
            ArrayList arrayList = new ArrayList();
            for (Object obj : setKeySet) {
                UserPackage userPackage = (UserPackage) obj;
                if (set.contains(Integer.valueOf(userPackage.userId)) && userPackage.getUiControl() != UIControl.HIDE_ENTRY && ((runningApp = (RunningApp) fgsManagerControllerImpl.runningApps.get(userPackage)) == null || !runningApp.stopped)) {
                    arrayList.add(obj);
                }
            }
            Set setKeySet2 = fgsManagerControllerImpl.runningApps.keySet();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : setKeySet2) {
                if (!map.containsKey((UserPackage) obj2)) {
                    arrayList2.add(obj2);
                }
            }
            int size = arrayList.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                int i3 = i2 + 1;
                UserPackage userPackage2 = (UserPackage) arrayList.get(i2);
                PackageManager packageManager = fgsManagerControllerImpl.packageManager;
                String str = userPackage2.packageName;
                int i4 = userPackage2.userId;
                ApplicationInfo applicationInfoAsUser = packageManager.getApplicationInfoAsUser(str, i, i4);
                ArrayMap arrayMap = fgsManagerControllerImpl.runningApps;
                int i5 = userPackage2.userId;
                String str2 = userPackage2.packageName;
                Object obj3 = map.get(userPackage2);
                obj3.getClass();
                long jLongValue = ((Number) obj3).longValue();
                UIControl uiControl = userPackage2.getUiControl();
                CharSequence applicationLabel = fgsManagerControllerImpl.packageManager.getApplicationLabel(applicationInfoAsUser);
                PackageManager packageManager2 = fgsManagerControllerImpl.packageManager;
                Drawable userBadgedIcon = packageManager2.getUserBadgedIcon(packageManager2.getApplicationIcon(applicationInfoAsUser), UserHandle.of(i4));
                RunningApp runningApp2 = new RunningApp(i5, str2, jLongValue, uiControl);
                runningApp2.appLabel = applicationLabel;
                runningApp2.icon = userBadgedIcon;
                arrayMap.put(userPackage2, runningApp2);
                String str3 = userPackage2.packageName;
                int i6 = userPackage2.userId;
                Object obj4 = fgsManagerControllerImpl.runningApps.get(userPackage2);
                obj4.getClass();
                FgsManagerControllerImpl fgsManagerControllerImpl2 = fgsManagerControllerImpl;
                fgsManagerControllerImpl2.logEvent(false, str3, i6, ((RunningApp) obj4).timeStarted);
                fgsManagerControllerImpl = fgsManagerControllerImpl2;
                i2 = i3;
                i = 0;
            }
            FgsManagerControllerImpl fgsManagerControllerImpl3 = fgsManagerControllerImpl;
            int size2 = arrayList2.size();
            int i7 = 0;
            while (i7 < size2) {
                Object obj5 = arrayList2.get(i7);
                i7++;
                UserPackage userPackage3 = (UserPackage) obj5;
                Object obj6 = fgsManagerControllerImpl3.runningApps.get(userPackage3);
                obj6.getClass();
                RunningApp runningApp3 = (RunningApp) obj6;
                RunningApp runningApp4 = new RunningApp(runningApp3.userId, runningApp3.packageName, runningApp3.timeStarted, runningApp3.uiControl);
                runningApp4.stopped = true;
                runningApp4.appLabel = runningApp3.appLabel;
                runningApp4.icon = runningApp3.icon;
                fgsManagerControllerImpl3.runningApps.put(userPackage3, runningApp4);
            }
            Executor executor = fgsManagerControllerImpl3.mainExecutor;
            FgsManagerControllerImpl$updateAppItems$4 fgsManagerControllerImpl$updateAppItems$4 = new FgsManagerControllerImpl$updateAppItems$4(0);
            fgsManagerControllerImpl$updateAppItems$4.this$0 = fgsManagerControllerImpl3;
            VarHandle.storeStoreFence();
            executor.execute(fgsManagerControllerImpl$updateAppItems$4);
        }
    }

    public FgsManagerControllerImpl(Resources resources, Executor executor, Executor executor2, SystemClock systemClock, IActivityManager iActivityManager, JobScheduler jobScheduler, PackageManager packageManager, UserTracker userTracker, DeviceConfigProxy deviceConfigProxy, DialogTransitionAnimator dialogTransitionAnimator, BroadcastDispatcher broadcastDispatcher, DumpManager dumpManager, SystemUIDialog.Factory factory, ShadeDialogContextInteractorImpl shadeDialogContextInteractorImpl) {
        this.resources = resources;
        this.mainExecutor = executor;
        this.backgroundExecutor = executor2;
        this.systemClock = systemClock;
        this.activityManager = iActivityManager;
        this.jobScheduler = jobScheduler;
        this.packageManager = packageManager;
        this.userTracker = userTracker;
        this.deviceConfigProxy = deviceConfigProxy;
        this.dialogTransitionAnimator = dialogTransitionAnimator;
        this.broadcastDispatcher = broadcastDispatcher;
        this.dumpManager = dumpManager;
        this.systemUIDialogFactory = factory;
        this.shadeDialogContextRepository = shadeDialogContextInteractorImpl;
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this._showFooterDot = stateFlowImplMutableStateFlow;
        this.showFooterDot = new ReadonlyStateFlow(stateFlowImplMutableStateFlow);
        this.showUserVisibleJobs = true;
        this.informJobSchedulerOfPendingAppStop = true;
        this.lock = new Object();
        this.currentProfileIds = new LinkedHashSet();
        this.runningTaskIdentifiers = new LinkedHashMap();
        this.appListAdapter = new AppListAdapter();
        this.runningApps = new ArrayMap();
        FgsManagerControllerImpl$userTrackerCallback$1 fgsManagerControllerImpl$userTrackerCallback$1 = new FgsManagerControllerImpl$userTrackerCallback$1();
        fgsManagerControllerImpl$userTrackerCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.userTrackerCallback = fgsManagerControllerImpl$userTrackerCallback$1;
        this.foregroundServiceObserver = new ForegroundServiceObserver();
        this.userVisibleJobObserver = new UserVisibleJobObserver();
        FgsManagerControllerImpl$$ExternalSyntheticLambda0 fgsManagerControllerImpl$$ExternalSyntheticLambda0 = new FgsManagerControllerImpl$$ExternalSyntheticLambda0(0);
        fgsManagerControllerImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.stoppableApps$delegate = LazyKt__LazyJVMKt.lazy(fgsManagerControllerImpl$$ExternalSyntheticLambda0);
        FgsManagerControllerImpl$$ExternalSyntheticLambda0 fgsManagerControllerImpl$$ExternalSyntheticLambda02 = new FgsManagerControllerImpl$$ExternalSyntheticLambda0(1);
        fgsManagerControllerImpl$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.vendorStoppableApps$delegate = LazyKt__LazyJVMKt.lazy(fgsManagerControllerImpl$$ExternalSyntheticLambda02);
        this.onNumberOfPackagesChangedListeners = new LinkedHashSet();
        this.onDialogDismissedListeners = new LinkedHashSet();
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        PrintWriter indentingPrintWriter = new IndentingPrintWriter(printWriter);
        synchronized (this.lock) {
            try {
                indentingPrintWriter.println("current user profiles = " + this.currentProfileIds);
                indentingPrintWriter.println("newChangesSinceDialogWasShown=" + this.newChangesSinceDialogWasDismissed);
                indentingPrintWriter.println("Running task identifiers: [");
                indentingPrintWriter.increaseIndent();
                for (Map.Entry entry : this.runningTaskIdentifiers.entrySet()) {
                    UserPackage userPackage = (UserPackage) entry.getKey();
                    StartTimeAndIdentifiers startTimeAndIdentifiers = (StartTimeAndIdentifiers) entry.getValue();
                    indentingPrintWriter.println("{");
                    indentingPrintWriter.increaseIndent();
                    userPackage.dump(indentingPrintWriter);
                    startTimeAndIdentifiers.dump(indentingPrintWriter);
                    indentingPrintWriter.decreaseIndent();
                    indentingPrintWriter.println("}");
                }
                indentingPrintWriter.decreaseIndent();
                indentingPrintWriter.println("]");
                indentingPrintWriter.println("Loaded package UI info: [");
                indentingPrintWriter.increaseIndent();
                for (Map.Entry entry2 : this.runningApps.entrySet()) {
                    UserPackage userPackage2 = (UserPackage) entry2.getKey();
                    RunningApp runningApp = (RunningApp) entry2.getValue();
                    indentingPrintWriter.println("{");
                    indentingPrintWriter.increaseIndent();
                    userPackage2.dump(indentingPrintWriter);
                    runningApp.dump(indentingPrintWriter, this.systemClock);
                    indentingPrintWriter.decreaseIndent();
                    indentingPrintWriter.println("}");
                }
                indentingPrintWriter.decreaseIndent();
                indentingPrintWriter.println("]");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final int getNumVisibleButtonsLocked() {
        Set<UserPackage> setKeySet = this.runningTaskIdentifiers.keySet();
        int i = 0;
        if ((setKeySet instanceof Collection) && setKeySet.isEmpty()) {
            return 0;
        }
        for (UserPackage userPackage : setKeySet) {
            if (userPackage.getUiControl() != UIControl.HIDE_BUTTON && this.currentProfileIds.contains(Integer.valueOf(userPackage.userId)) && (i = i + 1) < 0) {
                CollectionsKt__CollectionsKt.throwCountOverflow();
                throw null;
            }
        }
        return i;
    }

    public final int getNumVisiblePackagesLocked() {
        Set<UserPackage> setKeySet = this.runningTaskIdentifiers.keySet();
        int i = 0;
        if ((setKeySet instanceof Collection) && setKeySet.isEmpty()) {
            return 0;
        }
        for (UserPackage userPackage : setKeySet) {
            if (userPackage.getUiControl() != UIControl.HIDE_ENTRY && this.currentProfileIds.contains(Integer.valueOf(userPackage.userId)) && (i = i + 1) < 0) {
                CollectionsKt__CollectionsKt.throwCountOverflow();
                throw null;
            }
        }
        return i;
    }

    public final void logEvent(boolean z, String str, int i, long j) {
        ((SystemClockImpl) this.systemClock).getClass();
        long jElapsedRealtime = android.os.SystemClock.elapsedRealtime();
        int i2 = z ? 2 : 1;
        Executor executor = this.backgroundExecutor;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$packageName = str;
        anonymousClass1.$userId = i;
        anonymousClass1.$event = i2;
        anonymousClass1.$timeLogged = jElapsedRealtime;
        anonymousClass1.$timeStarted = j;
        VarHandle.storeStoreFence();
        executor.execute(anonymousClass1);
    }

    public final void showDialog$2(Expandable expandable) {
        synchronized (this.lock) {
            if (this.dialog == null) {
                SystemUIDialog systemUIDialogCreate = this.systemUIDialogFactory.create(this.shadeDialogContextRepository.getContext());
                systemUIDialogCreate.setTitle(R.string.fgs_manager_dialog_title);
                systemUIDialogCreate.setMessage(R.string.fgs_manager_dialog_message);
                Context context = systemUIDialogCreate.getContext();
                RecyclerView recyclerView = new RecyclerView(context);
                recyclerView.setLayoutManager(new LinearLayoutManager(1));
                recyclerView.setAdapter(this.appListAdapter);
                systemUIDialogCreate.setView(recyclerView, 0, context.getResources().getDimensionPixelSize(R.dimen.fgs_manager_list_top_spacing), 0, 0);
                this.dialog = systemUIDialogCreate;
                FgsManagerControllerImpl$showDialog$1$1 fgsManagerControllerImpl$showDialog$1$1 = new FgsManagerControllerImpl$showDialog$1$1();
                fgsManagerControllerImpl$showDialog$1$1.this$0 = this;
                fgsManagerControllerImpl$showDialog$1$1.$recyclerView = recyclerView;
                VarHandle.storeStoreFence();
                systemUIDialogCreate.setOnDismissListener(fgsManagerControllerImpl$showDialog$1$1);
                Executor executor = this.mainExecutor;
                FgsManagerControllerImpl$showDialog$1$2 fgsManagerControllerImpl$showDialog$1$2 = new FgsManagerControllerImpl$showDialog$1$2();
                fgsManagerControllerImpl$showDialog$1$2.$expandable = expandable;
                fgsManagerControllerImpl$showDialog$1$2.this$0 = this;
                fgsManagerControllerImpl$showDialog$1$2.$dialog = systemUIDialogCreate;
                VarHandle.storeStoreFence();
                executor.execute(fgsManagerControllerImpl$showDialog$1$2);
                updateAppItemsLocked(true);
            }
        }
    }

    public final void updateAppItemsLocked(boolean z) {
        if (this.dialog == null) {
            Executor executor = this.backgroundExecutor;
            FgsManagerControllerImpl$updateAppItems$4 fgsManagerControllerImpl$updateAppItems$4 = new FgsManagerControllerImpl$updateAppItems$4(1);
            fgsManagerControllerImpl$updateAppItems$4.this$0 = this;
            VarHandle.storeStoreFence();
            executor.execute(fgsManagerControllerImpl$updateAppItems$4);
            return;
        }
        Map map = this.runningTaskIdentifiers;
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            linkedHashMap.put(entry.getKey(), Long.valueOf(((StartTimeAndIdentifiers) entry.getValue()).startTime));
        }
        Set set = CollectionsKt.toSet(this.currentProfileIds);
        Executor executor2 = this.backgroundExecutor;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        anonymousClass2.$packagesToStartTime = linkedHashMap;
        anonymousClass2.$profileIds = set;
        anonymousClass2.$refreshUiControls = z;
        VarHandle.storeStoreFence();
        executor2.execute(anonymousClass2);
    }

    public final void updateNumberOfVisibleRunningPackagesLocked() {
        int numVisiblePackagesLocked = getNumVisiblePackagesLocked();
        if (numVisiblePackagesLocked != this.lastNumberOfVisiblePackages) {
            this.lastNumberOfVisiblePackages = numVisiblePackagesLocked;
            this.newChangesSinceDialogWasDismissed = true;
            for (ForegroundServicesRepositoryImpl$foregroundServicesCount$1$listener$1 foregroundServicesRepositoryImpl$foregroundServicesCount$1$listener$1 : this.onNumberOfPackagesChangedListeners) {
                Executor executor = this.backgroundExecutor;
                FgsManagerControllerImpl$updateNumberOfVisibleRunningPackagesLocked$1$1 fgsManagerControllerImpl$updateNumberOfVisibleRunningPackagesLocked$1$1 = new FgsManagerControllerImpl$updateNumberOfVisibleRunningPackagesLocked$1$1();
                fgsManagerControllerImpl$updateNumberOfVisibleRunningPackagesLocked$1$1.$it = foregroundServicesRepositoryImpl$foregroundServicesCount$1$listener$1;
                fgsManagerControllerImpl$updateNumberOfVisibleRunningPackagesLocked$1$1.$num = numVisiblePackagesLocked;
                VarHandle.storeStoreFence();
                executor.execute(fgsManagerControllerImpl$updateNumberOfVisibleRunningPackagesLocked$1$1);
            }
        }
    }

    @Override // com.android.systemui.qs.FgsManagerController
    public final int visibleButtonsCount() {
        int numVisibleButtonsLocked;
        synchronized (this.lock) {
            numVisibleButtonsLocked = getNumVisibleButtonsLocked();
        }
        return numVisibleButtonsLocked;
    }
}
