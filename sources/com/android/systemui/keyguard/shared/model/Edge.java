package com.android.systemui.keyguard.shared.model;

import android.util.Log;
import com.android.app.viewcapture.data.ViewNode;
import com.android.compose.animation.scene.ContentKey;
import java.lang.invoke.VarHandle;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class Edge {
    public static final Companion Companion = null;
    public static final StateToState INVALID;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ContentToState extends Edge {
        public ContentKey from;
        public KeyguardState to;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ContentToState)) {
                return false;
            }
            ContentToState contentToState = (ContentToState) obj;
            return Intrinsics.areEqual(this.from, contentToState.from) && this.to == contentToState.to;
        }

        public final int hashCode() {
            int iHashCode = this.from.identity.hashCode() * 31;
            KeyguardState keyguardState = this.to;
            return iHashCode + (keyguardState == null ? 0 : keyguardState.hashCode());
        }

        public final String toString() {
            return "ContentToState(from=" + this.from + ", to=" + this.to + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class StateToContent extends Edge {
        public KeyguardState from;
        public ContentKey to;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof StateToContent)) {
                return false;
            }
            StateToContent stateToContent = (StateToContent) obj;
            return this.from == stateToContent.from && Intrinsics.areEqual(this.to, stateToContent.to);
        }

        public final int hashCode() {
            KeyguardState keyguardState = this.from;
            return this.to.identity.hashCode() + ((keyguardState == null ? 0 : keyguardState.hashCode()) * 31);
        }

        public final String toString() {
            return "StateToContent(from=" + this.from + ", to=" + this.to + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class StateToState extends Edge {
        public final KeyguardState from;
        public final KeyguardState to;

        public StateToState(KeyguardState keyguardState, KeyguardState keyguardState2) {
            this.from = keyguardState;
            this.to = keyguardState2;
            if (keyguardState == null && keyguardState2 == null) {
                throw new IllegalStateException("to and from can't both be null");
            }
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof StateToState)) {
                return false;
            }
            StateToState stateToState = (StateToState) obj;
            return this.from == stateToState.from && this.to == stateToState.to;
        }

        public final int hashCode() {
            KeyguardState keyguardState = this.from;
            int iHashCode = (keyguardState == null ? 0 : keyguardState.hashCode()) * 31;
            KeyguardState keyguardState2 = this.to;
            return iHashCode + (keyguardState2 != null ? keyguardState2.hashCode() : 0);
        }

        public final String toString() {
            return "StateToState(from=" + this.from + ", to=" + this.to + ")";
        }
    }

    static {
        KeyguardState keyguardState = KeyguardState.UNDEFINED;
        INVALID = new StateToState(keyguardState, keyguardState);
    }

    public static void verifyValidKeyguardStates(KeyguardState keyguardState, KeyguardState keyguardState2) {
        if (keyguardState != null) {
            switch (keyguardState.ordinal()) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        if (keyguardState2 != null) {
            switch (keyguardState2.ordinal()) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        KeyguardState keyguardState3 = KeyguardState.UNDEFINED;
        if (keyguardState == keyguardState3 || keyguardState2 == keyguardState3) {
            Log.e("Edge", "UNDEFINED should not be used when scene container is disabled");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
        /* JADX INFO: renamed from: create, reason: collision with other method in class */
        public static StateToContent m2319create(ContentKey contentKey, KeyguardState keyguardState) {
            StateToContent stateToContent = new StateToContent();
            stateToContent.from = keyguardState;
            stateToContent.to = contentKey;
            VarHandle.storeStoreFence();
            return stateToContent;
        }

        public static StateToState create$default(KeyguardState keyguardState, KeyguardState keyguardState2, int i) {
            Companion companion = Edge.Companion;
            if ((i & 1) != 0) {
                keyguardState = null;
            }
            if ((i & 2) != 0) {
                keyguardState2 = null;
            }
            return new StateToState(keyguardState, keyguardState2);
        }

        public static ContentToState create(ContentKey contentKey, KeyguardState keyguardState) {
            ContentToState contentToState = new ContentToState();
            contentToState.from = contentKey;
            contentToState.to = keyguardState;
            VarHandle.storeStoreFence();
            return contentToState;
        }
    }
}
