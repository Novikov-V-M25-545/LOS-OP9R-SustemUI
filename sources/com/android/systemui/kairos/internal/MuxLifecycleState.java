package com.android.systemui.kairos.internal;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface MuxLifecycleState {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Active implements MuxLifecycleState {
        public MuxNode node;

        public final String toString() {
            return "Active(node=" + this.node + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Dead implements MuxLifecycleState {
        public static final Dead INSTANCE = new Dead();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Dead);
        }

        public final int hashCode() {
            return 1269218528;
        }

        public final String toString() {
            return "Dead";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Inactive implements MuxLifecycleState {
        public final MuxActivator spec;

        public Inactive(MuxActivator muxActivator) {
            this.spec = muxActivator;
        }

        public final String toString() {
            return "Inactive";
        }
    }
}
