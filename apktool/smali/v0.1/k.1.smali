.class public final synthetic Lv0/k;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/ViewTreeObserver$OnTouchModeChangeListener;


# instance fields
.field public final synthetic a:Lv0/t;


# direct methods
.method public synthetic constructor <init>(Lv0/t;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lv0/k;->a:Lv0/t;

    return-void
.end method


# virtual methods
.method public final onTouchModeChanged(Z)V
    .locals 2

    iget-object v0, p0, Lv0/k;->a:Lv0/t;

    iget-object v0, v0, Lv0/t;->m0:Ll0/c;

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x2

    :goto_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, Ll0/a;

    invoke-direct {v1, p1}, Ll0/a;-><init>(I)V

    iget-object p1, v0, Ll0/c;->a:LJ/j0;

    invoke-virtual {p1, v1}, LJ/j0;->setValue(Ljava/lang/Object;)V

    return-void
.end method
