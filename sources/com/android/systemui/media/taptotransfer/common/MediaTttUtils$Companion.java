package com.android.systemui.media.taptotransfer.common;

import android.content.Context;
import android.content.pm.PackageManager;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.media.taptotransfer.common.MediaTttIcon;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class MediaTttUtils$Companion {
    public static IconInfo getIconInfoFromPackageName(Context context, String str, boolean z, Function0 function0) {
        if (str != null) {
            PackageManager packageManager = context.getPackageManager();
            try {
                String string = packageManager.getApplicationInfo(str, PackageManager.ApplicationInfoFlags.of(0L)).loadLabel(packageManager).toString();
                return new IconInfo(z ? new ContentDescription.Loaded(context.getString(R.string.media_transfer_receiver_content_description_with_app_name, string)) : new ContentDescription.Loaded(string), new MediaTttIcon.Loaded(packageManager.getApplicationIcon(str)), null, true);
            } catch (PackageManager.NameNotFoundException unused) {
                function0.invoke();
            }
        }
        ContentDescription.Resource resource = z ? new ContentDescription.Resource(R.string.media_transfer_receiver_content_description_unknown_app) : new ContentDescription.Resource(R.string.media_output_dialog_unknown_launch_app_name);
        MediaTttIcon.Resource resource2 = new MediaTttIcon.Resource();
        VarHandle.storeStoreFence();
        return new IconInfo(resource, resource2, Integer.valueOf(android.R.color.materialColorOnTertiary), false);
    }
}
