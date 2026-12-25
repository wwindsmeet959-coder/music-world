.class public final Lm0/f;
.super LV/p;
.source "SourceFile"

# interfaces
.implements Lm0/e;


# instance fields
.field public q:LD2/c;

.field public r:LE2/m;


# virtual methods
.method public final U(Landroid/view/KeyEvent;)Z
    .locals 2

    iget-object v0, p0, Lm0/f;->q:LD2/c;

    if-eqz v0, :cond_0

    new-instance v1, Lm0/c;

    invoke-direct {v1, p1}, Lm0/c;-><init>(Landroid/view/KeyEvent;)V

    invoke-interface {v0, v1}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method public final k(Landroid/view/KeyEvent;)Z
    .locals 2

    iget-object v0, p0, Lm0/f;->r:LE2/m;

    if-eqz v0, :cond_0

    new-instance v1, Lm0/c;

    invoke-direct {v1, p1}, Lm0/c;-><init>(Landroid/view/KeyEvent;)V

    invoke-interface {v0, v1}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method
