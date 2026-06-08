package com.android.systemui.deviceentry.data.repository;

import android.content.res.Resources;
import android.os.Build;
import android.os.PowerManager;
import android.provider.Settings;
import com.android.systemui.Dumpable;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.power.shared.model.WakeSleepReason;
import com.android.systemui.util.settings.GlobalSettings;
import com.android.systemui.util.settings.GlobalSettingsImpl;
import com.android.wm.shell.R;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.stream.Collectors;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FaceWakeUpTriggersConfigImpl implements Dumpable, FaceWakeUpTriggersConfig {
    public final Set triggerFaceAuthOnWakeUpFrom;
    public final Set wakeSleepReasonsToTriggerFaceAuth;

    public FaceWakeUpTriggersConfigImpl(Resources resources, GlobalSettings globalSettings, DumpManager dumpManager) {
        String string;
        Set set;
        Set set2 = ArraysKt.toSet(resources.getIntArray(R.array.config_face_auth_wake_up_triggers));
        if (Build.IS_DEBUGGABLE && (string = Settings.Global.getString(((GlobalSettingsImpl) globalSettings).mContentResolver, "face_wake_triggers")) != null && (set = (Set) StringsKt.split$default(string, new String[]{"|"}, 6).stream().map(FaceWakeUpTriggersConfigImpl$processStringArray$1$1.INSTANCE).collect(Collectors.toSet())) != null) {
            set2 = set;
        }
        this.triggerFaceAuthOnWakeUpFrom = set2;
        Set set3 = set2;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set3, 10));
        Iterator it = set3.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            WakeSleepReason.Companion.getClass();
            arrayList.add(WakeSleepReason.Companion.fromPowerManagerWakeReason(iIntValue));
        }
        this.wakeSleepReasonsToTriggerFaceAuth = CollectionsKt.toSet(arrayList);
        dumpManager.registerDumpable(this);
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("FaceWakeUpTriggers:");
        Iterator it = this.triggerFaceAuthOnWakeUpFrom.iterator();
        while (it.hasNext()) {
            FaceWakeUpTriggersConfigImpl$$ExternalSyntheticOutline0.m(printWriter, "    ", PowerManager.wakeReasonToString(((Number) it.next()).intValue()));
        }
    }
}
