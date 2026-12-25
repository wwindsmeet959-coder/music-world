.class public abstract LM2/l;
.super LM2/m;
.source "SourceFile"


# direct methods
.method public static e0(LM2/g;)Ljava/lang/Object;
    .locals 1

    new-instance v0, LM2/f;

    invoke-direct {v0, p0}, LM2/f;-><init>(LM2/g;)V

    invoke-virtual {v0}, LM2/f;->hasNext()Z

    move-result p0

    if-nez p0, :cond_0

    const/4 p0, 0x0

    return-object p0

    :cond_0
    invoke-virtual {v0}, LM2/f;->next()Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static f0(Ljava/lang/Object;LD2/c;)LM2/j;
    .locals 3

    if-nez p0, :cond_0

    sget-object p0, LM2/e;->a:LM2/e;

    goto :goto_0

    :cond_0
    new-instance v0, LM2/i;

    new-instance v1, LA/z;

    const/16 v2, 0xc

    invoke-direct {v1, v2, p0}, LA/z;-><init>(ILjava/lang/Object;)V

    invoke-direct {v0, v1, p1}, LM2/i;-><init>(LD2/a;LD2/c;)V

    move-object p0, v0

    :goto_0
    return-object p0
.end method

.method public static g0(LM2/j;LD2/c;)LM2/g;
    .locals 1

    new-instance v0, LM2/i;

    invoke-direct {v0, p0, p1}, LM2/i;-><init>(LM2/j;LD2/c;)V

    new-instance p0, LM2/g;

    const/4 p1, 0x0

    invoke-direct {p0, p1, v0}, LM2/g;-><init>(ILjava/lang/Object;)V

    return-object p0
.end method

.method public static h0(LM2/j;)Ljava/util/List;
    .locals 2

    invoke-interface {p0}, LM2/j;->iterator()Ljava/util/Iterator;

    move-result-object p0

    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-nez v0, :cond_0

    sget-object p0, Lr2/t;->d:Lr2/t;

    return-object p0

    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-nez v1, :cond_1

    invoke-static {v0}, Le1/f;->l(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p0

    return-object p0

    :cond_1
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_2
    return-object v1
.end method
