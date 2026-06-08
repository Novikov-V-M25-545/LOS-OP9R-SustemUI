package androidx.graphics.shapes;

import androidx.graphics.shapes.Shapes_androidKt;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.builders.ListBuilder;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class Feature {
    public final List cubics;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Corner extends Feature {
        public final boolean convex;

        public Corner(List list, boolean z) {
            super(list);
            this.convex = z;
        }

        public final String toString() {
            return "Corner: cubics=" + CollectionsKt.joinToString$default(this.cubics, ", ", null, null, new Feature$Corner$$ExternalSyntheticLambda0(), 30) + " convex=" + this.convex;
        }

        @Override // androidx.graphics.shapes.Feature
        public final Feature transformed(Shapes_androidKt.AnonymousClass1 anonymousClass1) {
            ListBuilder listBuilderCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
            int size = this.cubics.size();
            for (int i = 0; i < size; i++) {
                listBuilderCreateListBuilder.add(((Cubic) this.cubics.get(i)).transformed(anonymousClass1));
            }
            return new Corner(listBuilderCreateListBuilder.build(), this.convex);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Edge extends Feature {
        public final String toString() {
            return "Edge";
        }

        @Override // androidx.graphics.shapes.Feature
        public final Feature transformed(Shapes_androidKt.AnonymousClass1 anonymousClass1) {
            ListBuilder listBuilderCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
            int size = this.cubics.size();
            for (int i = 0; i < size; i++) {
                listBuilderCreateListBuilder.add(((Cubic) this.cubics.get(i)).transformed(anonymousClass1));
            }
            return new Edge(listBuilderCreateListBuilder.build());
        }
    }

    public Feature(List list) {
        this.cubics = list;
    }

    public abstract Feature transformed(Shapes_androidKt.AnonymousClass1 anonymousClass1);
}
