package com.android.systemui.recordissue;

import android.content.DialogInterface;
import com.android.traceur.TraceConfig;
import java.util.Set;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class CustomTraceSettingsDialogDelegate$beforeCreate$1$1 implements DialogInterface.OnClickListener {
    public /* synthetic */ CustomTraceSettingsDialogDelegate this$0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        this.this$0.onSave.run();
        CustomTraceSettingsDialogDelegate customTraceSettingsDialogDelegate = this.this$0;
        CustomTraceState customTraceState = customTraceSettingsDialogDelegate.customTraceState;
        TraceConfig.Builder builder = customTraceSettingsDialogDelegate.builder;
        builder.getClass();
        int i2 = builder.bufferSizeKb;
        boolean z = builder.winscope;
        boolean z2 = builder.apps;
        boolean z3 = builder.longTrace;
        boolean z4 = builder.attachToBugreport;
        int i3 = builder.maxLongTraceSizeMb;
        int i4 = builder.maxLongTraceDurationMinutes;
        Set<String> set = builder.tags;
        customTraceState.getClass();
        customTraceState.prefs.edit().putStringSet("key_tags", set).apply();
        customTraceState.prefs.edit().putInt("key_bufferSizeKb", i2).putBoolean("key_winscope", z).putBoolean("key_apps", z2).putBoolean("key_longTrace", z3).putBoolean("key_attachToBugReport", z4).putInt("key_maxLongTraceSizeMb", i3).putInt("key_maxLongTraceDurationInMinutes", i4).apply();
    }
}
