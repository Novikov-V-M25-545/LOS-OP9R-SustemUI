package com.android.systemui.common.data.repository;

import android.content.pm.PackageInstaller;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.UserHandle;
import android.text.TextUtils;
import com.android.systemui.common.shared.model.PackageInstallSession;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PackageInstallerMonitor extends PackageInstaller.SessionCallback {
    public static final Companion Companion = null;
    public final StateFlowImpl _installSessions;
    public final Handler bgHandler;
    public final ReadonlyStateFlow installSessionsForPrimaryUser;
    public final Logger logger;
    public final PackageInstaller packageInstaller;
    public final Map sessions = new LinkedHashMap();

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
        public static final PackageInstallSession access$toModel(PackageInstaller.SessionInfo sessionInfo) {
            Companion companion = PackageInstallerMonitor.Companion;
            if (TextUtils.isEmpty(sessionInfo.appPackageName)) {
                return null;
            }
            int i = sessionInfo.sessionId;
            String str = sessionInfo.appPackageName;
            Bitmap appIcon = sessionInfo.getAppIcon();
            UserHandle user = sessionInfo.getUser();
            PackageInstallSession packageInstallSession = new PackageInstallSession();
            packageInstallSession.sessionId = i;
            packageInstallSession.packageName = str;
            packageInstallSession.icon = appIcon;
            packageInstallSession.user = user;
            VarHandle.storeStoreFence();
            return packageInstallSession;
        }
    }

    public PackageInstallerMonitor(Handler handler, CoroutineScope coroutineScope, LogBuffer logBuffer, PackageInstaller packageInstaller) {
        this.bgHandler = handler;
        this.packageInstaller = packageInstaller;
        this.logger = new Logger(logBuffer, "PackageInstallerMonitor");
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(EmptyList.INSTANCE);
        StateFlow subscriptionCount = stateFlowImplMutableStateFlow.getSubscriptionCount();
        PackageInstallerMonitor$_installSessions$lambda$1$$inlined$map$1 packageInstallerMonitor$_installSessions$lambda$1$$inlined$map$1 = new PackageInstallerMonitor$_installSessions$lambda$1$$inlined$map$1();
        packageInstallerMonitor$_installSessions$lambda$1$$inlined$map$1.$this_unsafeTransform$inlined = subscriptionCount;
        VarHandle.storeStoreFence();
        FlowKt.launchIn(FlowKt.onEach(FlowKt.dropWhile(FlowKt.distinctUntilChanged(packageInstallerMonitor$_installSessions$lambda$1$$inlined$map$1), new PackageInstallerMonitor$_installSessions$1$2(2, null)), new PackageInstallerMonitor$_installSessions$1$3(this, null)), coroutineScope);
        this._installSessions = stateFlowImplMutableStateFlow;
        this.installSessionsForPrimaryUser = new ReadonlyStateFlow(stateFlowImplMutableStateFlow);
    }

    @Override // android.content.pm.PackageInstaller.SessionCallback
    public final void onBadgingChanged(int i) {
        Logger logger = this.logger;
        PackageInstallerMonitor$$ExternalSyntheticLambda0 packageInstallerMonitor$$ExternalSyntheticLambda0 = new PackageInstallerMonitor$$ExternalSyntheticLambda0(0);
        LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.INFO, packageInstallerMonitor$$ExternalSyntheticLambda0, null);
        logMessageObtain.setInt1(i);
        logger.getBuffer().commit(logMessageObtain);
        updateSession(i);
    }

    @Override // android.content.pm.PackageInstaller.SessionCallback
    public final void onCreated(int i) {
        Logger logger = this.logger;
        PackageInstallerMonitor$$ExternalSyntheticLambda0 packageInstallerMonitor$$ExternalSyntheticLambda0 = new PackageInstallerMonitor$$ExternalSyntheticLambda0(2);
        LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.INFO, packageInstallerMonitor$$ExternalSyntheticLambda0, null);
        logMessageObtain.setInt1(i);
        logger.getBuffer().commit(logMessageObtain);
        updateSession(i);
    }

    @Override // android.content.pm.PackageInstaller.SessionCallback
    public final void onFinished(int i, boolean z) {
        Logger logger = this.logger;
        PackageInstallerMonitor$$ExternalSyntheticLambda0 packageInstallerMonitor$$ExternalSyntheticLambda0 = new PackageInstallerMonitor$$ExternalSyntheticLambda0(1);
        LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.INFO, packageInstallerMonitor$$ExternalSyntheticLambda0, null);
        logMessageObtain.setInt1(i);
        logger.getBuffer().commit(logMessageObtain);
        synchronized (this.sessions) {
            this.sessions.remove(Integer.valueOf(i));
            updateInstallerSessionsFlow();
        }
    }

    public final void updateInstallerSessionsFlow() {
        this._installSessions.setValue(CollectionsKt.toList(this.sessions.values()));
    }

    public final void updateSession(int i) {
        PackageInstaller.SessionInfo sessionInfo = this.packageInstaller.getSessionInfo(i);
        synchronized (this.sessions) {
            try {
                if (sessionInfo == null) {
                } else {
                    PackageInstallSession packageInstallSessionAccess$toModel = Companion.access$toModel(sessionInfo);
                    if (packageInstallSessionAccess$toModel != null) {
                        this.sessions.put(Integer.valueOf(i), packageInstallSessionAccess$toModel);
                    }
                }
                updateInstallerSessionsFlow();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.pm.PackageInstaller.SessionCallback
    public final void onActiveChanged(int i, boolean z) {
    }

    @Override // android.content.pm.PackageInstaller.SessionCallback
    public final void onProgressChanged(int i, float f) {
    }
}
