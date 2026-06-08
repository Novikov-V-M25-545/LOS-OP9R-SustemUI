package com.android.systemui.customization.clocks;

import android.content.Context;
import android.content.res.Resources;
import android.os.Vibrator;
import com.android.systemui.log.core.MessageBuffer;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockSettings;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ClockContext {
    public final Context context;
    public final MessageBuffer messageBuffer;
    public final Resources resources;
    public final ClockSettings settings;
    public final TimeKeeperImpl timeKeeper;
    public final TypefaceCache typefaceCache;
    public final Vibrator vibrator;

    public ClockContext(Context context, Resources resources, ClockSettings clockSettings, TypefaceCache typefaceCache, MessageBuffer messageBuffer, Vibrator vibrator, TimeKeeperImpl timeKeeperImpl) {
        this.context = context;
        this.resources = resources;
        this.settings = clockSettings;
        this.typefaceCache = typefaceCache;
        this.messageBuffer = messageBuffer;
        this.vibrator = vibrator;
        this.timeKeeper = timeKeeperImpl;
    }

    public static ClockContext copy$default(ClockContext clockContext, MessageBuffer messageBuffer) {
        return new ClockContext(clockContext.context, clockContext.resources, clockContext.settings, clockContext.typefaceCache, messageBuffer, clockContext.vibrator, clockContext.timeKeeper);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClockContext)) {
            return false;
        }
        ClockContext clockContext = (ClockContext) obj;
        return Intrinsics.areEqual(this.context, clockContext.context) && Intrinsics.areEqual(this.resources, clockContext.resources) && Intrinsics.areEqual(this.settings, clockContext.settings) && Intrinsics.areEqual(this.typefaceCache, clockContext.typefaceCache) && Intrinsics.areEqual(this.messageBuffer, clockContext.messageBuffer) && Intrinsics.areEqual(this.vibrator, clockContext.vibrator) && Intrinsics.areEqual(this.timeKeeper, clockContext.timeKeeper);
    }

    public final int hashCode() {
        int iHashCode = (this.messageBuffer.hashCode() + ((this.typefaceCache.hashCode() + ((this.settings.hashCode() + ((this.resources.hashCode() + (this.context.hashCode() * 31)) * 31)) * 31)) * 31)) * 31;
        Vibrator vibrator = this.vibrator;
        return this.timeKeeper.hashCode() + ((iHashCode + (vibrator == null ? 0 : vibrator.hashCode())) * 31);
    }

    public final String toString() {
        return "ClockContext(context=" + this.context + ", resources=" + this.resources + ", settings=" + this.settings + ", typefaceCache=" + this.typefaceCache + ", messageBuffer=" + this.messageBuffer + ", vibrator=" + this.vibrator + ", timeKeeper=" + this.timeKeeper + ")";
    }
}
