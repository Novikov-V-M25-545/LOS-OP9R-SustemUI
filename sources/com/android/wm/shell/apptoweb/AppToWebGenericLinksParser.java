package com.android.wm.shell.apptoweb;

import android.content.Context;
import android.provider.DeviceConfig;
import android.webkit.URLUtil;
import com.android.wm.shell.R;
import com.android.wm.shell.shared.desktopmode.DesktopConfig;
import com.android.wm.shell.shared.desktopmode.DesktopConfigImpl;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AppToWebGenericLinksParser {
    public Context context;
    public DesktopConfig desktopConfig;
    public Map genericLinksMap;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DeviceConfigListener implements DeviceConfig.OnPropertiesChangedListener {
        public /* synthetic */ AppToWebGenericLinksParser this$0;

        public final void onPropertiesChanged(DeviceConfig.Properties properties) {
            if (properties.getKeyset().contains("generic_links_flag")) {
                this.this$0.updateGenericLinksMap();
            }
        }
    }

    public final void updateGenericLinksMap() {
        String string = ((DesktopConfigImpl) this.desktopConfig).useAppToWebBuildTimeGenericLinks ? this.context.getResources().getString(R.string.generic_links_list) : DeviceConfig.getString("app_compat_overrides", "generic_links_flag", "");
        if (string == null) {
            return;
        }
        List listSplit$default = StringsKt.split$default(string, new String[]{" "}, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listSplit$default) {
            if (StringsKt.contains$default((String) obj, ':')) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            List listSplit$default2 = StringsKt.split$default((String) obj2, new char[]{':'}, 2);
            arrayList2.add(new Pair((String) listSplit$default2.get(0), (String) listSplit$default2.get(1)));
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj3 = arrayList2.get(i);
            i++;
            if (URLUtil.isNetworkUrl((String) ((Pair) obj3).getSecond())) {
                arrayList3.add(obj3);
            }
        }
        this.genericLinksMap.clear();
        MapsKt.putAll(this.genericLinksMap, arrayList3);
    }
}
