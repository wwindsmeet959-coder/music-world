.class public abstract Li0/C;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:LA/J;


# virtual methods
.method public abstract a(Le0/d;)V
.end method

.method public b()LD2/c;
    .locals 1

    iget-object v0, p0, Li0/C;->a:LA/J;

    return-object v0
.end method

.method public final c()V
    .locals 1

    invoke-virtual {p0}, Li0/C;->b()LD2/c;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-interface {v0, p0}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    return-void
.end method

.method public d(LA/J;)V
    .locals 0

    iput-object p1, p0, Li0/C;->a:LA/J;

    return-void
.end method
