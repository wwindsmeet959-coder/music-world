.class public final Lq2/z;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lq2/f;
.implements Ljava/io/Serializable;


# instance fields
.field public d:LD2/a;

.field public e:Ljava/lang/Object;


# virtual methods
.method public final getValue()Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, Lq2/z;->e:Ljava/lang/Object;

    sget-object v1, Lq2/v;->a:Lq2/v;

    if-ne v0, v1, :cond_0

    iget-object v0, p0, Lq2/z;->d:LD2/a;

    invoke-static {v0}, LE2/l;->b(Ljava/lang/Object;)V

    invoke-interface {v0}, LD2/a;->a()Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lq2/z;->e:Ljava/lang/Object;

    const/4 v0, 0x0

    iput-object v0, p0, Lq2/z;->d:LD2/a;

    :cond_0
    iget-object v0, p0, Lq2/z;->e:Ljava/lang/Object;

    return-object v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    iget-object v0, p0, Lq2/z;->e:Ljava/lang/Object;

    sget-object v1, Lq2/v;->a:Lq2/v;

    if-eq v0, v1, :cond_0

    invoke-virtual {p0}, Lq2/z;->getValue()Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    goto :goto_0

    :cond_0
    const-string v0, "Lazy value not initialized yet."

    :goto_0
    return-object v0
.end method
