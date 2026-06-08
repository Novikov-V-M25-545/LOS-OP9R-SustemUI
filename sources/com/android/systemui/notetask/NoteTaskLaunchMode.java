package com.android.systemui.notetask;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class NoteTaskLaunchMode {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Activity extends NoteTaskLaunchMode {
        public static final Activity INSTANCE = new Activity();
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AppBubble extends NoteTaskLaunchMode {
        public final NoteTaskBubbleExpandBehavior bubbleExpandBehavior;

        public AppBubble(NoteTaskBubbleExpandBehavior noteTaskBubbleExpandBehavior) {
            this.bubbleExpandBehavior = noteTaskBubbleExpandBehavior;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof AppBubble) && this.bubbleExpandBehavior == ((AppBubble) obj).bubbleExpandBehavior;
        }

        public final int hashCode() {
            return this.bubbleExpandBehavior.hashCode();
        }

        public final String toString() {
            return "AppBubble(bubbleExpandBehavior=" + this.bubbleExpandBehavior + ")";
        }
    }
}
