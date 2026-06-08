package com.android.systemui.statusbar.pipeline.mobile.domain.model;

import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import com.android.settingslib.graph.SignalDrawable;
import com.android.settingslib.media.DynamicRouteAttributes$$ExternalSyntheticOutline0;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.log.table.Diffable;
import com.android.systemui.log.table.TableRowLogger;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface SignalIconModel extends Diffable {
    public static final Companion Companion = null;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Cellular implements SignalIconModel {
        public final boolean carrierNetworkChange;
        public final int level;
        public final int numberOfLevels;
        public final boolean showExclamationMark;

        public Cellular(int i, int i2, boolean z, boolean z2) {
            this.level = i;
            this.numberOfLevels = i2;
            this.showExclamationMark = z;
            this.carrierNetworkChange = z2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Cellular)) {
                return false;
            }
            Cellular cellular = (Cellular) obj;
            return this.level == cellular.level && this.numberOfLevels == cellular.numberOfLevels && this.showExclamationMark == cellular.showExclamationMark && this.carrierNetworkChange == cellular.carrierNetworkChange;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.carrierNetworkChange) + TransitionData$$ExternalSyntheticOutline0.m(KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.numberOfLevels, Integer.hashCode(this.level) * 31, 31), 31, this.showExclamationMark);
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel
        public final void logFully(TableRowLogger tableRowLogger) {
            tableRowLogger.logChange("type", "c");
            tableRowLogger.logChange(this.level, "level");
            tableRowLogger.logChange(this.numberOfLevels, "numLevels");
            tableRowLogger.logChange("showExclamation", this.showExclamationMark);
            tableRowLogger.logChange("carrierNetworkChange", this.carrierNetworkChange);
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel
        public final void logPartial(SignalIconModel signalIconModel, TableRowLogger tableRowLogger) {
            if (!(signalIconModel instanceof Cellular)) {
                logFully(tableRowLogger);
                return;
            }
            Cellular cellular = (Cellular) signalIconModel;
            int i = cellular.level;
            int i2 = this.level;
            if (i != i2) {
                tableRowLogger.logChange(i2, "level");
            }
            int i3 = cellular.numberOfLevels;
            int i4 = this.numberOfLevels;
            if (i3 != i4) {
                tableRowLogger.logChange(i4, "numLevels");
            }
            boolean z = cellular.showExclamationMark;
            boolean z2 = this.showExclamationMark;
            if (z != z2) {
                tableRowLogger.logChange("showExclamation", z2);
            }
            boolean z3 = cellular.carrierNetworkChange;
            boolean z4 = this.carrierNetworkChange;
            if (z3 != z4) {
                tableRowLogger.logChange("carrierNetworkChange", z4);
            }
        }

        public final int toSignalDrawableState() {
            boolean z = this.carrierNetworkChange;
            int i = this.numberOfLevels;
            if (!z) {
                return SignalDrawable.getState(this.level, i, this.showExclamationMark);
            }
            int i2 = SignalDrawable.$r8$clinit;
            return (i << 8) | 196608;
        }

        public final String toString() {
            return DynamicRouteAttributes$$ExternalSyntheticOutline0.m(", carrierNetworkChange=", ")", MutableObjectList$$ExternalSyntheticOutline0.m(this.level, this.numberOfLevels, "Cellular(level=", ", numberOfLevels=", ", showExclamationMark="), this.showExclamationMark, this.carrierNetworkChange);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final Cellular DEFAULT = null;

        static {
            MobileConnectionRepository.Companion.getClass();
            new Cellular(0, MobileConnectionRepository.Companion.DEFAULT_NUM_LEVELS, true, false);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Satellite implements SignalIconModel {
        public final Icon.Resource icon;
        public final int level;

        public Satellite(int i, Icon.Resource resource) {
            this.level = i;
            this.icon = resource;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Satellite)) {
                return false;
            }
            Satellite satellite = (Satellite) obj;
            return this.level == satellite.level && Intrinsics.areEqual(this.icon, satellite.icon);
        }

        public final int hashCode() {
            return this.icon.hashCode() + (Integer.hashCode(this.level) * 31);
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel
        public final void logFully(TableRowLogger tableRowLogger) {
            tableRowLogger.logChange("numLevels", "3");
            tableRowLogger.logChange("type", "s");
            tableRowLogger.logChange(this.level, "level");
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel
        public final void logPartial(SignalIconModel signalIconModel, TableRowLogger tableRowLogger) {
            if (!(signalIconModel instanceof Satellite)) {
                logFully(tableRowLogger);
                return;
            }
            int i = ((Satellite) signalIconModel).level;
            int i2 = this.level;
            if (i != i2) {
                tableRowLogger.logChange(i2, "level");
            }
        }

        public final String toString() {
            return "Satellite(level=" + this.level + ", icon=" + this.icon + ")";
        }
    }

    static {
        Companion companion = Companion.$$INSTANCE;
    }

    @Override // com.android.systemui.log.table.Diffable
    default void logDiffs(Diffable diffable, TableRowLogger tableRowLogger) {
        logPartial((SignalIconModel) diffable, tableRowLogger);
    }

    @Override // com.android.systemui.log.table.Diffable
    default void logFull(TableRowLogger tableRowLogger) {
        logFully(tableRowLogger);
    }

    void logFully(TableRowLogger tableRowLogger);

    void logPartial(SignalIconModel signalIconModel, TableRowLogger tableRowLogger);
}
