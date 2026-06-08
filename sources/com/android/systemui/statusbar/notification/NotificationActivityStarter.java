package com.android.systemui.statusbar.notification;

import android.content.Intent;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface NotificationActivityStarter {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SettingsIntent {
        public final List backStack;
        public final Integer cujType;
        public final Intent targetIntent;

        public SettingsIntent(Intent intent, List list, Integer num) {
            this.targetIntent = intent;
            this.backStack = list;
            this.cujType = num;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SettingsIntent)) {
                return false;
            }
            SettingsIntent settingsIntent = (SettingsIntent) obj;
            return Intrinsics.areEqual(this.targetIntent, settingsIntent.targetIntent) && Intrinsics.areEqual(this.backStack, settingsIntent.backStack) && Intrinsics.areEqual(this.cujType, settingsIntent.cujType);
        }

        public final int hashCode() {
            int iM = PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.backStack, this.targetIntent.hashCode() * 31, 31);
            Integer num = this.cujType;
            return iM + (num == null ? 0 : num.hashCode());
        }

        public final String toString() {
            return "SettingsIntent(targetIntent=" + this.targetIntent + ", backStack=" + this.backStack + ", cujType=" + this.cujType + ")";
        }

        public SettingsIntent(Intent intent, Integer num, int i) {
            this(intent, EmptyList.INSTANCE, (i & 4) != 0 ? null : num);
        }
    }
}
