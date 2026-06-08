package com.android.systemui.statusbar.pipeline.mobile.data.model;

import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import com.android.systemui.log.table.Diffable;
import com.android.systemui.log.table.TableRowLogger;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface NetworkNameModel extends Diffable {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Default implements NetworkNameModel {
        public final String name;

        public Default(String str) {
            this.name = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Default) && Intrinsics.areEqual(this.name, ((Default) obj).name);
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.data.model.NetworkNameModel
        public final String getName() {
            return this.name;
        }

        public final int hashCode() {
            return this.name.hashCode();
        }

        @Override // com.android.systemui.log.table.Diffable
        public final void logDiffs(Diffable diffable, TableRowLogger tableRowLogger) {
            NetworkNameModel networkNameModel = (NetworkNameModel) diffable;
            boolean z = networkNameModel instanceof Default;
            String str = this.name;
            if (z && Intrinsics.areEqual(((Default) networkNameModel).name, str)) {
                return;
            }
            tableRowLogger.logChange("networkName", "Default(" + str + ")");
        }

        @Override // com.android.systemui.log.table.Diffable
        public final void logFull(TableRowLogger tableRowLogger) {
            tableRowLogger.logChange("networkName", "Default(" + this.name + ")");
        }

        public final String toString() {
            return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Default(name=", this.name, ")");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class IntentDerived implements NetworkNameModel {
        public final String name;

        public IntentDerived(String str) {
            this.name = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof IntentDerived) && Intrinsics.areEqual(this.name, ((IntentDerived) obj).name);
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.data.model.NetworkNameModel
        public final String getName() {
            return this.name;
        }

        public final int hashCode() {
            return this.name.hashCode();
        }

        @Override // com.android.systemui.log.table.Diffable
        public final void logDiffs(Diffable diffable, TableRowLogger tableRowLogger) {
            NetworkNameModel networkNameModel = (NetworkNameModel) diffable;
            boolean z = networkNameModel instanceof IntentDerived;
            String str = this.name;
            if (z && Intrinsics.areEqual(((IntentDerived) networkNameModel).name, str)) {
                return;
            }
            tableRowLogger.logChange("networkName", "IntentDerived(" + str + ")");
        }

        @Override // com.android.systemui.log.table.Diffable
        public final void logFull(TableRowLogger tableRowLogger) {
            tableRowLogger.logChange("networkName", "IntentDerived(" + this.name + ")");
        }

        public final String toString() {
            return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("IntentDerived(name=", this.name, ")");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SimDerived implements NetworkNameModel {
        public final String name;

        public SimDerived(String str) {
            this.name = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof SimDerived) && Intrinsics.areEqual(this.name, ((SimDerived) obj).name);
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.data.model.NetworkNameModel
        public final String getName() {
            return this.name;
        }

        public final int hashCode() {
            return this.name.hashCode();
        }

        @Override // com.android.systemui.log.table.Diffable
        public final void logDiffs(Diffable diffable, TableRowLogger tableRowLogger) {
            NetworkNameModel networkNameModel = (NetworkNameModel) diffable;
            boolean z = networkNameModel instanceof SimDerived;
            String str = this.name;
            if (z && Intrinsics.areEqual(((SimDerived) networkNameModel).name, str)) {
                return;
            }
            tableRowLogger.logChange("networkName", "SimDerived(" + str + ")");
        }

        @Override // com.android.systemui.log.table.Diffable
        public final void logFull(TableRowLogger tableRowLogger) {
            tableRowLogger.logChange("networkName", "SimDerived(" + this.name + ")");
        }

        public final String toString() {
            return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("SimDerived(name=", this.name, ")");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SubscriptionDerived implements NetworkNameModel {
        public final String name;

        public SubscriptionDerived(String str) {
            this.name = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof SubscriptionDerived) && Intrinsics.areEqual(this.name, ((SubscriptionDerived) obj).name);
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.data.model.NetworkNameModel
        public final String getName() {
            return this.name;
        }

        public final int hashCode() {
            return this.name.hashCode();
        }

        @Override // com.android.systemui.log.table.Diffable
        public final void logDiffs(Diffable diffable, TableRowLogger tableRowLogger) {
            NetworkNameModel networkNameModel = (NetworkNameModel) diffable;
            boolean z = networkNameModel instanceof SubscriptionDerived;
            String str = this.name;
            if (z && Intrinsics.areEqual(((SubscriptionDerived) networkNameModel).name, str)) {
                return;
            }
            tableRowLogger.logChange("networkName", "SubscriptionDerived(" + str + ")");
        }

        @Override // com.android.systemui.log.table.Diffable
        public final void logFull(TableRowLogger tableRowLogger) {
            tableRowLogger.logChange("networkName", "SubscriptionDerived(" + this.name + ")");
        }

        public final String toString() {
            return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("SubscriptionDerived(name=", this.name, ")");
        }
    }

    String getName();
}
