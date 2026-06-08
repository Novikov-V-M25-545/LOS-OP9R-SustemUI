package com.android.systemui.scene.ui.viewmodel;

import androidx.compose.ui.unit.LayoutDirection;
import com.android.compose.animation.scene.SwipeSource;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class SceneContainerArea implements SwipeSource {
    public final Function1 resolveArea;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class BottomEdge extends SceneContainerArea {
        public static final BottomEdge INSTANCE = new BottomEdge(new SceneContainerArea$EndHalf$$ExternalSyntheticLambda0(1));

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BottomEdge);
        }

        @Override // com.android.compose.animation.scene.SwipeSource
        public final int hashCode() {
            return -43641199;
        }

        public final String toString() {
            return "BottomEdge";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class EndHalf extends SceneContainerArea {
        public static final EndHalf INSTANCE = new EndHalf(new SceneContainerArea$EndHalf$$ExternalSyntheticLambda0(0));

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof EndHalf);
        }

        @Override // com.android.compose.animation.scene.SwipeSource
        public final int hashCode() {
            return 798643269;
        }

        public final String toString() {
            return "EndHalf";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Resolved extends SwipeSource.Resolved {

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class BottomEdge implements Resolved {
            public static final BottomEdge INSTANCE = new BottomEdge();

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof BottomEdge);
            }

            @Override // com.android.compose.animation.scene.SwipeSource.Resolved
            public final int hashCode() {
                return 357717109;
            }

            public final String toString() {
                return "BottomEdge";
            }
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class LeftEdge implements Resolved {
            public static final LeftEdge INSTANCE = new LeftEdge();

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof LeftEdge);
            }

            @Override // com.android.compose.animation.scene.SwipeSource.Resolved
            public final int hashCode() {
                return 1836295057;
            }

            public final String toString() {
                return "LeftEdge";
            }
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class LeftHalf implements Resolved {
            public static final LeftHalf INSTANCE = new LeftHalf();

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof LeftHalf);
            }

            @Override // com.android.compose.animation.scene.SwipeSource.Resolved
            public final int hashCode() {
                return 1836381703;
            }

            public final String toString() {
                return "LeftHalf";
            }
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class RightEdge implements Resolved {
            public static final RightEdge INSTANCE = new RightEdge();

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof RightEdge);
            }

            @Override // com.android.compose.animation.scene.SwipeSource.Resolved
            public final int hashCode() {
                return 2098486892;
            }

            public final String toString() {
                return "RightEdge";
            }
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class RightHalf implements Resolved {
            public static final RightHalf INSTANCE = new RightHalf();

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof RightHalf);
            }

            @Override // com.android.compose.animation.scene.SwipeSource.Resolved
            public final int hashCode() {
                return 2098573538;
            }

            public final String toString() {
                return "RightHalf";
            }
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class TopEdgeLeftHalf implements Resolved {
            public static final TopEdgeLeftHalf INSTANCE = new TopEdgeLeftHalf();

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof TopEdgeLeftHalf);
            }

            @Override // com.android.compose.animation.scene.SwipeSource.Resolved
            public final int hashCode() {
                return 79675871;
            }

            public final String toString() {
                return "TopEdgeLeftHalf";
            }
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class TopEdgeRightHalf implements Resolved {
            public static final TopEdgeRightHalf INSTANCE = new TopEdgeRightHalf();

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof TopEdgeRightHalf);
            }

            @Override // com.android.compose.animation.scene.SwipeSource.Resolved
            public final int hashCode() {
                return -819699702;
            }

            public final String toString() {
                return "TopEdgeRightHalf";
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class StartHalf extends SceneContainerArea {
        public static final StartHalf INSTANCE = new StartHalf(new SceneContainerArea$EndHalf$$ExternalSyntheticLambda0(2));

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof StartHalf);
        }

        @Override // com.android.compose.animation.scene.SwipeSource
        public final int hashCode() {
            return -414209396;
        }

        public final String toString() {
            return "StartHalf";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class TopEdgeEndHalf extends SceneContainerArea {
        public static final TopEdgeEndHalf INSTANCE = new TopEdgeEndHalf(new SceneContainerArea$EndHalf$$ExternalSyntheticLambda0(3));

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof TopEdgeEndHalf);
        }

        @Override // com.android.compose.animation.scene.SwipeSource
        public final int hashCode() {
            return 750988837;
        }

        public final String toString() {
            return "TopEdgeEndHalf";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class TopEdgeStartHalf extends SceneContainerArea {
        public static final TopEdgeStartHalf INSTANCE = new TopEdgeStartHalf(new SceneContainerArea$EndHalf$$ExternalSyntheticLambda0(4));

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof TopEdgeStartHalf);
        }

        @Override // com.android.compose.animation.scene.SwipeSource
        public final int hashCode() {
            return 1034521708;
        }

        public final String toString() {
            return "TopEdgeStartHalf";
        }
    }

    public SceneContainerArea(Function1 function1) {
        this.resolveArea = function1;
    }

    @Override // com.android.compose.animation.scene.SwipeSource
    public final SwipeSource.Resolved resolve(LayoutDirection layoutDirection) {
        return (Resolved) this.resolveArea.invoke(layoutDirection);
    }
}
