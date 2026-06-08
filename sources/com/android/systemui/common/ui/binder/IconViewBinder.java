package com.android.systemui.common.ui.binder;

import android.widget.ImageView;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class IconViewBinder {
    public static void bind(Icon icon, ImageView imageView) {
        String string;
        ContentDescription contentDescription = icon.getContentDescription();
        if (contentDescription == null) {
            string = null;
        } else if (contentDescription instanceof ContentDescription.Loaded) {
            string = ((ContentDescription.Loaded) contentDescription).description;
        } else {
            if (!(contentDescription instanceof ContentDescription.Resource)) {
                throw new NoWhenBranchMatchedException();
            }
            string = imageView.getContext().getResources().getString(((ContentDescription.Resource) contentDescription).res);
        }
        imageView.setContentDescription(string);
        if (icon instanceof Icon.Loaded) {
            imageView.setImageDrawable(((Icon.Loaded) icon).drawable);
        } else {
            if (!(icon instanceof Icon.Resource)) {
                throw new NoWhenBranchMatchedException();
            }
            imageView.setImageResource(((Icon.Resource) icon).resId);
        }
    }
}
