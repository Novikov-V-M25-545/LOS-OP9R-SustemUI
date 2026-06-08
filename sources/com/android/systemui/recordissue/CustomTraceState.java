package com.android.systemui.recordissue;

import android.content.SharedPreferences;
import com.android.traceur.PresetTraceConfigs;
import com.android.traceur.TraceConfig;
import java.util.Set;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class CustomTraceState {
    public SharedPreferences prefs;

    public final TraceConfig getTraceConfig() {
        PresetTraceConfigs.TraceOptions traceOptions = new PresetTraceConfigs.TraceOptions(this.prefs.getInt("key_bufferSizeKb", PresetTraceConfigs.getDefaultConfig().bufferSizeKb), this.prefs.getBoolean("key_winscope", PresetTraceConfigs.getDefaultConfig().winscope), this.prefs.getBoolean("key_apps", PresetTraceConfigs.getDefaultConfig().apps), this.prefs.getBoolean("key_longTrace", PresetTraceConfigs.getDefaultConfig().longTrace), this.prefs.getBoolean("key_attachToBugReport", PresetTraceConfigs.getDefaultConfig().attachToBugreport), this.prefs.getInt("key_maxLongTraceSizeMb", PresetTraceConfigs.getDefaultConfig().maxLongTraceSizeMb), this.prefs.getInt("key_maxLongTraceDurationInMinutes", PresetTraceConfigs.getDefaultConfig().maxLongTraceDurationMinutes));
        Set<String> stringSet = this.prefs.getStringSet("key_tags", PresetTraceConfigs.getDefaultConfig().tags);
        if (stringSet == null) {
            stringSet = PresetTraceConfigs.getDefaultConfig().tags;
        }
        return new TraceConfig(traceOptions, stringSet);
    }
}
