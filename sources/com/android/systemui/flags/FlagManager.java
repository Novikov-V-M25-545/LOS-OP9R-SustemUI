package com.android.systemui.flags;

import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.provider.Settings;
import android.util.Log;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation$KeyframesWrapperImpl$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.function.Consumer;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FlagManager {
    public FeatureFlagsClassicDebug$$ExternalSyntheticLambda7 clearCacheAction;
    public Handler handler;
    public Set listeners;
    public FeatureFlagsClassicDebug$$ExternalSyntheticLambda7 onSettingsChangedAction;
    public FlagSettingsHelper settings;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SettingsObserver extends ContentObserver {
        public SettingsObserver() {
            super(FlagManager.this.handler);
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z, Uri uri) {
            if (uri == null) {
                return;
            }
            String str = (String) BaseKeyframeAnimation$KeyframesWrapperImpl$$ExternalSyntheticOutline0.m(1, uri.getPathSegments());
            FeatureFlagsClassicDebug$$ExternalSyntheticLambda7 featureFlagsClassicDebug$$ExternalSyntheticLambda7 = FlagManager.this.clearCacheAction;
            if (featureFlagsClassicDebug$$ExternalSyntheticLambda7 != null) {
                featureFlagsClassicDebug$$ExternalSyntheticLambda7.accept(str);
            }
            FlagManager flagManager = FlagManager.this;
            str.getClass();
            flagManager.dispatchListenersAndMaybeRestart(FlagManager.this.onSettingsChangedAction);
        }
    }

    public final void dispatchListenersAndMaybeRestart(Consumer consumer) {
        ArrayList arrayList;
        synchronized (this.listeners) {
            try {
                Set set = this.listeners;
                arrayList = new ArrayList();
                Iterator it = set.iterator();
                if (it.hasNext()) {
                    if (it.next() != null) {
                        throw new ClassCastException();
                    }
                    throw null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (arrayList.isEmpty()) {
            if (consumer != null) {
                consumer.accept(Boolean.FALSE);
                return;
            }
            return;
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        if (it2.hasNext()) {
            if (it2.next() != null) {
                throw new ClassCastException();
            }
            new Ref$BooleanRef();
            throw null;
        }
        boolean z = true;
        if (!arrayList2.isEmpty()) {
            int size = arrayList2.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                Object obj = arrayList2.get(i);
                i++;
                if (!((Boolean) obj).booleanValue()) {
                    z = false;
                    break;
                }
            }
        }
        if (consumer != null) {
            consumer.accept(Boolean.valueOf(z));
        }
    }

    public final Object readFlagValue(String str, FlagSerializer flagSerializer) {
        FlagSettingsHelper flagSettingsHelper = this.settings;
        String string = Settings.Global.getString(flagSettingsHelper.contentResolver, AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("systemui/flags/", str));
        flagSerializer.getClass();
        if (string == null || string.length() == 0) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(string);
            if (Intrinsics.areEqual(jSONObject.getString("type"), flagSerializer.type)) {
                return flagSerializer.getter.invoke(jSONObject, "value");
            }
            return null;
        } catch (JSONException e) {
            Log.w("FlagSerializer", "read error", e);
            throw new InvalidFlagStorageException();
        }
    }
}
