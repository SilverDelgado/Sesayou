package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public class id extends ImageView {
    public final oc f;
    public final sk0 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public id(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        i82.a(context);
        s72.a(this, getContext());
        oc ocVar = new oc(this);
        this.f = ocVar;
        ocVar.r(attributeSet, i);
        sk0 sk0Var = new sk0((Object) this, (byte) 5);
        this.g = sk0Var;
        sk0Var.G(attributeSet, i);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        oc ocVar = this.f;
        if (ocVar != null) {
            ocVar.b();
        }
        sk0 sk0Var = this.g;
        if (sk0Var != null) {
            sk0Var.o();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        oc ocVar = this.f;
        if (ocVar != null) {
            return ocVar.o();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        oc ocVar = this.f;
        if (ocVar != null) {
            return ocVar.p();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        nt ntVar;
        sk0 sk0Var = this.g;
        if (sk0Var == null || (ntVar = (nt) sk0Var.h) == null) {
            return null;
        }
        return (ColorStateList) ntVar.c;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        nt ntVar;
        sk0 sk0Var = this.g;
        if (sk0Var == null || (ntVar = (nt) sk0Var.h) == null) {
            return null;
        }
        return (PorterDuff.Mode) ntVar.d;
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        return !(((ImageView) this.g.g).getBackground() instanceof RippleDrawable) && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        oc ocVar = this.f;
        if (ocVar != null) {
            ocVar.t();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        oc ocVar = this.f;
        if (ocVar != null) {
            ocVar.u(i);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        sk0 sk0Var = this.g;
        if (sk0Var != null) {
            sk0Var.o();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        sk0 sk0Var = this.g;
        if (sk0Var != null) {
            sk0Var.o();
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        sk0 sk0Var = this.g;
        if (sk0Var != null) {
            ImageView imageView = (ImageView) sk0Var.g;
            if (i != 0) {
                Drawable drawableA = nd.a(imageView.getContext(), i);
                if (drawableA != null) {
                    int i2 = c40.a;
                }
                imageView.setImageDrawable(drawableA);
            } else {
                imageView.setImageDrawable(null);
            }
            sk0Var.o();
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        sk0 sk0Var = this.g;
        if (sk0Var != null) {
            sk0Var.o();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        oc ocVar = this.f;
        if (ocVar != null) {
            ocVar.A(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        oc ocVar = this.f;
        if (ocVar != null) {
            ocVar.B(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        sk0 sk0Var = this.g;
        if (sk0Var != null) {
            nt ntVar = (nt) sk0Var.h;
            if (ntVar == null) {
                ntVar = new nt();
                sk0Var.h = ntVar;
            }
            ntVar.c = colorStateList;
            ntVar.b = true;
            sk0Var.o();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        sk0 sk0Var = this.g;
        if (sk0Var != null) {
            nt ntVar = (nt) sk0Var.h;
            if (ntVar == null) {
                ntVar = new nt();
                sk0Var.h = ntVar;
            }
            ntVar.d = mode;
            ntVar.a = true;
            sk0Var.o();
        }
    }
}
