package androidx.profileinstaller;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Process;
import androidx.profileinstaller.ProfileInstaller;
import java.io.File;
import java.io.IOException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class ProfileInstallReceiver extends BroadcastReceiver {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ResultDiagnostics implements ProfileInstaller.DiagnosticsCallback {
        public ResultDiagnostics() {
        }

        @Override // androidx.profileinstaller.ProfileInstaller.DiagnosticsCallback
        public final void onDiagnosticReceived() {
            ProfileInstaller.LOG_DIAGNOSTICS.onDiagnosticReceived();
        }

        @Override // androidx.profileinstaller.ProfileInstaller.DiagnosticsCallback
        public final void onResultReceived(int i, Object obj) {
            ProfileInstaller.LOG_DIAGNOSTICS.onResultReceived(i, obj);
            ProfileInstallReceiver.this.setResultCode(i);
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) throws IOException {
        Bundle extras;
        if (intent == null) {
            return;
        }
        String action = intent.getAction();
        if ("androidx.profileinstaller.action.INSTALL_PROFILE".equals(action)) {
            ProfileInstaller.writeProfile(context, new ProfileInstallReceiver$$ExternalSyntheticLambda0(), new ResultDiagnostics(), true);
            return;
        }
        if ("androidx.profileinstaller.action.SKIP_FILE".equals(action)) {
            Bundle extras2 = intent.getExtras();
            if (extras2 != null) {
                String string = extras2.getString("EXTRA_SKIP_FILE_OPERATION");
                if (!"WRITE_SKIP_FILE".equals(string)) {
                    if ("DELETE_SKIP_FILE".equals(string)) {
                        ProfileInstallReceiver$$ExternalSyntheticLambda0 profileInstallReceiver$$ExternalSyntheticLambda0 = new ProfileInstallReceiver$$ExternalSyntheticLambda0();
                        ResultDiagnostics resultDiagnostics = new ResultDiagnostics();
                        String str = ProfileInstaller.PROFILE_BASE_DIR;
                        new File(context.getFilesDir(), "profileinstaller_profileWrittenFor_lastUpdateTime.dat").delete();
                        ProfileInstaller.result(profileInstallReceiver$$ExternalSyntheticLambda0, resultDiagnostics, 11, null);
                        return;
                    }
                    return;
                }
                ProfileInstallReceiver$$ExternalSyntheticLambda0 profileInstallReceiver$$ExternalSyntheticLambda02 = new ProfileInstallReceiver$$ExternalSyntheticLambda0();
                ResultDiagnostics resultDiagnostics2 = new ResultDiagnostics();
                String str2 = ProfileInstaller.PROFILE_BASE_DIR;
                try {
                    ProfileInstaller.noteProfileWrittenFor(context.getPackageManager().getPackageInfo(context.getApplicationContext().getPackageName(), 0), context.getFilesDir());
                    ProfileInstaller.result(profileInstallReceiver$$ExternalSyntheticLambda02, resultDiagnostics2, 10, null);
                    return;
                } catch (PackageManager.NameNotFoundException e) {
                    ProfileInstaller.result(profileInstallReceiver$$ExternalSyntheticLambda02, resultDiagnostics2, 7, e);
                    return;
                }
            }
            return;
        }
        if ("androidx.profileinstaller.action.SAVE_PROFILE".equals(action)) {
            Process.sendSignal(Process.myPid(), 10);
            ProfileInstaller.LOG_DIAGNOSTICS.onResultReceived(12, null);
            setResultCode(12);
            return;
        }
        if (!"androidx.profileinstaller.action.BENCHMARK_OPERATION".equals(action) || (extras = intent.getExtras()) == null) {
            return;
        }
        String string2 = extras.getString("EXTRA_BENCHMARK_OPERATION");
        if ("DROP_SHADER_CACHE".equals(string2)) {
            if (BenchmarkOperation.deleteFilesRecursively(context.createDeviceProtectedStorageContext().getCacheDir())) {
                ProfileInstaller.LOG_DIAGNOSTICS.onResultReceived(14, null);
                setResultCode(14);
                return;
            } else {
                ProfileInstaller.LOG_DIAGNOSTICS.onResultReceived(15, null);
                setResultCode(15);
                return;
            }
        }
        if (!"SAVE_PROFILE".equals(string2)) {
            ProfileInstaller.LOG_DIAGNOSTICS.onResultReceived(16, null);
            setResultCode(16);
        } else {
            Process.sendSignal(extras.getInt("EXTRA_PID", Process.myPid()), 10);
            ProfileInstaller.LOG_DIAGNOSTICS.onResultReceived(12, null);
            setResultCode(12);
        }
    }
}
