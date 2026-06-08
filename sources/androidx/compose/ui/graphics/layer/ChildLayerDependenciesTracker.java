package androidx.compose.ui.graphics.layer;

import androidx.collection.MutableScatterSet;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ChildLayerDependenciesTracker {
    public MutableScatterSet dependenciesSet;
    public GraphicsLayer dependency;
    public MutableScatterSet oldDependenciesSet;
    public GraphicsLayer oldDependency;
    public boolean trackingInProgress;
}
