package com.android.compose.animation.scene;

import androidx.compose.animation.core.AnimationSpec;
import com.android.compose.animation.scene.transformation.PropertyTransformation;
import com.android.compose.animation.scene.transformation.SharedElementTransformation;
import com.android.compose.animation.scene.transformation.Transformation;
import com.android.compose.animation.scene.transformation.TransformationMatcher;
import com.android.compose.animation.scene.transformation.TransformationRange;
import com.android.compose.animation.scene.transformation.TransformationWithRange;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TransformationSpecImpl implements TransformationSpec {
    public final Map cache = new LinkedHashMap();
    public final UserActionDistance distance;
    public final AnimationSpec progressSpec;
    public final List transformationMatchers;

    public TransformationSpecImpl(AnimationSpec animationSpec, UserActionDistance userActionDistance, List list) {
        this.progressSpec = animationSpec;
        this.distance = userActionDistance;
        this.transformationMatchers = list;
    }

    public static void throwIfNotNull(TransformationWithRange transformationWithRange, ElementKey elementKey, String str) {
        if (transformationWithRange == null) {
            return;
        }
        throw new IllegalStateException((elementKey + " has multiple " + str + " transformations").toString());
    }

    public final ElementTransformations transformations$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout(ElementKey elementKey, ContentKey contentKey) {
        Map map = this.cache;
        Object linkedHashMap = map.get(elementKey);
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap();
            map.put(elementKey, linkedHashMap);
        }
        Map map2 = (Map) linkedHashMap;
        Object obj = map2.get(contentKey);
        if (obj == null) {
            List list = this.transformationMatchers;
            int size = list.size();
            TransformationWithRange transformationWithRange = null;
            TransformationWithRange transformationWithRange2 = null;
            TransformationWithRange transformationWithRange3 = null;
            TransformationWithRange transformationWithRange4 = null;
            TransformationWithRange transformationWithRange5 = null;
            for (int i = 0; i < size; i++) {
                TransformationMatcher transformationMatcher = (TransformationMatcher) list.get(i);
                ElementMatcher elementMatcher = transformationMatcher.matcher;
                TransformationRange transformationRange = transformationMatcher.range;
                if (elementMatcher.matches(elementKey, contentKey)) {
                    Transformation transformationCreate = transformationMatcher.factory.create();
                    if (transformationCreate instanceof SharedElementTransformation) {
                        throwIfNotNull(transformationWithRange, elementKey, "shared");
                        transformationWithRange = new TransformationWithRange(transformationCreate, transformationRange);
                    } else {
                        if (!(transformationCreate instanceof PropertyTransformation)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        PropertyTransformation propertyTransformation = (PropertyTransformation) transformationCreate;
                        PropertyTransformation.Property property = propertyTransformation.getProperty();
                        if (property instanceof PropertyTransformation.Property.Offset) {
                            throwIfNotNull(transformationWithRange2, elementKey, "offset");
                            transformationWithRange2 = new TransformationWithRange(propertyTransformation, transformationRange);
                        } else if (property instanceof PropertyTransformation.Property.Size) {
                            throwIfNotNull(transformationWithRange3, elementKey, "size");
                            transformationWithRange3 = new TransformationWithRange(propertyTransformation, transformationRange);
                        } else if (property instanceof PropertyTransformation.Property.Scale) {
                            throwIfNotNull(transformationWithRange4, elementKey, "drawScale");
                            transformationWithRange4 = new TransformationWithRange(propertyTransformation, transformationRange);
                        } else {
                            if (!(property instanceof PropertyTransformation.Property.Alpha)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            throwIfNotNull(transformationWithRange5, elementKey, "alpha");
                            transformationWithRange5 = new TransformationWithRange(propertyTransformation, transformationRange);
                        }
                    }
                }
            }
            if (transformationWithRange == null && transformationWithRange2 == null && transformationWithRange3 == null && transformationWithRange4 == null && transformationWithRange5 == null) {
                obj = null;
            } else {
                ElementTransformations elementTransformations = new ElementTransformations();
                elementTransformations.shared = transformationWithRange;
                elementTransformations.offset = transformationWithRange2;
                elementTransformations.size = transformationWithRange3;
                elementTransformations.drawScale = transformationWithRange4;
                elementTransformations.alpha = transformationWithRange5;
                VarHandle.storeStoreFence();
                obj = elementTransformations;
            }
            map2.put(contentKey, obj);
        }
        return (ElementTransformations) obj;
    }
}
