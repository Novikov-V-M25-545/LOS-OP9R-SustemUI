package com.android.systemui.volume.dialog.sliders.shared.model;

import androidx.appcompat.widget.AppCompatTextHelper$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface SliderInputEvent {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Button implements SliderInputEvent {
        public static final Button INSTANCE = new Button();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Button);
        }

        public final int hashCode() {
            return -842599122;
        }

        public final String toString() {
            return "Button";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Touch extends SliderInputEvent {

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class End implements Touch {
            public float x;
            public float y;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof End)) {
                    return false;
                }
                End end = (End) obj;
                return Float.compare(this.x, end.x) == 0 && Float.compare(this.y, end.y) == 0;
            }

            @Override // com.android.systemui.volume.dialog.sliders.shared.model.SliderInputEvent.Touch
            public final float getY() {
                return this.y;
            }

            public final int hashCode() {
                return Float.hashCode(this.y) + (Float.hashCode(this.x) * 31);
            }

            public final String toString() {
                return AppCompatTextHelper$$ExternalSyntheticOutline0.m("End(x=", this.x, ", y=", this.y, ")");
            }
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Move implements Touch {
            public final float x;
            public final float y;

            public Move(float f, float f2) {
                this.x = f;
                this.y = f2;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Move)) {
                    return false;
                }
                Move move = (Move) obj;
                return Float.compare(this.x, move.x) == 0 && Float.compare(this.y, move.y) == 0;
            }

            @Override // com.android.systemui.volume.dialog.sliders.shared.model.SliderInputEvent.Touch
            public final float getY() {
                return this.y;
            }

            public final int hashCode() {
                return Float.hashCode(this.y) + (Float.hashCode(this.x) * 31);
            }

            public final String toString() {
                return AppCompatTextHelper$$ExternalSyntheticOutline0.m("Move(x=", this.x, ", y=", this.y, ")");
            }
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Start implements Touch {
            public float x;
            public float y;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Start)) {
                    return false;
                }
                Start start = (Start) obj;
                return Float.compare(this.x, start.x) == 0 && Float.compare(this.y, start.y) == 0;
            }

            @Override // com.android.systemui.volume.dialog.sliders.shared.model.SliderInputEvent.Touch
            public final float getY() {
                return this.y;
            }

            public final int hashCode() {
                return Float.hashCode(this.y) + (Float.hashCode(this.x) * 31);
            }

            public final String toString() {
                return AppCompatTextHelper$$ExternalSyntheticOutline0.m("Start(x=", this.x, ", y=", this.y, ")");
            }
        }

        float getY();
    }
}
