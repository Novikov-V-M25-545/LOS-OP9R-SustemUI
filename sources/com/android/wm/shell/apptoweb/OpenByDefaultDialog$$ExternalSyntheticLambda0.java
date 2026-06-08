package com.android.wm.shell.apptoweb;

import android.content.pm.PackageManager;
import android.content.pm.verify.domain.DomainVerificationManager;
import android.util.Slog;
import android.widget.RadioButton;
import com.android.wm.shell.desktopmode.DesktopModeUiEventLogger;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class OpenByDefaultDialog$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OpenByDefaultDialog f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean zIsChecked;
        int i = this.$r8$classId;
        OpenByDefaultDialog openByDefaultDialog = this.f$0;
        switch (i) {
            case 0:
                openByDefaultDialog.closeMenu();
                break;
            default:
                openByDefaultDialog.getClass();
                try {
                    DomainVerificationManager domainVerificationManager = openByDefaultDialog.domainVerificationManager;
                    String str = openByDefaultDialog.packageName;
                    RadioButton radioButton = openByDefaultDialog.openInAppButton;
                    if (radioButton == null) {
                        radioButton = null;
                    }
                    domainVerificationManager.setDomainVerificationLinkHandlingAllowed(str, radioButton.isChecked());
                } catch (PackageManager.NameNotFoundException e) {
                    Slog.e("OpenByDefaultDialog", "Failed to change link handling policy due to the package name is not found: " + e);
                }
                if (openByDefaultDialog.linkHandlingAllowed) {
                    RadioButton radioButton2 = openByDefaultDialog.openInBrowserButton;
                    zIsChecked = (radioButton2 != null ? radioButton2 : null).isChecked();
                } else {
                    RadioButton radioButton3 = openByDefaultDialog.openInAppButton;
                    zIsChecked = (radioButton3 != null ? radioButton3 : null).isChecked();
                }
                if (zIsChecked) {
                    openByDefaultDialog.desktopModeUiEventLogger.log(openByDefaultDialog.taskInfo, DesktopModeUiEventLogger.DesktopUiEventEnum.DESKTOP_WINDOWING_APP_TO_WEB_CHANGE_OPEN_BY_DEFAULT_SETTINGS);
                }
                openByDefaultDialog.closeMenu();
                break;
        }
        return Unit.INSTANCE;
    }
}
