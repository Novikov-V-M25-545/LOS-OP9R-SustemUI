package com.android.systemui.log.table;

import android.icu.text.SimpleDateFormat;
import java.util.Locale;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class TableLogBufferImplKt {
    public static final SimpleDateFormat TABLE_LOG_DATE_FORMAT = new SimpleDateFormat("MM-dd HH:mm:ss.SSS", Locale.US);
}
