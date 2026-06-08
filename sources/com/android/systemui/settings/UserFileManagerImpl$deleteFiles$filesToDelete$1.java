package com.android.systemui.settings;

import java.io.File;
import java.io.FilenameFilter;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class UserFileManagerImpl$deleteFiles$filesToDelete$1 implements FilenameFilter {
    public /* synthetic */ List $aliveUserFilePrefix;

    @Override // java.io.FilenameFilter
    public final boolean accept(File file, String str) {
        str.getClass();
        if (!str.startsWith("__USER_")) {
            return false;
        }
        List list = this.$aliveUserFilePrefix;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (str.startsWith((String) obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList.isEmpty();
    }
}
